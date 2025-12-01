package CabBooking.BackendSystem.service;

import CabBooking.BackendSystem.exception.DriverException;
import CabBooking.BackendSystem.exception.RideException;
import CabBooking.BackendSystem.modal.Driver;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.User;
import CabBooking.BackendSystem.request.RideRequest;

public interface RideService {

    public Ride requestRide(RideRequest rideRequest, User user) throws DriverException;
    public Ride createdRideRequest(User user, Driver nearestDriver, double pickupLatitude, double pickupLongitude, double destinationLatitude, double destinationLongitude, String pickupArea, String destinationArea);
    public void acceptRide(Integer rideId) throws RideException;
    public void declineRide(Integer rideId, Integer driverId) throws RideException;
    public void startRide(Integer rideId, int otp) throws RideException;
    public void completeRide(Integer rideId) throws RideException;
    public void cancelRide(Integer rideId) throws RideException;
    public Ride findRideById(Integer rideId) throws RideException;
}
