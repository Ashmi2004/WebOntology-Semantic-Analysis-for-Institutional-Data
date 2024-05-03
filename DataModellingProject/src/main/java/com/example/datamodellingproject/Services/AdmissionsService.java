package com.example.datamodellingproject.Services;

//import com.example.datamodellingproject.Ontologies.RDFModelLoader;
import com.example.datamodellingproject.Ontologies.RDFModelLoader;
import com.example.datamodellingproject.Repositories.AdmissionsRepo;
import lombok.RequiredArgsConstructor;
import org.apache.jena.rdf.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@Service
public class AdmissionsService {
    @Autowired
    private final AdmissionsRepo admissionsRepo;
    private final RDFModelLoader rdfModelLoader;
//    private final RDFModelLoader rdfModelLoader;

    public Map<String, List<Map<String, Object>>>  fetchDepartments(){
        Map<String, List<Map<String, Object>>>  jsonObjectList=null;
        try{
            Model model= rdfModelLoader.getMergedModel();
//            System.out.println("RDF Data:");
//            model.write(System.out, "Turtle");
            return admissionsRepo.fetchDepartments(model);
        }catch (Exception e){
            System.out.println("Error:"+e.getMessage());
            return jsonObjectList;
        }
    }

    public Map<String, List<Map<String, Object>>>  fetchProgrammes(){
        Map<String, List<Map<String, Object>>>  jsonObjectList=null;
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsRepo.fetchProgrammes(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public Map<String, List<Map<String, Object>>>  fetchProgrammeEligibility(){
        Map<String, List<Map<String, Object>>>  jsonObjectList=null;
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsRepo.fetchProgrammeEligibility(model);
        }catch (Exception e){
            System.out.println("Error:"+e);
            return jsonObjectList;
        }
    }

    public Map<String, List<Map<String, Object>>>  fetchInstituteDetails(){
        Map<String, List<Map<String, Object>>>  jsonObjectList=null;
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsRepo.fetchInstituteDetails(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }

    public Map<String, List<Map<String, Object>>>  fetchSelectionProcedure(){
        Map<String, List<Map<String, Object>>>  jsonObjectList=null;
        try{
            Model model= rdfModelLoader.getMergedModel();
            return admissionsRepo.fetchProgrammeSelectionProcedure(model);
        }catch (Exception e){
            System.out.println("Error:");
            return jsonObjectList;
        }
    }
}
