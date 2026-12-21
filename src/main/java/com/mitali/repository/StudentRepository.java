package com.mitali.repository;

import com.mitali.entity.StudentTable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentTable, Integer> {
}
