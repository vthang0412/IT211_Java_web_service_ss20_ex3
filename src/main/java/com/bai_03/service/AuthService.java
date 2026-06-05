package com.bai_03.service;

import com.bai_03.entity.AppUser;
import com.bai_03.entity.UserToken;
import com.bai_03.repository.AppUserRepository;
import com.bai_03.repository.UserTokenRepository;
import com.bai_03.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AuthService {
    @Autowired
    private AppUserRepository userRepository;
    @Autowired private UserTokenRepository tokenRepository;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder passwordEncoder;

    public Map<String, String> login(String username, String password) {
        AppUser user = userRepository.findByUsername(username).orElseThrow();
        if (!passwordEncoder.matches(password, user.getPassword())) throw new RuntimeException("Sai mật khẩu");

        UserToken session = new UserToken();
        session.setUser(user);
        session.setRevoked(false);
        session.setExpired(false);
        session = tokenRepository.save(session);

        String accessToken = jwtUtil.generateAccessToken(user.getUsername(), session.getId());
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        session.setRefreshToken(refreshToken);
        tokenRepository.save(session);

        return Map.of("accessToken", accessToken, "refreshToken", refreshToken);
    }

    public void logout(String username) {
        AppUser user = userRepository.findByUsername(username).orElseThrow();
        List<UserToken> activeSessions = tokenRepository.findByUser(user);

        activeSessions.stream()
                .filter(session -> !session.isRevoked())
                .forEach(session -> session.setRevoked(true));

        tokenRepository.saveAll(activeSessions);
    }
}