package auto.park.web;

import auto.park.dto.AddRequestDto;
import auto.park.model.Park;
import auto.park.services.ParkService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/requests")
public class ParkController {

    private final ParkService parkService;

    public ParkController(ParkService parkService) {
        this.parkService = parkService;
    }



    @GetMapping
    public String allrequests(Model model){
        model.addAttribute("requestsInfos", parkService.getAllPark());
        return "requests-all";
    }

    @GetMapping("/{requestName}")
    public String requestDetails(@PathVariable String requestName, Model model){
        model.addAttribute("requestDetails", parkService.ParkDetails(requestName));
        return "request-details";
    }


    @ModelAttribute("RequestModel")
    public AddRequestDto requestForm() {
        return new AddRequestDto();
    }

    @GetMapping("/add")
    public String addRequestForm(Model model) {
        model.addAttribute("editing", false);
        model.addAttribute("formHeading", "Новая заявка");
        model.addAttribute("submitLabel", "Создать заявку");
        return "request-add";
    }


    @PostMapping
    public String addRequest(
            @Valid @ModelAttribute("requestModel") AddRequestDto requestModel,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes
    ) {
        if (bindingResult.hasErrors()){
            model.addAttribute("editing", false);
            model.addAttribute("formHeading", "Новая заявка");
            model.addAttribute("submitLabel", "Создать заявку");
            return "request-add";
        }

        try {
            parkService.addRequest(requestModel);
        } catch (IllegalArgumentException exception) {
            bindingResult.rejectValue("name", "duplicate", exception.getMessage());

            model.addAttribute("editing", false);
            model.addAttribute("formHeading", "Новая заявка");
            model.addAttribute("submitLabel", "Создать заявку");
            return "request-add";
        }

        redirectAttributes.addFlashAttribute("successMessage", "Заявка '" + requestModel.getName() + "' успешно добавлена");

        return "redirect:/requests";
    }

    @GetMapping("/{requestName}/edit")
    public String editRequestForm(
            @PathVariable String requestName,
            Model model
    ) {
        Park request =
                parkService.ParkDetails(requestName);

        AddRequestDto form = new AddRequestDto();

        form.setName(request.name());
        form.setAuthor(request.author());
        form.setDepartament(request.departament());
        form.setDescription(request.description());
        form.setCategory(request.category());
        form.setBudget(request.budget());

        model.addAttribute("companyModel", form);
        model.addAttribute("editing", true);
        model.addAttribute("originalName", requestName);
        model.addAttribute("formHeading", "Изменение компании");
        model.addAttribute("submitLabel", "Сохранить изменения");
        return "request-add";
    }

    @PostMapping("/{requestName}")
    public String updateRequest(
            @PathVariable String requestName,
            @Valid @ModelAttribute("requestModel")
            AddRequestDto form,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("editing", true);
            model.addAttribute("originalName", requestName);
            model.addAttribute("formHeading", "Изменение заявки");
            model.addAttribute("submitLabel", "Сохранить изменения");

            return "request-add";
        }

        parkService.updateRequest(requestName, form);

        return "redirect:/requests";
    }

    @PostMapping("/{requestName}/delete")
    public String deleteRequest(
            @PathVariable String requestName,
            RedirectAttributes redirectAttributes
    ) {
        parkService.removeRequest(requestName);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Заявка удалена"
        );

        return "redirect:/requests";
    }

//    private String TaskFormat(Park park) {
//        return park.id() + " | " + park.name() + " | " + park.author() + " | " + park.departament() + " | " + park.description() + " | " + park.category() + " | " + park.budget() + " | " + park.status() + "\n";
//    }

//    @GetMapping(value = "/count", produces = "text/plain;charset=UTF-8")
//    @ResponseBody
//    public String countTasks(){
//        return "Всего заявок: " + parkService.CampusCount();
//    }


//    @RequestMapping(value = "/**", produces = "text/plain;charset=UTF-8")
//    @ResponseBody
//    public ResponseEntity<String> NotFoundSite(){
//        return ResponseEntity.status(404).body("""
//                Страница не найдена.
//                Попробуйте следующие адреса:
//                http://localhost:8080/
//                http://localhost:8080/tasks
//                http://localhost:8080/count""");
//    }
}
