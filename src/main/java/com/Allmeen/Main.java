package com.Allmeen;// Code to demonstrate the concept how to change table name and its column names


import com.Allmeen.People;
import com.Allmeen.Laptop;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Laptop lp= new Laptop();
        lp.setlaptopID("Apple01");
        lp.setbrand("Apple");
        lp.setModel("M3");
        lp.setstorage(512);

        Laptop lp2= new Laptop();
        lp2.setlaptopID("Dell02");
        lp2.setbrand("Dell");
        lp2.setModel("XPS");
        lp2.setstorage(512);

        Laptop lp3= new Laptop();
        lp3.setlaptopID("Asus03");
        lp3.setbrand("Asus");
        lp3.setModel("Rog");
        lp3.setstorage(1012);

        People p1= new People();
        p1.setSerialNo(101);
        p1.setName("Ibrahim A.S");
        p1.setaddress("Palestine");

        People p2= new People();
        p2.setSerialNo(102);
        p2.setName("Musa A.S");
        p2.setaddress("Egypt");

        p1.setLaptops(Arrays.asList(lp,lp2));
        p2.setLaptops(Arrays.asList(lp3));


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.Allmeen.People.class);
        cfg.addAnnotatedClass(com.Allmeen.Laptop.class);
        cfg.configure();

        SessionFactory sf= cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();

        session.persist(lp);
        session.persist(lp2);
        session.persist(lp3);
        session.persist(p1);
        session.persist(p2);

        transaction.commit();

        session.close();
        sf.close();

    }
}






/*

//code for deleting the data

package com.Allmeen;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1= new Student();

        s1.setRollNo(103);
        s1.setsName("Alisha");
        s1.setsAge(23);

        Configuration cfg= new Configuration(); // configuration is a class so you can create the object of it
        cfg.addAnnotatedClass(com.Allmeen.Student.class);
        cfg.configure();

        // Session factory is a heavy object and only will be used once
        SessionFactory sf= cfg.buildSessionFactory();
        Session session= sf.openSession(); // opening the session

        Transaction transaction = session.beginTransaction();
        s1= session.find(Student.class, 104);
        session.remove(s1); // it take object of the data
        transaction.commit();

        session.close(); //closing the session
        sf.close(); // closing the session factory
    }
}
*/


/*

//-- Code for updating the data in the database

package com.Allmeen;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1= new Student();

        s1.setRollNo(104);
        s1.setsName("Arslaan");
        s1.setsAge(20);


        Configuration cfg= new Configuration(); // configuration is the class so you can create the object of it
        cfg.addAnnotatedClass(com.Allmeen.Student.class);
        cfg.configure();
        SessionFactory sf= cfg.buildSessionFactory();

        Session session= sf.openSession(); // opening the session

        Transaction transaction = session.beginTransaction();

        session.merge(s1);  // merge method is basically works as update or insert means it updates the data and if the data isnt present it will insert the data

        transaction.commit();


        session.close(); //closing the session
        sf.close(); // closing the session factory
    }
}




/*
//--- Code for fetching the data from the database

package com.Allmeen;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Student s1= new Student();

        s1.setRollNo(103);
        s1.setsName("Alisha");
        s1.setsAge(23);

        Student s2=null;

        Configuration cfg= new Configuration(); // configuration is the class so you can create the object of it
        cfg.addAnnotatedClass(com.Allmeen.Student.class);
        cfg.configure();

        // Session factory is a heavy object and only will be used once
        SessionFactory sf= cfg.buildSessionFactory();
        Session session= sf.openSession(); // opening the session

        s2=  session.find(Student.class, 101);  // in find method you need to pass two values the type of object it will return and the data you want to fetch

        System.out.println(s2);

        session.close(); //closing the session
        sf.close(); // closing the session factory
    }
}



/*

//----Code to insert the data with hibernate without writing the sql query

package com.Allmeen;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

 Student s1= new Student();

        s1.setRollNo(103);
        s1.setsName("Alisha");
        s1.setsAge(23);

        Configuration cfg= new Configuration(); // configuration is the class so you can create the object of it
        cfg.addAnnotatedClass(com.Allmeen.Student.class);
        cfg.configure();

        // Session factory is a heavy object and only will be used once
        SessionFactory sf= cfg.buildSessionFactory();
        Session session= sf.openSession(); // opening the session

        Transaction transaction = session.beginTransaction(); // as transaction in an interface so begin interface is used to get the object of Transaction
        session.persist(s1);
        transaction.commit(); // you need to commit the transaction for finally updating the data in the table
        System.out.println(s1);

        session.close(); //closing the session
        sf.close(); // closing the session factory
    }
}

*/
