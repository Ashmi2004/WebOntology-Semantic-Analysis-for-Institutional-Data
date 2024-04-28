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
    public List<Map<String, Object>>  executeQuery(Model model, Query query) {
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
                    jsonObject.put(varName, value.toString());
                });
                jsonArray.add(jsonObject);
            }
            // No need to print jsonArray here, as it will be returned
        } finally {
            qexec.close();
        }
        return jsonArray;
    }
}