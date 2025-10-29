package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;

import java.util.List;

public interface StudentService {
    public List<StudentModel> findAllStudent();
    public StudentModel findStudentById(int id);
    public StudentModel addStudent(StudentModel student);
    public StudentModel updateStudent(StudentModel student);
    public void deleteStudent(int id);
    public boolean softDeleteStudent(int id);
    public boolean restoreStudent(int id);
    public List<StudentModel> searchByParameter(String name, String lastName, String firstName, String middleName, Integer groupId, Boolean includeDeleted);
    public List<StudentModel> filter(String lastName, Integer groupId, Boolean onlyActive);
    public List<StudentModel> findPage(int page, int size, Boolean includeDeleted);
    public int count(Boolean includeDeleted);
    public int bulkDeleteHard(List<Integer> ids);
    public int bulkDeleteSoft(List<Integer> ids);
}
