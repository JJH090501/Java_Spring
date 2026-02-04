package com.spring.narshastudying.domain.domain.repository;

import com.spring.narshastudying.domain.domain.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    boolean existsByUsername(String username);
    Teacher findByUsername(String username);
}
