package example;

import jakarta.persistence.*;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();
        Person p = new Person("Jane Doe");
        em.persist(p);
        em.getTransaction().commit();

        Person found = em.find(Person.class, p.getId());
        System.out.println("Found: " + found);

        em.close();
        emf.close();
    }
}