package example;

import jakarta.persistence.*;

// imp
@Entity
//Change table name
//@Table(name="emp")

public class Employee {
    // used to set as primary key .
    @Id
    private int empId;
    // used for change column name
    @Column(name="empName")
    private String name;
    // skip this value from tabel
   // @Transient
    private String tech;
    @OneToOne
    private Laptop laptop;
    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", name='" + name + '\'' +
                ", tech='" + tech + '\'' +
                ", laptop=" + laptop +
                '}';
    }
}
