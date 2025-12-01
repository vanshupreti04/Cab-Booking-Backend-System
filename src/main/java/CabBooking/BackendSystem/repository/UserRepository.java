package CabBooking.BackendSystem.repository;

import CabBooking.BackendSystem.modal.Ride;
import CabBooking.BackendSystem.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Integer> {
    public User findByEmail(String email);

    @Query("Select R From Ride R where R.status=COMPLETED AND R.user.id=:userId")
    public List<Ride> getCompletedRides(@Param("userId") Integer userId);
}