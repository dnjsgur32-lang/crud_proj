package com.ljh.crud.crud_proj.mapper;

import com.ljh.crud.crud_proj.domain.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {
    List<Student> findAll();
}
