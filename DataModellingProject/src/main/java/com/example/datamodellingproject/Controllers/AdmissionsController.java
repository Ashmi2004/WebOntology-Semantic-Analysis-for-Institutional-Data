package com.example.datamodellingproject.Controllers;


import com.example.datamodellingproject.Services.AdmissionsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admissions")
@CrossOrigin("http://localhost:3000")
public class AdmissionsController {

    @Autowired
    private final AdmissionsService admissionsService;

    @GetMapping("/departments")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> fetchDepartments(){
        Map<String, List<Map<String, Object>>>  jsonArray= admissionsService.fetchDepartments();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/programmes")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> fetchProgrammes(){
        Map<String, List<Map<String, Object>>>  jsonArray= admissionsService.fetchProgrammes();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/eligibility")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> fetchEligibility(){
        Map<String, List<Map<String, Object>>>  jsonArray= admissionsService.fetchProgrammeEligibility();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/selectionProcedure")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> fetchSelectionProcedure(){
        Map<String, List<Map<String, Object>>>  jsonArray= admissionsService.fetchSelectionProcedure();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/institute")
    public ResponseEntity<Map<String, List<Map<String, Object>>>> fetchInstitute(){
        Map<String, List<Map<String, Object>>>  jsonArray= admissionsService.fetchInstituteDetails();
        return ResponseEntity.ok(jsonArray);
    }
}
