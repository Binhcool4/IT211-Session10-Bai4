package ra.edu.ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ex4.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}

