package br.com.nousara.nousarabackend.dashboard

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class PatientDashboardController(
    private val patientDashboardService: PatientDashboardService
) {

    @GetMapping("/dashboard/patient")
    fun dashboard(): PatientDashboardResponse {
        return patientDashboardService.getDashboard()
    }
}