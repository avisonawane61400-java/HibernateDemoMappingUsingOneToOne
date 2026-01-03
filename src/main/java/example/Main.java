package example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Laptop laptop = new Laptop();
        laptop.setPrice(45000);
        laptop.setBrand("Dell");
        laptop.setName("DL90");
        laptop.setlId(1);

        Employee e = new Employee();
        e.setName("avinash");
        e.setEmpId(101);
        e.setTech("java");
        // if we dont pass below line , then  foreign key will be null
        e.setLaptop(laptop);



        Configuration cfg =  new Configuration();
        cfg.addAnnotatedClass(example.Employee.class);
        cfg.addAnnotatedClass(example.Laptop.class);
        cfg.configure();

        //Sessionnfactory
        SessionFactory sessionFactory = cfg.buildSessionFactory();
        Session session =sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(laptop);
        session.persist(e);
        transaction.commit();
        System.out.println(e);
        System.out.println(laptop);

    }
}