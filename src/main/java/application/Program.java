package application;

import entities.Pessoa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Program {
    public static void main(String[] args) {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("javaJpa-exemplo");
        EntityManager em = emf.createEntityManager();

//        para inserir um obj no banco de dados precisa instanciar antes
//        far o get transaction
//        em.getTransaction().begin();
//        em.persist(obj)
//        em.getTransaction().commit();


        Pessoa p = em.find(Pessoa.class, 3);

//        para remover com o JPA preicsa ser um obj monitorado(buscou ou inseriu) e ainda n fechou o entityManager
//        toda operacao que nao seja uma simples consulta precisa do em.getTransaction().begin(); e do em.getTransaction().commit();
        em.getTransaction().begin();
        em.remove(p);
        System.out.println(p);

        em.getTransaction().commit();

        System.out.println("realizado");
        em.close();
        emf.close();

    }
}
