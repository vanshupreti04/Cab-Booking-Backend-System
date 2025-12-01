package CabBooking.BackendSystem.repository;

import CabBooking.BackendSystem.modal.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride,Integer> {
}
