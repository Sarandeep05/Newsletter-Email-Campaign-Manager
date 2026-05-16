package com.project.emailapi.service;

import com.project.emailapi.model.Campaign;
import com.project.emailapi.model.Subscriber;
import com.project.emailapi.repository.CampaignRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final CampaignRepository campaignRepository; // ✅ inject
    private final EmailService emailService;             // ✅ inject

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void sendScheduledCampaigns() {

        // ✅ CORRECT (no static)
        List<Campaign> campaigns = campaignRepository.findByStatus("SCHEDULED");

        for (Campaign campaign : campaigns) {

            if (campaign.getScheduledTime().isBefore(LocalDateTime.now())) {

                for (Subscriber sub : campaign.getMailingList().getSubscribers()) {
                    emailService.sendEmail(
                            sub.getEmail(),
                            campaign.getSubject(),
                            campaign.getContent()
                    );
                }

                campaign.setStatus("SENT");

                // ✅ CORRECT (no static)
                campaignRepository.save(campaign);
            }
        }
    }
}