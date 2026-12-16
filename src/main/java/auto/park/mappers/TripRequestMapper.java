package auto.park.mappers;

import auto.park.dto.*;
import auto.park.models.entities.TripRequest;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

@Component
public class TripRequestMapper {

    public AddRequestDto toCommand(
            TripRequestCreateRequest body
    ) {
        AddRequestDto dto = new AddRequestDto();

        dto.setName(body.name());
        dto.setAuthor(body.author());
        dto.setDepartment(body.department());
        dto.setDescription(body.description());
        dto.setCategory(body.category());
        dto.setBudget(body.budget());

        return dto;
    }

    public TripRequestSummaryResponse toSummary(
            TripRequest request
    ) {
        return new TripRequestSummaryResponse(
                request.getId(),
                request.getName(),
                request.getAuthor(),
                request.getStatus()
        );
    }

    public TripRequestDetailsResponse toDetails(
            TripRequest request
    ) {
        return new TripRequestDetailsResponse(
                request.getId(),
                request.getName(),
                request.getAuthor(),
                request.getDepartment(),
                request.getDescription(),
                request.getCategory(),
                request.getBudget(),
                request.getStatus()
        );
    }

    public PageResponse<TripRequestSummaryResponse> toPage(
            Page<TripRequest> page
    ) {
        return new PageResponse<>(
                page.map(this::toSummary).getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }
}