package com.example.datamodellingproject.Ontologies;

import com.example.datamodellingproject.Utilities.XMLMapper;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import org.apache.jena.rdf.model.ModelFactory;
import org.apache.jena.rdf.model.Property;
import org.apache.jena.rdf.model.Resource;
import org.apache.jena.util.FileManager;
import org.apache.jena.vocabulary.OWL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.apache.jena.rdf.model.Model;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

@Component
@Getter
@Setter
public class RDFModelLoader {
    private Model mergedModel;
    String resourceFolderPath = "src/main/resources/";
    String iiitbRDF = resourceFolderPath+"Admissions.rdf";
    String iiithRDF = resourceFolderPath+"admissions.owl";

    @Autowired
    private XMLMapper xmlMapper;
    private boolean initialized = false;

    @PostConstruct
    public void init() throws IOException {
        mergedModel = loadAndMergeModels();
    }

    public Model loadAndMergeModels() throws IOException {
        // Load Admissions.rdf
        Model admissionIIITB = ModelFactory.createDefaultModel();
        admissionIIITB.read(iiitbRDF);

        // Load admissions.owl
        Model admissionIIITH = ModelFactory.createDefaultModel();
        admissionIIITH.read(iiithRDF);

        Model admissionIIITD = ModelFactory.createDefaultModel();
        admissionIIITD.read("src/main/resources/IIITD.rdf");

        Model model_temp=ModelFactory.createUnion(admissionIIITB, admissionIIITH);
        Model model=ModelFactory.createUnion(model_temp, admissionIIITD);

//        Model model=ModelFactory.createUnion(admissionIIITB, admissionIIITH);

        model = xmlMapper.mapXML(model);

//        model=addPropertyEquivalence(addClassEquivalence(model));

        // Write the merged model to an RDF file
        writeModelToFile(model, "mapping.rdf");

        String mapping=resourceFolderPath+"mapping.rdf";

        model = FileManager.get().loadModel(mapping);

        // Merge the models
        return model;
    }

    private static void writeModelToFile(Model model, String fileName) throws IOException {
        try{
            String resourceFolderPath = "src/main/resources/";

            String absoluteFilePath = resourceFolderPath + fileName;

            OutputStream outputStream = new FileOutputStream(absoluteFilePath);

            model.write(outputStream, "RDF/XML");

            outputStream.close();

            System.out.println("Model written to: " + absoluteFilePath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public synchronized Model getMergedModel() throws IOException {
        // Initialize the merged model if it's not already initialized
        if (!initialized) {
            mergedModel = loadAndMergeModels();
            initialized = true;
        }
        return mergedModel;
    }
}
