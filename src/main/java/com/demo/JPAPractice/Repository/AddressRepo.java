package com.demo.JPAPractice.Repository;

import com.demo.JPAPractice.Entity.Address;
import com.demo.JPAPractice.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<Address,Long> {
}
