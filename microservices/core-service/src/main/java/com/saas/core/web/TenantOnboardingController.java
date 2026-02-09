package com.saas.core.web;

import com.saas.core.domain.Tenant;
import com.saas.core.service.TenantOnboardingService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/core/onboarding")
@RequiredArgsConstructor
public class TenantOnboardingController {

    private final TenantOnboardingService onboardingService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tenant onboard(@RequestBody OnboardingRequest request) {
        return onboardingService.onboardTenant(request.getTenantId(), request.getName());
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OnboardingRequest {
        private String tenantId;
        private String name;
    }
}
