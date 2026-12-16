package auto.park.web.api;

import auto.park.dto.*;
import auto.park.mappers.TripRequestMapper;
import auto.park.services.ParkService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.UUID;

@RestController
@RequestMapping(
        path = "/api/requests",
        produces = "application/json"
)
public class TripRequestRestController {

    private final ParkService service;

    private final TripRequestMapper mapper;

    public TripRequestRestController(
            ParkService service,
            TripRequestMapper mapper
    ) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public PageResponse<TripRequestSummaryResponse> list(

            @RequestParam(defaultValue = "0")
            @Min(0)
            @Max(1000000)
            int page,

            @RequestParam(defaultValue = "10")
            @Min(1)
            @Max(100)
            int size
    ) {
        var sort = Sort.by(
                Sort.Direction.DESC,
                "createdAt",
                "id"
        );

        var pageable = PageRequest.of(page, size, sort);

        return mapper.toPage(service.getPage(pageable));
    }

    @GetMapping("/{id}")
    public TripRequestDetailsResponse details(
            @PathVariable UUID id
    ) {
        return mapper.toDetails(service.parkDetails(id));
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<TripRequestDetailsResponse> create(
            @Valid @RequestBody TripRequestCreateRequest body
    ) {
        var created = mapper.toDetails(
                service.addRequest(mapper.toCommand(body))
        );

        var location = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(created.id())
                .toUri();

        return ResponseEntity.created(location).body(created);
    }

    @PutMapping(
            path = "/{id}",
            consumes = "application/json"
    )
    public TripRequestDetailsResponse update(
            @PathVariable UUID id,
            @Valid @RequestBody TripRequestCreateRequest body
    ) {
        return mapper.toDetails(
                service.updateRequest(id, mapper.toCommand(body))
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID id
    ) {
        service.removeRequest(id);

        return ResponseEntity.noContent().build();
    }
}