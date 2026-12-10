package live.switchly.api.controller;

import live.switchly.api.model.Organization;
import live.switchly.api.service.AccessService;
import live.switchly.api.service.OrganizationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Endpoints for the Switchly team only. Everything that reads across companies lives under /admin.
@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {

    private final OrganizationService organizationService;
    private final AccessService accessService;

    public AdminController(OrganizationService organizationService, AccessService accessService) {
        this.organizationService = organizationService;
        this.accessService = accessService;
    }

    @GetMapping("/orgs")
    public List<Organization> getAllOrganizations() {
        accessService.checkPlatformOwner();
        return organizationService.findAll();
    }
}