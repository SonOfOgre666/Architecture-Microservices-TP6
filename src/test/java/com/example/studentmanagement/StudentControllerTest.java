package com.example.studentmanagement;

import com.example.studentmanagement.controller.StudentController;
import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService studentService;

    @Test
    void testSaveStudent() throws Exception {
        Student student = new Student();
        student.setId(1);
        student.setNom("Mido");

        Mockito.when(studentService.save(any(Student.class))).thenReturn(student);

        mockMvc.perform(post("/students/save")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nom\":\"Mido\",\"prenom\":\"Test\",\"dateNaissance\":\"1985-09-01\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    void testDeleteStudent() throws Exception {
        Mockito.when(studentService.delete(1)).thenReturn(true);
        mockMvc.perform(delete("/students/delete/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testFindAllStudents() throws Exception {
        Student student1 = new Student();
        Student student2 = new Student();
        Mockito.when(studentService.findAll()).thenReturn(Arrays.asList(student1, student2));

        mockMvc.perform(get("/students/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testCountStudents() throws Exception {
        Mockito.when(studentService.countStudents()).thenReturn(10L);
        mockMvc.perform(get("/students/count"))
                .andExpect(status().isOk())
                .andExpect(content().string("10"));
    }

    @Test
    void testFindByYear() throws Exception {
        Mockito.when(studentService.findNbrStudentByYear()).thenReturn(Arrays.asList());
        mockMvc.perform(get("/students/byYear"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(0));
    }
}