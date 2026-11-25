package auto.park.catalog;


import auto.park.model.Park;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class InMemoryParkCatalog implements ParkCatalog {

    private final List<Park> tasks = List.of(
            new Park(1,"Поездка на ВБ","Andrey", "Отдел логистики", "Перевозка №1", "грузовая", new BigDecimal(1000), "В процессе"),
            new Park(2,"Доставка в СПБ","Andrey", "Отдел логистики", "Перевозка №2", "грузовая", new BigDecimal(1000), "В процессе"),
            new Park(3,"Перевозка человека","Ivan", "Административный отдел", "Поездка", "служебная", new BigDecimal(10000), "В ожидании")
    );

    @Override
    public List<Park> findAll(){
        return tasks;
    }


}
