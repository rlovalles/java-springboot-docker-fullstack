package edu.wgu.d387_sample_code.translator;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
public class TimeZoneController {
    @GetMapping("/presentation")
    public ResponseEntity<String> getPresentation() {
        String announcement = "Live Online Presentation begins at: " + TimeZone.getTime();
        return new ResponseEntity<String> (announcement, HttpStatus.OK);
    }
}
