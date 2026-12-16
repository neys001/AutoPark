package auto.park.catalog;

import auto.park.model.Park;

import java.util.List;

public interface ParkCatalog {
    List<Park> findAll();

    boolean existsByName(String normalizedName);

    void add(Park park);

    int nextId();
}
