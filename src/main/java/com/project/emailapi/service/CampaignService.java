package com.project.emailapi.service;

import com.project.emailapi.model.Campaign;
import com.project.emailapi.model.MailingList;
import com.project.emailapi.model.Subscriber;
import com.project.emailapi.repository.CampaignRepository;
import com.project.emailapi.repository.MailingListRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CampaignService {

    private final CampaignRepository campaignRepo;
    private final MailingListRepository mailingListRepo;
    private final EmailService emailService;

    // ✅ Create campaign
    @Transactional
    public Campaign create(Campaign campaign, Long listId) {
        MailingList list = mailingListRepo.findById(listId)
                .orElseThrow(() -> new RuntimeException("List not found"));

        campaign.setMailingList(list);
        campaign.setStatus("DRAFT");

        return campaignRepo.save(campaign);
    }

    // ✅ Schedule campaign
    @Transactional
    public Campaign schedule(Long id, LocalDateTime time) {
        if (time.isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Time cannot be in the past");
        }

        Campaign campaign = campaignRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));

        campaign.setScheduledTime(time);
        campaign.setStatus("SCHEDULED");

        return campaignRepo.save(campaign);
    }

    // ✅ Get all campaigns
    public List<Campaign> getAll() {
        return campaignRepo.findAll();
    }

    // ✅ SEND CAMPAIGN (FIXED with transaction)
    @Transactional
    public void sendCampaign(Long campaignId) {

        Campaign campaign = campaignRepo.findById(campaignId)
                .orElseThrow(() -> new RuntimeException("Campaign not found"));

        MailingList list = campaign.getMailingList();

        if (list == null) {
            throw new RuntimeException("No mailing list attached");
        }

        List<Subscriber> subs = list.getSubscribers();

        if (subs == null || subs.isEmpty()) {
            throw new RuntimeException("No subscribers found");
        }

        for (Subscriber sub : subs) {
            emailService.sendEmail(
                    sub.getEmail(),
                    campaign.getSubject(),
                    campaign.getContent()
            );
        }

        campaign.setStatus("SENT");
        campaignRepo.save(campaign);
    }
}