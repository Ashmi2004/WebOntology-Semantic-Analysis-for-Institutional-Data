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
    private XMLMapper xmlMapper;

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

    private static Model addClassEquivalence(Model model){
        String iiitb="http://www.semanticweb.org/ifrah/ontologies/2024/3/admissions#";
        String iiith="http://www.semanticweb.org/asmita/ontologies/2024/admissions.owl#";

        Resource departmentClass = model.createResource(iiitb+"Departments");
        Resource disciplinesClass = model.createResource(iiith+"Discipline");
        Resource instituteClass = model.createResource(iiitb+"Institute");
        Resource admissionIIITHydClass = model.createResource(iiith+"AdmissionIIITHyd");
        Resource programmesClass = model.createResource(iiitb+"Programmes");
        Resource ProgrammesClass = model.createResource(iiith+"Programmes");
        Resource modesClass = model.createResource(iiith+"Modes");
        Resource onlineApplication = model.createResource(iiitb+"OnlineApplication");


        model.add(departmentClass , OWL.equivalentClass, disciplinesClass);
        model.add(instituteClass , OWL.equivalentClass, admissionIIITHydClass);
        model.add(programmesClass , OWL.equivalentClass, ProgrammesClass);
        model.add(modesClass , OWL.equivalentClass, onlineApplication);
        return model;
    }

    private static Model addPropertyEquivalence(Model model){
        String iiitb="http://www.semanticweb.org/ifrah/ontologies/2024/3/admissions#";
        String iiith="http://www.semanticweb.org/asmita/ontologies/2024/admissions.owl#";

        Property address = model.createProperty(iiitb+"address");
        Property instituteAddress = model.createProperty(iiith+"InstituteAddress");
        Property emailAddress = model.createProperty(iiitb+"emailAddress");
        Property  InstituteEmail= model.createProperty(iiith+"InstituteEmail");
        Property phone = model.createProperty(iiitb+"phone");
        Property  InstitutePhone= model.createProperty(iiith+"InstitutePhone");
        Property appFees = model.createProperty(iiitb+"applicationFees");
        Property  admFees= model.createProperty(iiith+"admissionFees");
        Property appURL = model.createProperty(iiitb+"applicationURL");
        Property admURL = model.createProperty(iiith+"admissionLink");
        Property creditReq = model.createProperty(iiitb+"creditRequirements");
        Property  courseCredit= model.createProperty(iiith+"courseCredit");
        Property courseFees = model.createProperty(iiitb+"courseFees");
        Property  couseFees= model.createProperty(iiith+"couseFees");
        Property duration = model.createProperty(iiith+"duration");
        Property  programmeDuration= model.createProperty(iiitb+"programmeDuration");
        Property highestQualification = model.createProperty(iiitb+"highestQualification");
        Property  eligibility= model.createProperty(iiith+"eligibility");
        Property examDetails = model.createProperty(iiitb+"examDetails");
        Property  examDetailsH= model.createProperty(iiith+"examDetails");
        Property hasIntake = model.createProperty(iiitb+"hasIntake");
        Property  programmeInTake= model.createProperty(iiith+"programmeInTake");
        Property appDeadline = model.createProperty(iiitb+"applicationDeadline");
        Property  formClose= model.createProperty(iiith+"formClosingDate");
        Property appOpen = model.createProperty(iiitb+"applicationOpening");
        Property  formOpen= model.createProperty(iiith+"formOpenDate");
        Property instituteName = model.createProperty(iiitb+"instituteName");
        Property  InstituteName= model.createProperty(iiith+"InstituteName");
        Property deptName = model.createProperty(iiitb+"deptName");
        Property  disciplineName= model.createProperty(iiith+"disciplineName");
        Property programmeName = model.createProperty(iiitb+"programmeName");
        Property  interviewDate= model.createProperty(iiith+"interviewDate");
        Property examDate = model.createProperty(iiith+"examDate");
        Property  programmeNameH= model.createProperty(iiith+"programmeName");

        model.add(address,OWL.sameAs,instituteAddress);
        model.add(emailAddress,OWL.sameAs,InstituteEmail);
        model.add(phone,OWL.sameAs,InstitutePhone);
        model.add(appFees,OWL.sameAs,admFees);
        model.add(appURL,OWL.sameAs,admURL);
        model.add(creditReq,OWL.sameAs,courseCredit);
        model.add(courseFees,OWL.sameAs,couseFees);
        model.add(duration,OWL.sameAs,programmeDuration);
        model.add(highestQualification,OWL.sameAs,eligibility);
        model.add(examDetails,OWL.sameAs,examDetailsH);
        model.add(hasIntake,OWL.sameAs,programmeInTake);
        model.add(appDeadline,OWL.sameAs,formClose);
        model.add(appOpen,OWL.sameAs,formOpen);
        model.add(instituteName,OWL.sameAs,InstituteName);
        model.add(deptName,OWL.sameAs,disciplineName);
        model.add(programmeName,OWL.sameAs,programmeNameH);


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

    public Model getMergedModel() throws IOException {
        return mergedModel;
    }
}
