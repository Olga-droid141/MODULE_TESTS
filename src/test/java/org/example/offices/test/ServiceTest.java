package org.example.offices.test;

import com.github.javafaker.Faker;
import org.example.office.Service;
import org.example.office.entity.Department;
import org.example.office.entity.Employee;
import org.example.offices.test.mock.DepartmentRepoMock;
import org.example.offices.test.mock.EmployeeRepoMock;
import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ServiceTest {

    private static Service service;

    @BeforeAll
    public static void beforeAll() {
        service = new Service(new DepartmentRepoMock(), new EmployeeRepoMock());
    }

    @Order(1)
    @RepeatedTest(3)
    public void addDepartmentTest(RepetitionInfo repetitionInfo) {
        Department testDepartment = new Department(repetitionInfo.getCurrentRepetition() + 1,
                Faker.instance().company().name());
        service.addDepartment(testDepartment);
        Assertions.assertTrue(service.getAllDepartments().contains(testDepartment));
    }

    @Test
    @Order(2)
    public void findAllDepartmentTest() {
        Assertions.assertEquals(3, service.getAllDepartments().size());
    }

    @Order(3)
    @RepeatedTest(4)
    public void addEmployeeTest(RepetitionInfo repetitionInfo) {
        Employee employee = new Employee(repetitionInfo.getCurrentRepetition() + 1,
                Faker.instance().funnyName().name(),
                Faker.instance().random().nextInt(1, 3));
        service.addEmployee(employee);
        Assertions.assertTrue(service.getAllEmployee().contains(employee));
    }

    @Test
    @Order(4)
    public void findAllEmployeesTest() {
        Assertions.assertEquals(4, service.getAllEmployee().size());
    }

    @Test
    @Order(5)
    public void deleteDepartment(){
        Department testDepartment = new Department(4,Faker.instance().company().name());
        service.addDepartment(testDepartment);
        Employee testEmployee = new Employee(5, Faker.instance().funnyName().name(), 4);
        service.addEmployee(testEmployee);
        service.removeDepartment(testDepartment);

        Assertions.assertFalse(service.getAllDepartments().contains(testDepartment));
        Assertions.assertFalse(service.getAllEmployee().contains(testEmployee));
    }

    @Test
    @Order(6)
    public void deleteEmployee() {
        Employee testEmployee = new Employee(5, Faker.instance().funnyName().name(), 4);
        service.addEmployee(testEmployee);
        service.removeEmployee(testEmployee);
        Assertions.assertFalse(service.getAllEmployee().contains(testEmployee));
    }
}
