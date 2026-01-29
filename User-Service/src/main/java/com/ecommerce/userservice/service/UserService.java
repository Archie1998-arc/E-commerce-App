package com.ecommerce.userservice.service
        ;

import com.ecommerce.userservice.domain.dto.UserDTO;

import java.util.List;

public interface UserService {
    List<UserDTO> findall();
    UserDTO findById(final Integer userId);
    UserDTO save(final UserDTO userDTO);
    UserDTO update(final UserDTO userDTO);
    UserDTO update(final Integer userId,final UserDTO userDTO);
    void deleteById(final Integer userId);
    UserDTO findByUserName(final String userName);

    void activateAccount(String email);
    void forgotPassword(String email);
    void resetPassword(String token, String newPassword);

}
