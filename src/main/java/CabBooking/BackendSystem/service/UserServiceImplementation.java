package CabBooking.BackendSystem.service;

import CabBooking.BackendSystem.config.JwtUtil;
import CabBooking.BackendSystem.exception.UserException;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.User;
import CabBooking.BackendSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public User getReqUserProfile(String token) throws UserException {
        String email = jwtUtil.getEmailFromJwt(token);
        User user = userRepository.findByEmail(email);

        if(user!=null){
            return user;
        }
        throw new UserException("Invalid token");
    }

    @Override
    public User findUserById(Integer id) throws UserException {
        Optional<User> otp = userRepository.findById(id);

        if(otp.isPresent()){
            return otp.get();
        }
        throw new UserException("user not found with id " + id);
    }

    @Override
    public List<Ride> completedRides(Integer userId) throws UserException {
        List<Ride> completedRides = userRepository.getCompletedRides(userId);
        return completedRides;
    }
}
