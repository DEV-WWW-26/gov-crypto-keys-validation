package kz.ets.kc.api.controller;

import kz.ets.kc.api.controller.model.CMSDataVerifyRequest;
import kz.ets.kc.api.controller.model.CMSDataVerifyResponse;
import kz.ets.kc.api.egov.KalkanService;
import kz.ets.kc.api.journal.DataService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/kalkan", produces = "application/json;charset=UTF-8")
@Slf4j
@RequiredArgsConstructor
public class Controller {

    private final KalkanService kalkanService;
    private final DataService dataService;

    @PostMapping("/cms/verify")
    public ResponseEntity verify(@RequestBody CMSDataVerifyRequest req) {
        try {
            kalkanService.verifyCMSSignature(req);
            dataService.save(req);
            return new ResponseEntity(new CMSDataVerifyResponse(
                    1,
                    "Подпись корректна",
                    "SIGN OK"), HttpStatus.OK);
        } catch (Exception e) {
            log.error("ERROR, request: " + req.toString(), e);
            return new ResponseEntity(new CMSDataVerifyResponse(
                    0,
                    e.getMessage(),
                    "BAD SIGN"), HttpStatus.BAD_REQUEST);
        }
    }
}
