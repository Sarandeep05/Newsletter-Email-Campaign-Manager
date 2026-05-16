package com.project.emailapi.controller;

import com.project.emailapi.model.MailingList;
import com.project.emailapi.model.Subscriber;
import com.project.emailapi.service.MailingListService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mailinglists")
@RequiredArgsConstructor
public class MailingListController {

    private final MailingListService service;

    // ✅ Create mailing list
    @PostMapping
    public MailingList create(@RequestBody MailingList list) {
        return service.createList(list);
    }

    // ✅ Get all mailing lists
    @GetMapping
    public List<MailingList> getAll() {
        return service.getAllLists();
    }

    // ✅ Add subscriber to a list
    @PostMapping("/{listId}/subscribers")
    public Subscriber addSubscriber(@PathVariable Long listId,
                                    @RequestBody Subscriber sub) {
        return service.addSubscriber(listId, sub);
    }

    // ✅ Delete subscriber
    @DeleteMapping("/subscribers/{id}")
    public String delete(@PathVariable Long id) {
        service.removeSubscriber(id);
        return "Subscriber deleted successfully";
    }
}