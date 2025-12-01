package CabBooking.BackendSystem.controller;

import CabBooking.BackendSystem.exception.UserException;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.User;
import CabBooking.BackendSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<User> findUserByIdHandler(@PathVariable Integer userId) throws UserException{
        System.out.println("Find by User ID");

        User user = userService.findUserById(userId);

        return new ResponseEntity<User>(user, HttpStatus.ACCEPTED);
    }

    @GetMapping("/rides/completed")
    public ResponseEntity<List<Ride>> getCompletedRidesHandler(@RequestHeader("Authorization") String jwt) throws UserException{

        User user = userService.getReqUserProfile(jwt);;
        List<Ride> rides = userService.completedRides(user.getId());

        return new ResponseEntity<>(rides,HttpStatus.ACCEPTED);
    }

    @GetMapping("/profile")
    public ResponseEntity<User> getReqUserProfileHandler(@RequestHeader("Authorization") String jwt) throws UserException{

        User user = userService.getReqUserProfile(jwt);

        return new ResponseEntity<User>(user,HttpStatus.ACCEPTED);
    }

}
