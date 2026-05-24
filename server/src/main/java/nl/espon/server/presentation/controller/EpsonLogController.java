package nl.espon.server.presentation.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import nl.espon.server.application.EpsonLogService;
import nl.espon.server.presentation.dto.PrintRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/printer")
public class EpsonLogController {
    private final EpsonLogService epsonLogService;

    public EpsonLogController(EpsonLogService epsonLogService) {
        this.epsonLogService = epsonLogService;
    }

    @PostMapping
    public void print(
            @Valid @RequestBody PrintRequest printRequest,
            HttpServletRequest httpRequest
    ) {
        System.out.println(httpRequest.getHeader("X-Forwarded-For"));
        System.out.println(httpRequest.getRemoteAddr());
        this.epsonLogService.print(printRequest);
    }
}
