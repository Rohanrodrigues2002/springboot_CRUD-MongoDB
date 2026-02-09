package com.example.SpringMongoDB.Repository;

import com.example.SpringMongoDB.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student,Integer > {
}
