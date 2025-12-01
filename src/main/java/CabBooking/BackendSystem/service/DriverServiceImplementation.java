package CabBooking.BackendSystem.service;

import CabBooking.BackendSystem.config.JwtUtil;
import CabBooking.BackendSystem.domain.RideStatus;
import CabBooking.BackendSystem.domain.UserRole;
import CabBooking.BackendSystem.exception.DriverException;
import CabBooking.BackendSystem.modal.Driver;
import CabBooking.BackendSystem.modal.License;
import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.Vehicle;
import CabBooking.BackendSystem.repository.DriverRepository;
import CabBooking.BackendSystem.repository.LicenseRepository;
import CabBooking.BackendSystem.repository.RideRepository;
import CabBooking.BackendSystem.repository.VehicleRepository;
import CabBooking.BackendSystem.request.DriverSignupRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DriverServiceImplementation implements DriverService{


    @Autowired
    private DriverRepository driverRepository;
    @Autowired
    private Calculaters distanceCalculator;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private LicenseRepository licenseRepository;
    @Autowired
    private RideRepository rideRepository;


    @Override
    public Driver registerDriver(DriverSignupRequest driverSignupRequest) {
        License license = driverSignupRequest.getLicense();
        Vehicle vehicle = driverSignupRequest.getVehicle();

        License createdLicense = new License();
        createdLicense.setLicenseState(license.getLicenseState());
        createdLicense.setLicenseNumber(license.getLicenseNumber());
        createdLicense.setLicenseExpirationDate(license.getLicenseExpirationDate());
        createdLicense.setId(license.getId());

        License savedLicense = licenseRepository.save(createdLicense);

        Vehicle createdVehicle = new Vehicle();
        createdVehicle.setCapacity(vehicle.getCapacity());
        createdVehicle.setColor(vehicle.getColor());
        createdVehicle.setId(vehicle.getId());
        createdVehicle.setLicensePlate(vehicle.getLicensePlate());
        createdVehicle.setMake(vehicle.getMake());

        Vehicle savedVehicle = vehicleRepository.save(createdVehicle);

        Driver driver = new Driver();
        String encodedPassword = passwordEncoder.encode(driverSignupRequest.getPassword());
        driver.setEmail(driverSignupRequest.getEmail());
        driver.setName(driverSignupRequest.getName());
        driver.setMobile(driverSignupRequest.getMobile());
        driver.setPassword(encodedPassword);
        driver.setLicense(savedLicense);
        driver.setRole(UserRole.DRIVER);
        driver.setLatitude(driverSignupRequest.getLatitude());
        driver.setLongitude(driverSignupRequest.getLongitude());

        Driver createdDriver = driverRepository.save(driver);
        savedLicense.setDriver(createdDriver);
        savedVehicle.setDriver(createdDriver);

        licenseRepository.save(savedLicense);
        vehicleRepository.save(savedVehicle);

        return createdDriver;
    }

    @Override
    public List<Driver> getAvailableDrivers(double pickupLatitude, double pickupLongitude, Ride ride) {
        List<Driver> allDrivers = driverRepository.findAll();
        List<Driver> availableDriver = new ArrayList<>();

        for(Driver driver : allDrivers){
            if(driver.getCurrentRide()!=null && driver.getCurrentRide().getStatus()!= RideStatus.COMPLETED){
                continue;
            }
            if(ride.getDeclinedDrivers().contains(driver.getId())){
                System.out.println("its contains");
                continue;
            }
            double driverLatitude = driver.getLatitude();
            double driverLongitude = driver.getLongitude();
            double distance = distanceCalculator.calculateDistance(driverLatitude,driverLongitude,pickupLatitude,pickupLongitude);

            availableDriver.add(driver);
        }
        return availableDriver;
    }

    @Override
    public Driver findNearestDriver(List<Driver> availableDrivers, double pickupLatitude, double pickupLongitude) {
        double min = Double.MAX_VALUE;
        Driver nearestDriver = null;

        for(Driver driver : availableDrivers){
            double driverLatitude = driver.getLatitude();
            double driverLongitude = driver.getLongitude();
            double distance = distanceCalculator.calculateDistance(pickupLatitude,pickupLongitude,driverLatitude,driverLongitude);

            if(min>distance){
                min = distance;
                nearestDriver = driver;
            }
        }
        return nearestDriver;
    }

    @Override
    public Driver getReqDriverProfile(String jwt) throws DriverException {
        String email = jwtUtil.getEmailFromJwt(jwt);
        Driver driver = driverRepository.findByEmail(email);

        if(driver==null){
            throw new DriverException("driver not exist with email" + email);
        }
        return driver;
    }

    @Override
    public Ride getDriversCurrentRide(Integer driverId) throws DriverException {
        Driver driver = findDriverById(driverId);
        return driver.getCurrentRide();
    }

    @Override
    public List<Ride> getAllocatedRides(Integer driverId) throws DriverException {
        List<Ride> allocatedRides = driverRepository.getAllocatedRides(driverId);
        return allocatedRides;
    }

    @Override
    public Driver findDriverById(Integer driveId) throws DriverException {
        Optional<Driver> opt = driverRepository.findById(driveId);
        if(opt.isPresent()){
            return opt.get();
        }
        throw new DriverException("driver not exist with id " + driveId);
    }

    @Override
    public List<Ride> completedRides(Integer driverId) throws DriverException {
        List<Ride> rides = driverRepository.getCompletedRides(driverId);
        return rides;
    }
}
