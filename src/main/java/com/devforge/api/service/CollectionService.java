package com.devforge.api.service;

import com.devforge.api.dto.request.CollectionRequest;
import com.devforge.api.dto.response.CollectionResponse;
import com.devforge.api.exception.ApiException;
import com.devforge.api.model.Collection;
import com.devforge.api.model.User;
import com.devforge.api.repository.CollectionRepository;
import com.devforge.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CollectionService {

    private final CollectionRepository collectionRepository;
    private final UserRepository userRepository;

    public List<CollectionResponse> getAll(String uid) {
        return collectionRepository.findByUserFirebaseUid(uid)
                .stream().map(CollectionResponse::from).toList();
    }

    @Transactional
    public CollectionResponse create(String uid, CollectionRequest req) {
        User user = userRepository.findById(uid)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        Collection col = Collection.builder()
                .user(user)
                .name(req.getName())
                .description(req.getDescription())
                .build();
        return CollectionResponse.from(collectionRepository.save(col));
    }

    @Transactional
    public CollectionResponse update(String uid, Long id, CollectionRequest req) {
        Collection col = findOwned(uid, id);
        col.setName(req.getName());
        col.setDescription(req.getDescription());
        return CollectionResponse.from(collectionRepository.save(col));
    }

    @Transactional
    public void delete(String uid, Long id) {
        collectionRepository.delete(findOwned(uid, id));
    }

    private Collection findOwned(String uid, Long id) {
        Collection col = collectionRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("Collection not found"));
        if (!col.getUser().getFirebaseUid().equals(uid))
            throw ApiException.forbidden("Access denied");
        return col;
    }
}
