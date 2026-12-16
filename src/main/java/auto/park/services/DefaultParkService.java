package auto.park.services;


import auto.park.repositories.TripRequestRepository;
import auto.park.dto.AddRequestDto;
import auto.park.models.entities.TripRequest;
import auto.park.services.exceptions.RequestNotFoundException;
import org.springframework.stereotype.Service;
import auto.park.models.enums.RequestStatus;
import org.springframework.data.domain.Sort;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

@Service
public class DefaultParkService implements ParkService {

    private final TripRequestRepository tripRequestRepository;

    public DefaultParkService(TripRequestRepository tripRequestRepository){
        this.tripRequestRepository = tripRequestRepository;

    }

    @Override
    public List<TripRequest> getAllPark(){

        return tripRequestRepository.findAll(
                Sort.by(Sort.Direction.DESC, "createdAt")
        );
    }

    @Override
    public long requestCount(){
        return tripRequestRepository.count();
    }

    @Override
    public TripRequest parkDetails(UUID id) {
        return tripRequestRepository.findById(id).orElseThrow(() -> new RequestNotFoundException(id));
    }

    @Override
    @Transactional
    public TripRequest addRequest(AddRequestDto source){

        TripRequest request = new TripRequest();
        fillRequest(request, source);
        request.setStatus(RequestStatus.PENDING);
        tripRequestRepository.save(request);

        return tripRequestRepository.save(request);
    }


    @Override
    @Transactional
    public TripRequest updateRequest(UUID id, AddRequestDto source) {

        TripRequest request = parkDetails(id);
        fillRequest(request, source);

        return request;
    }

    @Override
    @Transactional
    public void removeRequest(UUID id) {

        TripRequest request = parkDetails(id);

        tripRequestRepository.delete(request);
    }

    private void fillRequest(
            TripRequest request,
            AddRequestDto source
    ) {
        request.setName(source.getName().trim());
        request.setAuthor(source.getAuthor().trim());
        request.setDepartment(source.getDepartment().trim());
        request.setDescription(source.getDescription().trim());
        request.setCategory(source.getCategory().trim());
        request.setBudget(source.getBudget());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<TripRequest> getPage(Pageable pageable){
        return tripRequestRepository.findAll(pageable);
    }
}
