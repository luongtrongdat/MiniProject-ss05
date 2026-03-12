package service;

import model.MenuItem;
import repository.MenuRepository;

import java.util.List;
import java.util.stream.Collectors;

public class MenuService {

    private MenuRepository repo = new MenuRepository();

    public void addItem(MenuItem item) {
        repo.add(item);
    }

    public List<MenuItem> searchByName(String name) {

        return repo.findAll()
                .stream()
                .filter(i -> i.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<MenuItem> searchByPrice(double min, double max) {

        return repo.findAll()
                .stream()
                .filter(i -> i.getPrice() >= min && i.getPrice() <= max)
                .collect(Collectors.toList());
    }

}