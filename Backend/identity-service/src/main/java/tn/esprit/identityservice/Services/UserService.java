package tn.esprit.identityservice.Services;

import tn.esprit.identityservice.Models.RoleName;
import tn.esprit.identityservice.Models.User;
import java.util.List;

public interface UserService {

    User createUser(
            User user,
            RoleName roleName,
            String shopName,
            String category,
            String address,
            Boolean merchantVerified,
            String displayName,
            String zone,
            Boolean charterAccepted,
            Boolean cookVerified
    );

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);
}
