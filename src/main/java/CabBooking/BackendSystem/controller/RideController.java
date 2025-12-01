package CabBooking.BackendSystem.controller;

import CabBooking.BackendSystem.Dtos.RideDTO;
import CabBooking.BackendSystem.Dtos.mapper.DtoMapper;
import CabBooking.BackendSystem.exception.DriverException;
import CabBooking.BackendSystem.exception.RideException;
import CabBooking.BackendSystem.exception.UserException;
import CabBooking.BackendSystem.modal.Driver;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.User;
import CabBooking.BackendSystem.request.RideRequest;
import CabBooking.BackendSystem.request.StartRideRequest;
import CabBooking.BackendSystem.response.MessageResponse;
import CabBooking.BackendSystem.service.DriverService;
import CabBooking.BackendSystem.service.RideService;
import CabBooking.BackendSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/rides")
public class RideController {

    @Autowired
    private RideService rideService;

    @Autowired
    private DriverService driverService;

    @Autowired
    private UserService userService;


    @PostMapping("/request")
    public ResponseEntity<RideDTO> userRequestRideHandler(@RequestBody RideRequest rideRequest, @RequestHeader("Authorization") String jwt) throws UserException, DriverException {

        User user = userService.getReqUserProfile(jwt);
        Ride ride = rideService.requestRide(rideRequest,user);
        RideDTO rideDTO = DtoMapper.toRideDto(ride);

        return new ResponseEntity<>(rideDTO, HttpStatus.ACCEPTED);
    }

    @PutMapping("/{rideId}/accept")
    public ResponseEntity<MessageResponse> acceptRideHandler(@PathVariable Integer rideId) throws UserException, RideException{
        rideService.acceptRide(rideId);
        MessageResponse res = new MessageResponse("Ride Accepted by Driver");
        return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    }

    @PutMapping("/{rideId}/decline")
    public ResponseEntity<MessageResponse> declineRideHandler(@RequestHeader("Authorization") String jwt, @PathVariable Integer rideId) throws UserException,RideException,DriverException{

        Driver driver = driverService.getReqDriverProfile(jwt);
        rideService.declineRide(rideId,driver.getId());
        MessageResponse res = new MessageResponse("Ride declined by the Driver.");

        return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    }

    @PutMapping("/{rideId}/start")
    public ResponseEntity<MessageResponse> rideStartHandler(@PathVariable Integer rideId, @RequestBody StartRideRequest req) throws UserException,RideException,DriverException{

        rideService.startRide(rideId,req.getOtp());
        MessageResponse res = new MessageResponse("Ride is Started");

        return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    }

    @PutMapping("/{rideId}/complete")
    public ResponseEntity<MessageResponse> rideCompleteHandler(@PathVariable Integer rideId) throws UserException,RideException,DriverException{

        rideService.completeRide(rideId);
        MessageResponse res = new MessageResponse("Ride is Completed. Thank You for Booking Cab");

        return new ResponseEntity<>(res,HttpStatus.ACCEPTED);
    }

    @GetMapping("/{rideId}")
    public ResponseEntity<RideDTO> findRideByIdHandler(@PathVariable Integer rideId, @RequestHeader("Authorization") String jwt) throws UserException,RideException,DriverException{

        User user = userService.getReqUserProfile(jwt);
        Ride ride = rideService.findRideById(rideId);
        RideDTO rideDto = DtoMapper.toRideDto(ride);

        return new ResponseEntity<RideDTO>(rideDto,HttpStatus.ACCEPTED);
    }
}
