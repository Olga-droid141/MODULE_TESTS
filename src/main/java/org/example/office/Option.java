package org.example.office;

import org.example.office.db.dao.department.DepartmentRepo;
import org.example.office.db.dao.employee.EmployeeDao;
import org.example.office.db.dao.employee.EmployeeRepo;
import org.example.office.entity.Department;
import org.example.office.entity.Employee;

import java.util.List;
import java.util.Scanner;

public enum Option {
    AddEmployee {
        String getText() {
            return this.ordinal() + ".Добавить сотрудника";
        }

        void action() {
            System.out.println("Введите его id:");
            int id = sc.nextInt();
            System.out.println("Введите его имя:");
            String name = sc.next();
            System.out.println("Введите id отдела:");
            int depid = sc.nextInt();
            serv.addEmployee(new Employee(id, name, depid));
        }
    },
    DeleteEmployee {
        String getText() {
            return this.ordinal() + ".Удалить сотрудника";
        }

        void action() {
            System.out.println("Введите его id:");
            int id = sc.nextInt();
            serv.removeEmployee(new Employee(id, "", 0));
        }
    },
    AddDepartment {
        String getText() {
            return this.ordinal() + ".Добавить отдел";
        }

        void action() {
            System.out.println("Введите его id:");
            int id = sc.nextInt();
            System.out.println("Введите его название:");
            String name = sc.next();
            serv.addDepartment(new Department(id, name));
        }
    },
    DeleteDepartment {
        String getText() {
            return this.ordinal() + ".Удалить отдел";
        }

        void action() {
            System.out.println("Введите его id:");
            int id = sc.nextInt();
            serv.removeDepartment(new Department(id, ""));
        }
    },
    CLEAR_DB {
        String getText() {
            return this.ordinal() + ".Сбросить базу данных";
        }

        void action() {
            serv.createDB();
        }

    },
    PRINT_DEPS {
        String getText() {
            return this.ordinal() + ".Вывести на экран все отделы";
        }

        void action() {
            System.out.println("------------------------------------");
            List<Department> departments = serv.getAllDepartments();
            departments.forEach(d -> System.out.println(d.getDepartmentID() + "\t" + d.getName()));
                System.out.println("------------------------------------");
        }
    },
    PRINT_EMPLOYEES {
        String getText() {
            return this.ordinal() + ".Вывести на экран всех сотрудников";
        }

        void action() {
                System.out.println("------------------------------------");
                List<Employee> employees = serv.getAllEmployee();
                employees.forEach(e-> System.out.println(e.getEmployeeId()+ "\t"+ e.getName() +"\t" + e.getDepartmentId()));
                System.out.println("------------------------------------");
        }
    },
    EXIT {
        String getText() {
            return this.ordinal() + ".Выход";
        }

        void action() {
            System.out.println("выход");
        }
    },
    ;

    Scanner sc = new Scanner(System.in);

    abstract String getText();

    abstract void action();

    Service serv = new Service(new DepartmentRepo(), new EmployeeRepo());
}
