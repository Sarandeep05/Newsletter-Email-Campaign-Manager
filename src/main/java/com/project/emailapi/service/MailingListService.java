package com.project.emailapi.service;

import com.project.emailapi.model.MailingList;
import com.project.emailapi.model.Subscriber;
import com.project.emailapi.repository.MailingListRepository;
import com.project.emailapi.repository.SubscriberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MailingListService {

    private final MailingListRepository mailingListRepo;
    private final SubscriberRepository subscriberRepo;

    // ✅ Create mailing list
    public MailingList createList(MailingList list) {
        return mailingListRepo.save(list);
    }

    // ✅ Get all lists
    public List<MailingList> getAllLists() {
        return mailingListRepo.findAll();
    }

    // ✅ FIXED METHOD (this was your main error)
    public Subscriber addSubscriber(Long listId, Subscriber sub) {

        MailingList list = mailingListRepo.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found"));

        if (subscriberRepo.findByEmail(sub.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Email already exists"
            );
        }

        sub.setMailingList(list);
        return subscriberRepo.save(sub);
    }

    // ✅ Remove subscriber
    public void removeSubscriber(Long id) {
        subscriberRepo.deleteById(id);
    }
}