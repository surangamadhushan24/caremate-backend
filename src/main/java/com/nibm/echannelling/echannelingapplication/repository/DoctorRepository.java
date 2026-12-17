package com.nibm.echannelling.echannelingapplication.repository;

import com.nibm.echannelling.echannelingapplication.entity.Doctor;
import com.nibm.echannelling.echannelingapplication.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import org.springframework.data.jpa.repository.Query;


public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    @Query("SELECT d FROM Doctor d WHERE d.user.email = :email")
    Optional<Doctor> findByEmail(String email);
    Page<Doctor> findAll(Pageable pageable);
    Optional<Doctor> findByUser_Email(String email);
    Optional<Doctor> findByUser(User user);
    Page<Doctor> findBySpecialty(String specialty, Pageable pageable);
    Optional<Doctor> findByUserEmail(String email);
}
