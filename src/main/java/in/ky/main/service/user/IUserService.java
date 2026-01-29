package in.ky.main.service.user;

import in.ky.main.dto.UserDto;
import in.ky.main.model.User;
import in.ky.main.request.CreateUserRequest;
import in.ky.main.request.UserUpdateRequest;

public interface IUserService {

    User getUserById(Long userId);
    User createUser(CreateUserRequest request);
    User updateUser(UserUpdateRequest request, Long userId);
    void deleteUser(Long userId);

    UserDto convertUserToDto(User user);
}