package com.VnfBasket.EmailService.dao;

import com.VnfBasket.EmailService.model.EmailHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailHistoryRepo extends JpaRepository<EmailHistory, Long> {
}
