package com.nt.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.Entity.User;



@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

}
