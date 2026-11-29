package tn.esprit.identityservice.Controllers;

import org.springframework.web.bind.annotation.*;
import tn.esprit.identityservice.Models.*;
import tn.esprit.identityservice.Services.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // CREATE
    @PostMapping("/add_users")
    public User createUser(

            // User fields
            @RequestParam String email,
            @RequestParam(required = false) String phone,
            @RequestParam String passwordHash,
            @RequestParam(required = false) String language,
            @RequestParam(required = false) AccountStatus status,
            @RequestParam(required = false, defaultValue = "0")
            double trustScore,

            // Role
            @RequestParam(required = false) RoleName roleName,

            // MerchantProfile fields
            @RequestParam(required = false) String shopName,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) Boolean merchantVerified,

            // CookProfile fields
            @RequestParam(required = false) String displayName,
            @RequestParam(required = false) String zone,
            @RequestParam(required = false) Boolean charterAccepted,
            @RequestParam(required = false) Boolean cookVerified
    ) {

        User user = new User();

        user.setEmail(email);
        user.setPhone(phone);
        user.setPasswordHash(passwordHash);
        user.setLanguage(language);
        user.setStatus(status);
        user.setTrustScore(trustScore);

        return userService.createUser(
                user,
                roleName,
                shopName,
                category,
                address,
                merchantVerified,
                displayName,
                zone,
                charterAccepted,
                cookVerified
        );
    }

    // READ ALL
    @GetMapping("/all_users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // READ BY ID
    @GetMapping("/get_user/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // UPDATE
    @PutMapping("/update/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}