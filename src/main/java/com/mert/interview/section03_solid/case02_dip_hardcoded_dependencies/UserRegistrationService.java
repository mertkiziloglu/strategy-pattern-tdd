package com.mert.interview.section03_solid.case02_dip_hardcoded_dependencies;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

// Kasitli olarak kotu yazilmis: DIP ihlal ediyor.
// Yuksek seviye servis, dusuk seviye concret siniflari kendisi new'liyor;
// dolayisiyla izole birim testi yapilamiyor.
public class UserRegistrationService {

    private final SmtpEmailSender emailSender;
    private final MySqlUserRepository userRepository;
    private int registeredCount = 0;
    private int emailsSent = 0;

    public UserRegistrationService() {
        this.emailSender = new SmtpEmailSender();
        this.userRepository = new MySqlUserRepository();
    }

    public void register(String email, String password) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email bos olamaz");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("password bos olamaz");
        }
        if (userRepository.existsByEmail(email)) {
            throw new IllegalStateException("zaten kayitli");
        }

        String passwordHash = hash(password);
        userRepository.save(email, passwordHash);
        registeredCount++;

        emailSender.send(email, "Hos geldin", "Kaydin tamamlandi.");
        emailsSent++;
    }

    public int getRegisteredCount() {
        return registeredCount;
    }

    public int getEmailsSent() {
        return emailsSent;
    }

    private static String hash(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }
}
