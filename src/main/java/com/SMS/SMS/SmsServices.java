package com.SMS.SMS;

import com.SMS.SMS.SmsModel.SmsModel;
import com.SMS.SMS.SmsRepository.SmsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Service

public class SmsServices {
    @Autowired
    private SmsRepository smsRepositoryObj;

    //post servises
    public SmsModel saveStudentData(SmsModel smsModelObj){
        return smsRepositoryObj.save(smsModelObj);
    }

//get services
    public List<SmsModel> showAllStudents(){
        return smsRepositoryObj.findAll();
    }

/// /
    public SmsModel updateStudentData(int id,SmsModel smsModelUpdateObj){
        SmsModel existing=smsRepositoryObj.findById(id).orElse(null);
        if (existing!=null){
            existing.setName(smsModelUpdateObj.getName());


        }
//         else {
//
//        }

        return smsRepositoryObj.save(existing);

    }

    public String deleteStudentData(int id){
        smsRepositoryObj.deleteById(id);
        return "id "+ id +" data deleted";
    }
}
