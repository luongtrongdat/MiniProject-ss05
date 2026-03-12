package repository;

import model.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MenuRepository {

    private List<MenuItem> menu = new ArrayList<>();

    public void add(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> findAll() {
        return menu;
    }

}