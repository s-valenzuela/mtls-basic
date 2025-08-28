package se.valenzuela.authentications.mtls_basic;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

@RestController
@RequestMapping(path = "mtls")
@RequiredArgsConstructor
public class MutualTLSController {

    private final HelloService helloService;

    @GetExchange
    public String sayHello() {
        return helloService.sayHello("mTLS");
    }
}
