package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final List<Car> cars = createCarsList();

    private List<Car> createCarsList() {
        List<Car> carList = new ArrayList<>();
        carList.add(new Car("Toyota", "Camry", "2020"));
        carList.add(new Car("Honda", "Accord", "2019"));
        carList.add(new Car("BMW", "X5", "2021"));
        carList.add(new Car("Mercedes", "E-Class", "2022"));
        carList.add(new Car("Audi", "A4", "2018"));
        return carList;
    }

    @Override
    public List<Car> getCars(Integer carCount) {
        if (carCount == null || carCount <= 0) {
            return cars;
        }

        if (carCount >= cars.size()) {
            return cars;
        }

        return cars.subList(0, carCount);
    }
}