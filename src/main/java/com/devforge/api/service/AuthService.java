package com.devforge.api.service;

import com.devforge.api.model.User;
import com.devforge.api.repository.UserRepository;
import com.google.firebase.auth.FirebaseToken;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    @Transactional
    public User syncUser(FirebaseToken token) {
        return userRepository.findById(token.getUid())
                .map(existing -> updateUser(existing, token))
                .orElseGet(() -> createUser(token));
    }

    private User createUser(FirebaseToken token) {
        log.info("Creating new user: {}", token.getUid());
        return userRepository.save(User.builder()
                .firebaseUid(token.getUid())
                .email(token.getEmail())
                .displayName(token.getName())
                .photoUrl(token.getPicture())
                .emailVerified(token.isEmailVerified())
                .build());
    }

    private User updateUser(User user, FirebaseToken token) {
        user.setDisplayName(token.getName());
        user.setPhotoUrl(token.getPicture());
        user.setEmailVerified(token.isEmailVerified());
        return userRepository.save(user);
    }
}
