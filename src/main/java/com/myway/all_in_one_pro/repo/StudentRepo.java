package com.myway.all_in_one_pro.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.myway.all_in_one_pro.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {

}
