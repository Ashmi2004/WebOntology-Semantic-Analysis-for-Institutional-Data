package com.example.datamodellingproject.Controllers;


import com.example.datamodellingproject.Services.AdmissionsIIITBService;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/iiitb/admissions")
public class AdmissionsIIITBController {

    @Autowired
    private final AdmissionsIIITBService admissionsIIITBService;

    @GetMapping("/departments")
    public ResponseEntity<List<Map<String, Object>> > fetchDepartments(){
        List<Map<String, Object>>  jsonArray=admissionsIIITBService.fetchDepartments();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/programmes")
    public ResponseEntity<List<Map<String, Object>> > fetchProgrammes(){
        List<Map<String, Object>>  jsonArray=admissionsIIITBService.fetchProgrammes();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/eligibility")
    public ResponseEntity<List<Map<String, Object>> > fetchEligibility(){
        List<Map<String, Object>>  jsonArray=admissionsIIITBService.fetchProgrammeEligibility();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/selectionProcedure")
    public ResponseEntity<List<Map<String, Object>> > fetchSelectionProcedure(){
        List<Map<String, Object>>  jsonArray=admissionsIIITBService.fetchSelectionProcedure();
        return ResponseEntity.ok(jsonArray);
    }

    @GetMapping("/institute")
    public ResponseEntity<List<Map<String, Object>> > fetchInstitute(){
        List<Map<String, Object>>  jsonArray=admissionsIIITBService.fetchInstituteDetails();
        return ResponseEntity.ok(jsonArray);
    }
}
