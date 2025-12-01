package CabBooking.BackendSystem.service;

import CabBooking.BackendSystem.exception.DriverException;
import CabBooking.BackendSystem.modal.Driver;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.request.DriverSignupRequest;

import java.util.List;

public interface DriverService {

    public Driver registerDriver(DriverSignupRequest driverSignupRequest);
    public List<Driver> getAvailableDrivers(double pickupLatitude, double pickupLongitude, Ride ride);
    public Driver findNearestDriver(List<Driver> availableDrivers,double pickupLatitude, double pickupLongitude);
    public Driver getReqDriverProfile(String jwt) throws DriverException;
    public Ride getDriversCurrentRide(Integer driverId) throws DriverException;
    public List<Ride> getAllocatedRides(Integer driverId) throws DriverException;
    public Driver findDriverById(Integer driveId) throws DriverException;
    public List<Ride> completedRides(Integer driverId) throws DriverException;

}
