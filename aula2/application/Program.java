package aula2.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import aula2.entities.Employee;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Employee> list = new ArrayList<>();

        System.out.print("How many employee will be registered? ");
        Integer n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            
            System.out.println("Employee #" + i + ":");
            
            Integer id;
            while (true) {
                System.out.print("Id: ");
                id = sc.nextInt();
                if(existId(list, id)) {
                    System.out.println("ID just exist!");
                } else {
                    break;
                }
                
            }
            
            System.out.print("Name: ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Salary: ");
            Double salary = sc.nextDouble();
           list.add(new Employee(id, name, salary));  
            
        }

        System.out.println();
        System.out.print("Enter with ID's employee increase salary: ");
        int idIncrease = sc.nextInt();

        Employee choose = findById(list, idIncrease);

        if(choose == null) {
            System.out.println("ID does not exist! The end operation.");
        } else {
            System.out.print("Enter with porcentagem: ");
            Double porcentage = sc.nextDouble();
            choose.increaseSalary(porcentage);
        }
                  
        System.out.println();
        System.out.println("List of employees: ");
        for (Employee employee : list) {
            System.out.println(employee);  
        }
        sc.close();  
    }

    public static boolean existId(List<Employee> list, int id) {
        return findById(list, id) != null;
    }

    public static Employee findById(List<Employee> list, int id) {
        for (Employee employee : list) {
            if(employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

}
