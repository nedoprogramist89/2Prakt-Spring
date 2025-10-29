package com.mpt.journal.service;

import com.mpt.journal.model.StudentModel;
import com.mpt.journal.repository.InMemoryStudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
public class InMemoryStudentServiceImpl implements StudentService {

    private final InMemoryStudentRepository studentRepository;

    public InMemoryStudentServiceImpl(InMemoryStudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentModel> findAllStudent() {
        return studentRepository.findAllStudents();
    }

    @Override
    public StudentModel findStudentById(int id) {
        return studentRepository.findStudentById(id);
    }

    @Override
    public StudentModel addStudent(StudentModel student) {
        return studentRepository.addStudent(student);
    }

    @Override
    public StudentModel updateStudent(StudentModel student) {
        return studentRepository.updateStudent(student);
    }

    @Override
    public void deleteStudent(int id) {
        studentRepository.deleteStudent(id);
    }

    @Override
    public boolean softDeleteStudent(int id) {
        return studentRepository.softDeleteStudent(id);
    }

    @Override
    public boolean restoreStudent(int id) {
        return studentRepository.restoreStudent(id);
    }

    @Override
    public List<StudentModel> searchByParameter(String name, String lastName, String firstName, String middleName, Integer groupId, Boolean includeDeleted) {
        return studentRepository.searchByParameter(name, lastName, firstName, middleName, groupId, includeDeleted);
    }

    @Override
    public List<StudentModel> filter(String lastName, Integer groupId, Boolean onlyActive) {
        return studentRepository.filter(lastName, groupId, onlyActive);
    }

    @Override
    public List<StudentModel> findPage(int page, int size, Boolean includeDeleted) {
        return studentRepository.findPage(page, size, includeDeleted);
    }

    @Override
    public int count(Boolean includeDeleted) {
        return studentRepository.count(includeDeleted);
    }

    @Override
    public int bulkDeleteHard(List<Integer> ids) {
        return studentRepository.bulkDeleteHard(ids);
    }

    @Override
    public int bulkDeleteSoft(List<Integer> ids) {
        return studentRepository.bulkDeleteSoft(ids);
    }
}
