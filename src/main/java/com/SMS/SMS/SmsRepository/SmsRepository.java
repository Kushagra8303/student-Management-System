package com.SMS.SMS.SmsRepository;

import com.SMS.SMS.SmsModel.SmsModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SmsRepository extends JpaRepository<SmsModel,Integer> {
}
