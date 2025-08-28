
package com.hafiz.HashingExample;

import java.util.HashMap;
import java.util.Objects;

class Employee{
    int id;
    String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public boolean equals(Object obj) {
       if(this.hashCode() == obj.hashCode()) return true;
       if(getClass() == obj.getClass())return false;
       Employee emp = (Employee) obj;
       return id == emp.id && Objects.equals(name, emp.name);
    }

    @Override
    public String toString() {
        return "Employee{" + "id=" + id + ", name=" + name + '}' + " ";
    }
    
    
    
}
public class CustomHashing {
    public static void main(String[] args) {
        HashMap <Employee, String> map = new HashMap<>();
        map.put(new Employee(101, "Hafiz"),"Programmer");
        map.put(new Employee(102, "Fahad"),"Developer");
        map.put(new Employee(103, "Arif"),"Interpreter");
        
        System.out.println("Get: " + map.get(new Employee(101, "Hafiz")));
        System.out.println("Map: " + map.toString());
    
    }
    
    
    
}
