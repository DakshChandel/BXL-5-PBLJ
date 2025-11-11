package com.sms.service;
import com.sms.dao.StudentDAO;
import com.sms.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FeeService {
    @Autowired
    private StudentDAO studentDAO;
    @Transactional
    public void payFees(int studentId, double amount) {
        Student s = studentDAO.getStudent(studentId);
        s.setBalance(s.getBalance() - amount);
        studentDAO.saveStudent(s);
    }
    @Transactional
    public void refundFees(int studentId, double amount) {
        Student s = studentDAO.getStudent(studentId);
        s.setBalance(s.getBalance() + amount);
        studentDAO.saveStudent(s);
    }
}