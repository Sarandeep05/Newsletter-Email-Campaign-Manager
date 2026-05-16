package com.project.emailapi.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Campaign {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String subject;
    private String content;

    private String status; // DRAFT, SCHEDULED, SENT

    private LocalDateTime scheduledTime;

    @ManyToOne
    @JoinColumn(name = "mailing_list_id")
    private MailingList mailingList;
}