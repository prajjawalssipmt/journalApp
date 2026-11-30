package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.schedular.UserSchedular;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserSchedular  userSchedular;

//    @Test
//    @Disabled
//    void testSendEmail(String to, String subject, String body) {
//        emailService.sendEmail("pgupta140899@gmail.com",
//                "Testing Java mail sender",
//                "Hii its me Prajjawal Gupta Journal App");
//    }


    @Test
    @Disabled
    void fetchUsersAndSendSAMailTest(){
        userSchedular.fetchUsersAndSendSAMail();
    }


}
