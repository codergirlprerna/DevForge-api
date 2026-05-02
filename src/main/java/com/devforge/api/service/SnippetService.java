package com.devforge.api.service;

import com.devforge.api.dto.request.SnippetRequest;
import com.devforge.api.dto.response.SnippetResponse;
import com.devforge.api.exception.ApiException;
import com.devforge.api.model.Snippet;
import com.devforge.api.model.User;
import com.devforge.api.repository.SnippetRepository;
import com.devforge.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SnippetService {

    private final SnippetRepository snippetRepository;
    private final UserRepository userRepository;

    public Page<SnippetResponse> getAll(String uid, String query, Pageable pageable) {
        Page<Snippet> page = StringUtils.hasText(query)
                ? snippetRepository.searchByUser(uid, query, pageable)
                : snippetRepository.findByUserFirebaseUid(uid, pageable);
        return page.map(SnippetResponse::from);
    }

    public SnippetResponse getById(String uid, Long id) {
        return SnippetResponse.from(findOwned(uid, id));
    }

    public SnippetResponse getByShareToken(String token) {
        return SnippetResponse.from(snippetRepository.findByShareToken(token)
                .filter(Snippet::isPublic)
                .orElseThrow(() -> ApiException.notFound("Shared snippet not found")));
    }

    @Transactional
    public SnippetResponse create(String uid, SnippetRequest req) {
        User user = userRepository.findById(uid)
                .orElseThrow(() -> ApiException.notFound("User not found"));
        Snippet snippet = Snippet.builder()
                .user(user)
                .title(req.getTitle())
                .content(req.getContent())
                .language(req.getLanguage())
                .isPublic(req.isPublic())
                .tags(req.getTags())
                .shareToken(req.isPublic() ? UUID.randomUUID().toString() : null)
                .build();
        return SnippetResponse.from(snippetRepository.save(snippet));
    }

    @Transactional
    public SnippetResponse update(String uid, Long id, SnippetRequest req) {
        Snippet snippet = findOwned(uid, id);
        snippet.setTitle(req.getTitle());
        snippet.setContent(req.getContent());
        snippet.setLanguage(req.getLanguage());
        snippet.setPublic(req.isPublic());
        snippet.setTags(req.getTags());
        if (req.isPublic() && snippet.getShareToken() == null) {
            snippet.setShareToken(UUID.randomUUID().toString());
        }
        return SnippetResponse.from(snippetRepository.save(snippet));
    }

    @Transactional
    public void delete(String uid, Long id) {
        snippetRepository.delete(findOwned(uid, id));
    }

    private Snippet findOwned(String uid, Long id) {
        Snippet s = snippetRepository.findById(id)
                .orElseThrow(() -> ApiException.notFound("Snippet not found"));
        if (!s.getUser().getFirebaseUid().equals(uid))
            throw ApiException.forbidden("Access denied");
        return s;
    }
}
