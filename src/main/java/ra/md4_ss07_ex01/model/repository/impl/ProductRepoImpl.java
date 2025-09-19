package ra.md4_ss07_ex01.model.repository.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import ra.md4_ss07_ex01.model.entity.Product;
import ra.md4_ss07_ex01.model.repository.ProductRepository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class ProductRepoImpl implements ProductRepository {
    @Autowired
    SessionFactory sessionFactory;

    @Override
    public List<Product> findAll() {
        Session session = sessionFactory.openSession();
        TypedQuery<Product> query = session.createQuery("select P from Product P " , Product.class);
        List<Product> products = query.getResultList();
        session.close();
        return products;
    }

    @Override
    public void save(Product product) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.save(product);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public List<Product> findByName(String name) {
        Session session = sessionFactory.openSession();
        TypedQuery<Product> query = session.createQuery("select P from Product P where P.productName=:name", Product.class);
        List<Product> products = query.setParameter("name", name).getResultList();
        session.close();
        return products;
    }

    @Override
    public void update(Product product) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            session.update(product);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        } finally {
            session.close();
        }
    }

    @Override
    public Product findById(int id) {
        Session session = sessionFactory.openSession();
        Product product = session.get(Product.class, id);
        session.close();
        return product;
    }

    @Override
    public void delete(int id) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();
        try {
            Product product = session.get(Product.class, id);
            session.delete(product);
            transaction.commit();
        } catch (Exception e) {
            transaction.rollback();
        }  finally {
            session.close();
        }
    }
}
