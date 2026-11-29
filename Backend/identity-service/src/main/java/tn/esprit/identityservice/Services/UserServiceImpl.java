package tn.esprit.identityservice.Services;

import tn.esprit.identityservice.Models.*;
import tn.esprit.identityservice.Repositories.RoleRepository;
import tn.esprit.identityservice.Repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public User createUser(
            User user,
            RoleName roleName,
            String shopName,
            String category,
            String address,
            Boolean merchantVerified,
            String displayName,
            String zone,
            Boolean charterAccepted,
            Boolean cookVerified) {

        // 1. Default role = MERCHANT
        if (roleName == null) {
            roleName = RoleName.MERCHANT;
        }

        // 2. Find the role in database
        RoleName selectedRole = roleName;

        Role role = roleRepository.findByName(selectedRole)
                .orElseGet(() -> roleRepository.save(
                        new Role(null, selectedRole)
                ));

        // 3. Assign role to user
        user.addRole(role);

        // 4. Create MerchantProfile if role = MERCHANT
        if (selectedRole == RoleName.MERCHANT) {

            MerchantProfile profile = new MerchantProfile();

            profile.setShopName(shopName);
            profile.setCategory(category);
            profile.setAddress(address);
            profile.setVerified(
                    merchantVerified != null && merchantVerified
            );

            user.setMerchantProfile(profile);
        }

        // 5. Create CookProfile if role = COOK
        if (selectedRole == RoleName.COOK) {

            CookProfile profile = new CookProfile();

            profile.setDisplayName(displayName);
            profile.setZone(zone);
            profile.setCharterAccepted(
                    charterAccepted != null && charterAccepted
            );
            profile.setVerified(
                    cookVerified != null && cookVerified
            );

            user.setCookProfile(profile);
        }

        // 6. Save user and associated profile
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public User updateUser(Long id, User user) {

        User existingUser = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setPasswordHash(user.getPasswordHash());
        existingUser.setLanguage(user.getLanguage());
        existingUser.setStatus(user.getStatus());
        existingUser.setTrustScore(user.getTrustScore());

        return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = getUserById(id);
        userRepository.delete(user);
    }
}
