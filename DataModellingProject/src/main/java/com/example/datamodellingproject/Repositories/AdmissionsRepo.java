package com.example.datamodellingproject.Repositories;

import com.example.datamodellingproject.Utilities.SPARQL;
import lombok.RequiredArgsConstructor;
import org.apache.jena.query.Query;
import org.apache.jena.query.QueryFactory;
import org.apache.jena.rdf.model.Model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class AdmissionsRepo {
    private final String prefix = "PREFIX owl: <http://www.w3.org/2002/07/owl#> " +
            "PREFIX rdf: <http://www.w3.org/1999/02/22-rdf-syntax-ns#> " +
            "PREFIX rdfs: <http://www.w3.org/2000/01/rdf-schema#> ";

    private final String namespace="http://www.semanticweb.org/ifrah/ontologies/2024/3/admissions#";
    private final String namespace1="http://www.semanticweb.org/asmita/ontologies/2024/admissions.owl#";

    @Autowired
    private final SPARQL sparql;

    public Map<String, List<Map<String, Object>>>  fetchDepartments(Model model){
        String queryStr= prefix+ "SELECT ?program ?DeptName WHERE { "+ "?program a <" +namespace+"Departments>;<"+
                namespace+"deptName> ?DeptName "+"}";

        Query query= QueryFactory.create(queryStr);
        Map<String, List<Map<String, Object>>>  jsonArray =sparql.executeQuery(model,query);
        return jsonArray;
    }

    public Map<String, List<Map<String, Object>>>  fetchProgrammes(Model model){
        String queryStr= prefix+ "SELECT ?program ?programmeName ?programmeDuration ?courseCredits ?programmeInTake ?scholarType ?courseFees "+
        "WHERE { "+
	"?program a <"+namespace+"Programmes>;<"+
           namespace+ "programmeName> ?programmeName;<"+
            namespace+"programmeDuration> ?programmeDuration;<"+
            namespace+"creditRequirements> ?courseCredits;"+
            "OPTIONAL { ?program <"+namespace+"programmeInTake> ?programmeInTake }"+
            "OPTIONAL { ?program <"+namespace+"scholarType> ?scholarType }"+
            "OPTIONAL { ?program <"+namespace+"requiresCourseFees> ?fees . "+
                "?fees <"+namespace+"courseFees> ?courseFees"+
        "}} ORDER BY ?programmeName";
        Query query= QueryFactory.create(queryStr);
        Map<String, List<Map<String, Object>>>  jsonArray =sparql.executeQuery(model,query);
        return jsonArray;
    }

    public Map<String, List<Map<String, Object>>>  fetchInstituteDetails(Model model){
        String queryStr=prefix+"SELECT ?program ?address ?Name ?emailAddress ?phone " +
                "WHERE{ " +
                "?program a <"+namespace+"Institute>;<"+
                namespace+"address> ?address;<" +
                namespace+"instituteName> ?Name;"+
                "OPTIONAL { ?program <"+namespace+"requiresContactInfo> ?contact ." +
                "?contact <"+namespace+"emailAddress> ?emailAddress;<" +
                namespace+"phone> ?phone }" +
                "OPTIONAL { ?program <" +
                namespace+"emailAddress> ?emailAddress" +"} " +
                "OPTIONAL { ?program <" +
                namespace+"phone> ?phone }"+
                "}";
        Query query= QueryFactory.create(queryStr);
        Map<String, List<Map<String, Object>>>  jsonArray =sparql.executeQuery(model,query);
        return jsonArray;
    }

    public Map<String, List<Map<String, Object>>>  fetchProgrammeEligibility(Model model){
        String queryStr= prefix+ "SELECT ?program ?programmeName ?eligibility " +
                "WHERE{ " +
                "{ ?program a <"+namespace+"Programmes>;<" +
                namespace+"programmeName> ?programmeName;<" +
                namespace+"highestQualification> ?eligibility} " +
                "UNION {?program a <"+namespace1+"Modes>;<"
                + namespace1+"examName> ?programmeName;<" +
                namespace1+"eligibilty> ?eligibility} " +
                "} " +
                "ORDER BY ?program";
        Query query= QueryFactory.create(queryStr);
        Map<String, List<Map<String, Object>>> jsonArray =sparql.executeQuery(model,query);
        return jsonArray;
    }

    public Map<String, List<Map<String, Object>>>  fetchProgrammeSelectionProcedure(Model model){
        String namespace2="http://www.semanticweb.org/ankrutee/ontologies/2024/3/IIITD#";
        String queryStr= prefix+ "SELECT ?program ?programmeName ?examDate ?examName ?applicationURL ?StartDate ?Deadline ?applicationFees ?examDetails " +
                "WHERE{ " +
                "?program a <"+namespace+"Programmes>;<"+
                namespace+"programmeName> ?programmeName;" +
                "OPTIONAL { ?program <" +
                namespace+"requiresOnlineApplication> ?onlineApp ." +
                "?onlineApp <"+namespace+"applicationURL> ?applicationURL;<" +
                namespace+"applicationOpening> ?StartDate;<" +
                namespace+"applicationDeadline> ?Deadline;<" +
                namespace+"applicationFees> ?applicationFees " +
                "} OPTIONAL { ?program <" +
                namespace1+"admittedBy> ?admittedBy ."+
                "?admittedBy <"+namespace1+"examName> ?examName; <"+
                namespace1+"admissionLink> ?applicationURL; <"+
                namespace1+"formOpenDate> ?StartDate;<"+
                namespace1+"formClosingDate> ?Deadline;<"+
                namespace1+"admissionFees> ?applicationFees "+
                "}" +

                "OPTIONAL { ?program <" +namespace2+"examDetails> ?examDetails;<"+
                namespace2+"applicationURL> ?applicationURL;<" +
                namespace2+"AcceptanceDate> ?StartDate;<"+
                namespace2+"applicationFees> ?applicationFees;<" +
                namespace2+"applicationDeadline> ?Deadline" +
                " }"+

                "} " +
                "ORDER BY ?program";
        Query query= QueryFactory.create(queryStr);
        Map<String, List<Map<String, Object>>>  jsonArray =sparql.executeQuery(model,query);
        return jsonArray;
    }

}
