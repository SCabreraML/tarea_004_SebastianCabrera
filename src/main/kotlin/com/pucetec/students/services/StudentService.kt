package com.pucetec.students.services

import com.pucetec.students.dto.StudentRequest
import com.pucetec.students.dto.StudentResponse
import com.pucetec.students.entities.Student
import com.pucetec.students.repositories.StudentRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class StudentService(
    private val studentRepository: StudentRepository
) {

    private val logger = LoggerFactory.getLogger(StudentService::class.java)

    fun createStudent(request: StudentRequest): StudentResponse {
        logger.info("Creating student: ${request.name}")

        // Verificar si el email ya existe
        if (studentRepository.findByEmail(request.email) != null) {
            throw RuntimeException("Email already exists")
        }

        val studentToSave = Student(
            name = request.name,
            email = request.email
        )

        val savedStudent = studentRepository.save(studentToSave)

        logger.info("Student saved with id: ${savedStudent.id}")

        return StudentResponse(
            id = savedStudent.id!!,
            name = savedStudent.name,
            email = savedStudent.email
        )
    }

    fun getAllStudents(): List<StudentResponse> {
        logger.info("Getting all students list")

        return studentRepository.findAll().map { student ->
            StudentResponse(
                id = student.id!!,
                name = student.name,
                email = student.email
            )
        }
    }
}