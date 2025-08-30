package web.sekolah.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import web.sekolah.model.User;
import web.sekolah.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    // Buat akun guru oleh admin dengan default role & password
    public void createGuruByAdmin(User user) {
        user.setRole("ROLE_GURU");

        if (user.getPassword() == null || user.getPassword().isBlank()) {
            // Password kosong → pakai default
            user.setPassword(passwordEncoder.encode("password123"));
        } else {
            // Password diisi → pakai input admin
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        userRepository.save(user);
    }

    // Update data guru
    public void updateGuruByAdmin(Long id, User updatedUser) {
        User existingUser = getUserById(id);
        existingUser.setName(updatedUser.getName());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setRole(updatedUser.getRole());
        userRepository.save(existingUser);
    }
}
