package com.example.datamodellingproject.Services;

import com.example.datamodellingproject.Ontologies.RDFModelLoader;
import com.example.datamodellingproject.Repositories.AdmissionsIIITBRepo;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.apache.jena.rdf.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class AdmissionsIIITBService {
    @Autowired
    private final AdmissionsIIITBRepo admissionsIIITBRepo;
    private final RDFModelLoader rdfModelLoader;

    public List<Map<String, Object>>  fetchDepartments(){
        List<Map<String, Object>>  jsonObjectList=new ArrayList<>();
        try{
            Model model= rdfModelLoader.getMergedModel();
//            System.out.println("RDF Data:");
//            model.write(System.out, "Turtle");
            return admissionsIIITBRepo.fetchDepartments(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public List<Map<String, Object>>  fetchProgrammes(){
        List<Map<String, Object>>  jsonObjectList=new ArrayList<>();
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsIIITBRepo.fetchProgrammes(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public List<Map<String, Object>>  fetchProgrammeEligibility(){
        List<Map<String, Object>>  jsonObjectList=new ArrayList<>();
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsIIITBRepo.fetchProgrammeEligibility(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public List<Map<String, Object>>  fetchInstituteDetails(){
        List<Map<String, Object>>  jsonObjectList=new ArrayList<>();
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsIIITBRepo.fetchInstituteDetails(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public List<Map<String, Object>>  fetchSelectionProcedure(){
        List<Map<String, Object>>  jsonObjectList=new ArrayList<>();
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsIIITBRepo.fetchProgrammeSelectionProcedure(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }
}
