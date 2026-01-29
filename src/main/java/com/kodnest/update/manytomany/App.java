package com.kodnest.update.manytomany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.HashSet;
import java.util.Set;

public class App {

    public static void main(String[] args) {

        // Step 1: Load Hibernate configuration and build SessionFactory
        SessionFactory sessionFactory = new Configuration()
                .configure()
                .buildSessionFactory();

        // Step 2: Create Clubs
        Club club1 = new Club();
        club1.setClubName("Science Club");

        Club club2 = new Club();
        club2.setClubName("Music Club");

        // Step 3: Create a Student
        Student student = new Student();
        student.setName("Ravi Kumar");
        student.setEmail("ravi.kumar@gmail.com");

        // Step 4: Link student and clubs
        Set<Club> clubs = new HashSet<>();
        clubs.add(club1);
        clubs.add(club2);
        student.setClubs(clubs);

        // Step 5: Open a Hibernate session and begin a transaction
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        // Step 6: Save the student (clubs will be saved automatically because of the relationship)
        session.persist(student);

        // Step 7: Commit transaction and close resources
        transaction.commit();
        session.close();
        sessionFactory.close();

        System.out.println("✅ Student and their clubs saved successfully!");
    }
}
