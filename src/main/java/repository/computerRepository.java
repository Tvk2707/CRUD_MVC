package repository;

import entity.computer;
import jakarta.persistence.EntityManager;
import until.EntityManegerUntil;

import java.util.List;

public class computerRepository {

    public List<computer> getComputerList() {
        try (EntityManager em = EntityManegerUntil.getEntityManager()) {
            return em.createQuery("SELECT c FROM computer c", computer.class).getResultList();
        }
    }

    public void insertComputer(computer computer) {
        try (EntityManager em = EntityManegerUntil.getEntityManager()) {
            em.getTransaction().begin();
            em.persist(computer);
            em.getTransaction().commit();
        }
    }

    public computer getFindById(Long id) {
        try (EntityManager em = EntityManegerUntil.getEntityManager()) {
            return em.find(computer.class, id);
        }
    }

    public void getUpdateComputer(computer computer) {
        try (EntityManager em = EntityManegerUntil.getEntityManager()) {
            em.getTransaction().begin();
            em.merge(computer);
            em.getTransaction().commit();
        }
    }

    public void getDeleteComputer(Long id) {
        try (EntityManager em = EntityManegerUntil.getEntityManager()) {
            em.getTransaction().begin();
            computer computer = em.find(entity.computer.class,id);
            if (computer!= null){
                em.remove(computer);
            }
            em.getTransaction().commit();
        }
    }
}
