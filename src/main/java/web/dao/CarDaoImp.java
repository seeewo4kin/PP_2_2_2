package web.dao;

import org.springframework.stereotype.Repository;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarDaoImp implements CarDao {

    private final List<Car> cars;

    public CarDaoImp() {
        cars = new ArrayList<>();
        cars.add(new Car("Lada", "Vesta", "0000"));
        cars.add(new Car("Lada", "Vesta", "0001"));
        cars.add(new Car("Lada", "Vesta", "0002"));
        cars.add(new Car("Lada", "Vesta", "0003"));
        cars.add(new Car("Lada", "Vesta", "0004"));
    }

    @Override
    public List<Car> getCars() {
        return cars;
    }
}
