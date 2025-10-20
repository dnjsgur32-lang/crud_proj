package com.ljh.crud.crud_proj.service;

import com.ljh.crud.crud_proj.domain.Student;
import com.ljh.crud.crud_proj.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {
    private final StudentMapper studentMapper;

    public List<Student> getAllStudents() {
        return studentMapper.findAll();
        //       DB연결 전에 테스트
//        List<Student> students = new ArrayList<>();
//        students.add(new Student() {
//            {
//                setId(1L);
//                setName("홍길동");
//            }
//        });
//        students.add(new Student() {
//            {
//                setId(2L);
//                setName("이몽룡");
//            }
//        });
//        students.add(new Student() {
//            {
//                setId(3L);
//                setName("성춘향");
//            }
//        });
//
//
//        return students;
    }
}
