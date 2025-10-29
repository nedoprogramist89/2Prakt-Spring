package com.mpt.journal.repository;

import com.mpt.journal.model.StudentModel;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

@Repository

public class InMemoryStudentRepository {
    private List<StudentModel> students = new ArrayList<>();
    private AtomicInteger idCounter = new AtomicInteger(1);

    public InMemoryStudentRepository() {
        initializeTestData();
    }

    private void initializeTestData() {
        String[] names = {"Иван", "Петр", "Мария", "Анна", "Сергей", "Елена", "Дмитрий", "Ольга", "Алексей", "Татьяна", "Николай", "Наталья", "Владимир", "Светлана", "Андрей"};
        String[] lastNames = {"Иванов", "Петров", "Сидоров", "Козлов", "Морозов", "Новиков", "Волков", "Соколов", "Лебедев", "Козлов", "Новиков", "Морозов", "Волков", "Соколов", "Лебедев"};
        String[] firstNames = {"Иванович", "Петрович", "Сергеевич", "Александрович", "Дмитриевич", "Владимирович", "Николаевич", "Андреевич", "Сергеевич", "Александрович", "Дмитриевич", "Владимирович", "Николаевич", "Андреевич", "Сергеевич"};
        String[] middleNames = {"Александрович", "Дмитриевич", "Сергеевич", "Николаевич", "Владимирович", "Андреевич", "Сергеевич", "Александрович", "Дмитриевич", "Николаевич", "Владимирович", "Андреевич", "Сергеевич", "Александрович", "Дмитриевич"};
        
        for (int i = 0; i < 15; i++) {
            StudentModel student = new StudentModel(0, names[i], lastNames[i], firstNames[i], middleNames[i]);
            student.setGroupId((i % 3) + 1);
            student.setDeleted(i >= 12);
            students.add(student);
        }
        idCounter.set(16);
    }

    public StudentModel addStudent(StudentModel student) {
        student.setId(idCounter.getAndIncrement());
        students.add(student);
        return student;
    }

    public StudentModel updateStudent(StudentModel student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return student;
            }
        }
        return null;
    }

    public void deleteStudent(int id) {
        students.removeIf(student -> student.getId() == id);
    }

    public boolean softDeleteStudent(int id) {
        StudentModel found = findStudentById(id);
        if (found == null) return false;
        found.setDeleted(true);
        return true;
    }

    public boolean restoreStudent(int id) {
        StudentModel found = findStudentById(id);
        if (found == null) return false;
        found.setDeleted(false);
        return true;
    }

    public List<StudentModel> findAllStudents() {
        return new ArrayList<>(students);
    }

    public StudentModel findStudentById(int id) {
        return students.stream()
                .filter(student -> student.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<StudentModel> searchByParameter(String name, String lastName, String firstName, String middleName, Integer groupId, Boolean includeDeleted) {
        return students.stream()
                .filter(s -> includeDeleted != null && includeDeleted ? true : !s.isDeleted())
                .filter(s -> name == null || s.getName() != null && s.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(s -> lastName == null || s.getLastName() != null && s.getLastName().toLowerCase().contains(lastName.toLowerCase()))
                .filter(s -> firstName == null || s.getFirstName() != null && s.getFirstName().toLowerCase().contains(firstName.toLowerCase()))
                .filter(s -> middleName == null || s.getMiddleName() != null && s.getMiddleName().toLowerCase().contains(middleName.toLowerCase()))
                .filter(s -> groupId == null || Objects.equals(s.getGroupId(), groupId))
                .collect(Collectors.toList());
    }

    public List<StudentModel> filter(String lastName, Integer groupId, Boolean onlyActive) {
        return students.stream()
                .filter(s -> lastName == null || (s.getLastName() != null && s.getLastName().toLowerCase().contains(lastName.toLowerCase())))
                .filter(s -> groupId == null || Objects.equals(s.getGroupId(), groupId))
                .filter(s -> onlyActive == null ? true : (onlyActive ? !s.isDeleted() : true))
                .collect(Collectors.toList());
    }

    public List<StudentModel> findPage(int page, int size, Boolean includeDeleted) {
        int pageSize = Math.max(size, 10);
        List<StudentModel> base = students.stream()
                .filter(s -> includeDeleted != null && includeDeleted ? true : !s.isDeleted())
                .collect(Collectors.toList());
        int from = Math.max(0, page) * pageSize;
        if (from >= base.size()) return new ArrayList<>();
        int to = Math.min(base.size(), from + pageSize);
        return base.subList(from, to);
    }

    public int count(Boolean includeDeleted) {
        if (includeDeleted != null && includeDeleted) return students.size();
        return (int) students.stream().filter(s -> !s.isDeleted()).count();
    }

    public int bulkDeleteHard(List<Integer> ids) {
        int before = students.size();
        students.removeIf(s -> ids.contains(s.getId()));
        return before - students.size();
    }

    public int bulkDeleteSoft(List<Integer> ids) {
        int affected = 0;
        for (Integer id : ids) {
            StudentModel s = findStudentById(id);
            if (s != null && !s.isDeleted()) {
                s.setDeleted(true);
                affected++;
            }
        }
        return affected;
    }
}
