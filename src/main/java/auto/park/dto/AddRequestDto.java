package auto.park.dto;

import jakarta.validation.constraints.*;
import org.springframework.boot.convert.DataSizeUnit;

import java.math.BigDecimal;

public class AddRequestDto {
    @NotBlank(message = "Введите название заявки")
    @Size(max = 30, message = "Не более 30 символов")
    private String name;

    @NotBlank(message = "Введите автора")
    @Size(max = 50, message = "Не более 50 символов")
    private String author;

    @NotBlank(message = "Введите отдел")
    @Size(max = 50, message = "Не более 50 символов")
    private String departament;

    @NotBlank(message = "Введите описание")
    @Size(min = 3, max = 100, message = "Описание должно содержать от 3 до 100 символов")
    private String description;

    @NotBlank(message = "Введите категорию")
    @Size(max = 30, message = "Не более 30 символов")
    private String category;

    @NotNull(message = "Введите бюджет")
    @DecimalMin(value = "0.01", message = "Бюджет должен быть больше нуля")
    @Digits(integer = 10, fraction = 2)
    private BigDecimal budget;


    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getBudget() {
        return budget;
    }


    public String getCategory() {
        return category;
    }

    public String getDepartament() {
        return departament;
    }


    public void setName(String name) {
        this.name = name;
    }


    public void setAuthor(String author) {
        this.author = author;
    }

    public void setDepartament(String departament) {
        this.departament = departament;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

}
