package hiber.service;

import hiber.model.User;

public interface CarService {
    User getCarUser(String model, int series);
}
