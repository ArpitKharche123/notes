package edu.j2ee.spring_boot_e3.repository;

import edu.j2ee.spring_boot_e3.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
     //Derived Queries

    /*
        Select c from Customer c
        where c.email = ? and
        c.age = ?
     */
   Optional<Customer> findByEmailAndAge
   (String email, Integer age);


   @Query("""
           Select c from Customer c
           order by c.createdAt desc
           limit 1
           """)
   Optional<Customer> getLatestCustomer();
   // or
   //findTopByOrderByCreatedAtDesc();
}
