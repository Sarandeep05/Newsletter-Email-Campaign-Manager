package com.project.emailapi.controller;

import com.project.emailapi.model.Subscriber;
import com.project.emailapi.service.SubscriberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/subscribers")
@RequiredArgsConstructor
public class SubscriberController {

    private final SubscriberService subscriberService;

    // Add subscriber to mailing list
    @PostMapping("/{listId}")
    public Subscriber addSubscriber(@PathVariable Long listId,
                                    @RequestBody Subscriber sub) {
        return subscriberService.addSubscriber(listId, sub);
    }
}