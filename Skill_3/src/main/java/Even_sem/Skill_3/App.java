package Even_sem.Skill_3;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Product.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        // -------------------------
        // 1️⃣ Insert Products
        // -------------------------

        Product p1 = new Product();
        p1.setId(2);
        p1.setName("Mouse");
        p1.setDescription("Accessories");
        p1.setPrice(500);
        p1.setQuantity(25);
        session.persist(p1);

        Product p2 = new Product();
        p2.setId(3);
        p2.setName("Keyboard");
        p2.setDescription("Accessories");
        p2.setPrice(1500);
        p2.setQuantity(15);
        session.persist(p2);

        Product p3 = new Product();
        p3.setId(4);
        p3.setName("Phone");
        p3.setDescription("Electronics");
        p3.setPrice(30000);
        p3.setQuantity(8);
        session.persist(p3);

        tx.commit();  // commit insert

        // -------------------------
        // 2️⃣ Sorting by Price ASC
        // -------------------------

        session.beginTransaction();

        Query<Product> q1 = session.createQuery(
                "FROM Product ORDER BY price ASC", Product.class);

        List<Product> list1 = q1.list();

        System.out.println("---- Price ASC ----");
        for (Product p : list1) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        // -------------------------
        // 3️⃣ Sorting by Quantity DESC
        // -------------------------

        Query<Product> q2 = session.createQuery(
                "FROM Product ORDER BY quantity DESC", Product.class);

        List<Product> list2 = q2.list();

        System.out.println("---- Quantity DESC ----");
        for (Product p : list2) {
            System.out.println(p.getName() + " - " + p.getQuantity());
        }

        // -------------------------
        // 4️⃣ Pagination (First 3)
        // -------------------------

        Query<Product> q3 = session.createQuery(
                "FROM Product", Product.class);

        q3.setFirstResult(0);
        q3.setMaxResults(3);

        List<Product> page1 = q3.list();

        System.out.println("---- First 3 Products ----");
        for (Product p : page1) {
            System.out.println(p.getName());
        }

        // -------------------------
        // 5️⃣ Aggregate - Count
        // -------------------------

        Query<Long> q4 = session.createQuery(
                "SELECT COUNT(p) FROM Product p", Long.class);

        Long count = q4.uniqueResult();
        System.out.println("Total Products: " + count);

        // -------------------------
        // 6️⃣ LIKE Example
        // -------------------------

        Query<Product> q5 = session.createQuery(
                "FROM Product WHERE name LIKE 'M%'", Product.class);

        List<Product> likeList = q5.list();

        System.out.println("---- Names Starting with M ----");
        for (Product p : likeList) {
            System.out.println(p.getName());
        }

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}
