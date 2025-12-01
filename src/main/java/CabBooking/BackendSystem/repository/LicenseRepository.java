package CabBooking.BackendSystem.repository;

import CabBooking.BackendSystem.modal.License;
import CabBooking.BackendSystem.modal.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseRepository extends JpaRepository<License,Integer> {
}
