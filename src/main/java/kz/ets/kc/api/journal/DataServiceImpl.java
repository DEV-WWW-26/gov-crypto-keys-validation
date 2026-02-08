package kz.ets.kc.api.journal;

import kz.ets.kc.api.controller.model.CMSDataVerifyRequest;
import kz.ets.kc.api.egov.KalkanService;
import kz.ets.kc.api.journal.model.Msg;
import kz.gov.pki.kalkan.util.encoders.Base64;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DataServiceImpl implements DataService {

    private final MsgRepo repo;
    private final KalkanService kalkanService;

    public void save(Msg msg) {
        repo.save(msg);
    }

    public Optional<Msg> findById(Long id) {
        return repo.findById(id);
    }

    public void save(CMSDataVerifyRequest req) throws Exception {
        save(Msg.builder()
                .login(req.getLogin())
                .msg(new String(Base64.decode(req.getPlainData())))
                .signature(req.getSignedPlainData())
                .certinfo(kalkanService.certInfo(req))
                .created(new Date())
                .modified(new Date())
                .status(true)
                .build());
    }
}
