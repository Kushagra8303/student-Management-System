package com.SMS.SMS.SmsController;

import com.SMS.SMS.SmsModel.SmsModel;
import com.SMS.SMS.SmsServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/sms-api")
public class SmsController {
    @Autowired
    private SmsServices smsServicesObj;

    @PostMapping
    public boolean postMethod(@RequestBody SmsModel smsModelObj){
        smsServicesObj.saveStudentData(smsModelObj);
        return true;
    }

    @GetMapping
    public List<SmsModel> getMethod(){
     return smsServicesObj.showAllStudents();

    }

    @PutMapping("id/{id}")
    public String putMethod(@PathVariable int id, @RequestBody SmsModel smsModelObj){
        smsServicesObj.updateStudentData(id,smsModelObj);
        return "id =" + id +"data is updated";

    }

    @DeleteMapping("/id/{id}")
    public String deleteMethod(@PathVariable int id){
        smsServicesObj.deleteStudentData(id);
        return "id ="+id+ "data deleted";

    }
}
