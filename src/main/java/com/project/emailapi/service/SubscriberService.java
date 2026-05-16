package com.project.emailapi.service;

import com.project.emailapi.model.MailingList;
import com.project.emailapi.model.Subscriber;
import com.project.emailapi.repository.MailingListRepository;
import com.project.emailapi.repository.SubscriberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SubscriberService {

    private final SubscriberRepository subscriberRepository;
    private final MailingListRepository mailingListRepository;

    public Subscriber addSubscriber(Long listId, Subscriber sub) {

        MailingList list = mailingListRepository.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found"));

        sub.setMailingList(list);

        return subscriberRepository.save(sub);
    }
}