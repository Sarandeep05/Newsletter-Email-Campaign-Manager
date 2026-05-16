package com.project.emailapi.repository;

import com.project.emailapi.model.MailingList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MailingListRepository extends JpaRepository<MailingList, Long> {
}