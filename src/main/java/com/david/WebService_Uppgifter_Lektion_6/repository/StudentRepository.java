package com.david.WebService_Uppgifter_Lektion_6.repository;


import com.david.WebService_Uppgifter_Lektion_6.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    @Query ("SELECT s FROM Student s WHERE s.name = :name")
    List<Student> findByName(String name);

}
