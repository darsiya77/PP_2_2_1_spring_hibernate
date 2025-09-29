package hiber.dao;

import hiber.model.Car;
import hiber.model.User;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


@Repository
public class CarDaoImp implements CarDao {

    @Autowired
    private SessionFactory sessionFactory;


    @Override
    public User getCarUser(String model, int series) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Car where model = ?1 AND series = ?2", Car.class)
                .setParameter(1, model).setParameter(2, series).uniqueResult().getUser();
    }
}
