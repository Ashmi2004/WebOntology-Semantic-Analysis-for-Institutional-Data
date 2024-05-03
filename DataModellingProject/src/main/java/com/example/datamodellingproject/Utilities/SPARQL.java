package com.example.datamodellingproject.Utilities;

import lombok.RequiredArgsConstructor;
import org.apache.jena.query.*;
import org.apache.jena.rdf.model.InfModel;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.RDFNode;
import org.apache.jena.reasoner.Reasoner;
import org.apache.jena.reasoner.ReasonerRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class SPARQL {

    private final static String namespace="http://www.semanticweb.org/ifrah/ontologies/2024/3/admissions#";
    private final static String namespaceIIITH="http://www.semanticweb.org/asmita/ontologies/2024/admissions.owl#";

    private final static String namespaceIIITD="http://www.semanticweb.org/ankrutee/ontologies/2024/3/IIITD#";

    public Map<String, List<Map<String, Object>>>  executeQuery(Model model, Query query) {
        Reasoner reasoner = ReasonerRegistry.getOWLReasoner();
        reasoner = reasoner.bindSchema(model);
        InfModel infModel = ModelFactory.createInfModel(reasoner, model);
        QueryExecution qexec = QueryExecutionFactory.create(query, infModel);
        List<Map<String, Object>> jsonArray = new ArrayList<>();
        try {
            ResultSet resultSet = qexec.execSelect();
            while (resultSet.hasNext()) {
                QuerySolution soln = resultSet.nextSolution();
                Map<String, Object> jsonObject = new HashMap<>();
                soln.varNames().forEachRemaining(varName -> {
                    RDFNode value = soln.get(varName);
                    // Add property-value pair to the JSON object
                    String plainValue = getPlainValue(value);
                    jsonObject.put(varName, plainValue);
                });
                jsonArray.add(jsonObject);
            }
            // No need to print jsonArray here, as it will be returned
        } finally {
            qexec.close();
        }

        Map<String, List<Map<String, Object>>> programLists = new HashMap<>();

        for (Map<String, Object> map : jsonArray) {
            String programUri = (String) map.get("program"); // Assuming "program" is the key for the program URI
            String programKey = getProgramKey(programUri); // Get the prefix of the program URI
            programLists.putIfAbsent(programKey, new ArrayList<>());
        }

// Populate lists based on program URI prefixes
        for (Map<String, Object> map : jsonArray) {
            String programUri = (String) map.get("program"); // Assuming "program" is the key for the program URI
            String programKey = getProgramKey(programUri); // Get the prefix of the program URI
            List<Map<String, Object>> programList = programLists.get(programKey);
            programList.add(map);
        }
        return programLists;
    }

    private static String getPlainValue(RDFNode value) {
        // If the value is a literal
        if (value.isLiteral()) {
            String literalValue = value.toString();
            // Remove surrounding quotes
            literalValue = literalValue.replaceAll("^\"|\"\\^\\^.*$", "");
            // Remove datatype annotation (^xsd:...)
            literalValue = literalValue.split("\\^\\^")[0];
            return literalValue;
        } else {
            // For other types of RDFNode, return string representation
            return value.toString();
        }
    }

    private static String getProgramKey(String programUri) {
        if (programUri.startsWith(namespace)) {
            return "iiitb";
        } else if (programUri.startsWith(namespaceIIITH)) {
            return "iiith";
        } else if (programUri.startsWith(namespaceIIITD)) {
            return "iiitd";
        }else {
            // Handle other cases if necessary
            return null;
        }
    }

}