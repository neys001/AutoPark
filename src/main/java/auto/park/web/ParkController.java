package auto.park.web;

import auto.park.model.Park;
import auto.park.services.ParkService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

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
