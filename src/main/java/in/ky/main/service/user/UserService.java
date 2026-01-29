package in.ky.main.service.user;

import in.ky.main.dto.UserDto;
import in.ky.main.exceptions.AlreadyExistsException;
import in.ky.main.exceptions.ResourceNotFoundException;
import in.ky.main.model.User;
import in.ky.main.repository.UserRepository;
import in.ky.main.request.CreateUserRequest;
import in.ky.main.request.UserUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));
    }

    @Override
    public User createUser(CreateUserRequest request) {
    	if(userRepository.existsByEmail(request.getEmail())) {
    		throw new AlreadyExistsException("Oops! "+request.getEmail()+" already exists!");
    	}
    	User user=new User();
    	user.setEmail(request.getEmail());
    	user.setPassword(request.getPassword());
    	user.setFirstName(request.getFirstName());
    	user.setLastName(request.getLastName());
    	return userRepository.save(user);
    }

    @Override
    public User updateUser(UserUpdateRequest request, Long userId) {
    	User existingUser=userRepository.findById(userId)
    			.orElseThrow(()->new ResourceNotFoundException("User not found!"));
    	
            existingUser.setFirstName(request.getFirstName());
            existingUser.setLastName(request.getLastName());
            return userRepository.save(existingUser);
    }

    @Override
    public void deleteUser(Long userId) {
       User user= userRepository.findById(userId)
        .orElseThrow(()->new ResourceNotFoundException("User not found!"));
        userRepository.delete(user);
    }

    @Override
    public UserDto convertUserToDto(User user) {
        return modelMapper.map(user, UserDto.class);
    }
    
}