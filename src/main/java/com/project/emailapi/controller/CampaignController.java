package com.project.emailapi.controller;

import org.springframework.web.bind.annotation.*;
import com.project.emailapi.model.Campaign;
import com.project.emailapi.service.CampaignService;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/campaigns")
@RequiredArgsConstructor
public class CampaignController {

    private final CampaignService service;

    // Create campaign
    @PostMapping("/{listId}")
    public Campaign create(@RequestBody Campaign campaign, @PathVariable Long listId) {
        return service.create(campaign, listId);
    }

    // Send campaign
    @PostMapping("/{id}/send")
    public String send(@PathVariable Long id) {
        service.sendCampaign(id);
        return "Campaign sent successfully";
    }

    // Schedule campaign
    @PostMapping("/{id}/schedule")
    public Campaign schedule(@PathVariable Long id,
                             @RequestParam String time) {
        return service.schedule(id, LocalDateTime.parse(time));
    }

    // Get all campaigns
    @GetMapping
    public List<Campaign> getAll() {
        return service.getAll();
    }
}