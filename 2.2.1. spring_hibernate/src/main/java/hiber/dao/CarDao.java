package hiber.dao;

import hiber.model.User;

public interface CarDao {
    User getCarUser(String model, int series);
}
