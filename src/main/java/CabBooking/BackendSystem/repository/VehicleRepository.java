package CabBooking.BackendSystem.repository;

import CabBooking.BackendSystem.modal.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle,Integer> {
}
