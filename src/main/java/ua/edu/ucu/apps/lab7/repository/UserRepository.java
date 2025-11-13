package ua.edu.ucu.apps.lab7.repository;

import org.springframework.stereotype.Repository;
import ua.edu.ucu.apps.lab7.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface UserRepository extends JpaRepository<AppUser, Long>{

    
}