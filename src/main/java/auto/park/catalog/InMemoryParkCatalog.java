package auto.park.catalog;


import auto.park.model.Park;
import org.springframework.stereotype.Repository;
import java.util.concurrent.atomic.AtomicInteger;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InMemoryParkCatalog implements ParkCatalog {

    private final List<Park> tasks = new ArrayList<>( List.of(
            new Park(1,"Поездка на ВБ","Andrey", "Отдел логистики", "Перевозка №1", "грузовая", new BigDecimal(1000), "В процессе"),
            new Park(2,"Доставка в СПБ","Andrey", "Отдел логистики", "Перевозка №2", "грузовая", new BigDecimal(1000), "В процессе"),
            new Park(3,"Перевозка человека","Ivan", "Административный отдел", "Поездка", "служебная", new BigDecimal(10000), "В ожидании")
    ));

    @Override
    public List<Park> findAll(){
        return tasks;
    }


    @Override
    public boolean existsByName(String normalizedName){
        return tasks.stream().allMatch(park -> park.name().equalsIgnoreCase(normalizedName));
    }

    @Override
    public void add(Park park) {
        tasks.add(park);
    }

    private final AtomicInteger idGenerator = new AtomicInteger(4);

    @Override
    public int nextId(){
        return idGenerator.getAndIncrement();
    }
}
