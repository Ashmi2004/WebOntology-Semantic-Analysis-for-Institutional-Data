package com.example.dm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

@SpringBootApplication
public class DmApplication {

    public static void main(String[] args) {
        SpringApplication.run(DmApplication.class, args);


        StringBuilder content = new StringBuilder("package com.example.datamodellingproject.Ontologies;\n" +
                        "\n" +
                        "import jakarta.annotation.PostConstruct;\n" +
                        "import lombok.Getter;\n" +
                        "import lombok.Setter;\n" +
                        "import org.apache.jena.rdf.model.ModelFactory;\n" +
                        "import org.apache.jena.rdf.model.Property;\n" +
                        "import org.apache.jena.rdf.model.Resource;\n" +
                        "import org.apache.jena.util.FileManager;\n" +
                        "import org.apache.jena.vocabulary.OWL;\n" +
                        "import org.springframework.stereotype.Component;\n" +
                        "import org.apache.jena.rdf.model.Model;\n" +
                        "\n" +
                        "import java.io.FileOutputStream;\n" +
                        "import java.io.IOException;\n" +
                        "import java.io.OutputStream;\n" +
                        "\n" +
                        "@Component\n" +
                        "@Getter\n" +
                        "@Setter\n" +
                        "public class RDFModelLoader {\n" +
                        "    private Model mergedModel;\n");

                content.append("@PostConstruct\n" +
                "    public void init() throws IOException {\n" +
                "        mergedModel = loadAndMergeModels();\n" +
                "    }" +
                " public Model loadAndMergeModels() throws IOException {\n" +

                "\n" +
                "        Model model=ModelFactory.createDefaultModel();\n" +
                "\n" +
                "        model=addPropertyEquivalence(addClassEquivalence(model));\n" +
                "\n" +
                "        writeModelToFile(model, \"mapping.rdf\");\n" +
                "\n" +
                "        String mapping=resourceFolderPath+\"mapping.rdf\";\n" +
                "\n" +
                "        model = FileManager.get().loadModel(mapping);\n" +
                "\n" +
                "        return model;\n" +
                "    }\n");



            try {
                // Load the XML file
                DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
                DocumentBuilder builder = factory.newDocumentBuilder();
                Document document = builder.parse("src/main/resources/static/admissions.xml");

                // Get the NodeList of Classes elements
                NodeList classesList = document.getElementsByTagName("Classes");
                NodeList propertiesList = document.getElementsByTagName("Properties");

                // Loop over Classes elements
                for (int i = 0; i < classesList.getLength(); i++) {
                    Node classesNode = classesList.item(i);
                    if (classesNode.getNodeType() == Node.ELEMENT_NODE) {
                        // Get the NodeList of class elements under Classes
                        NodeList classList = ((org.w3c.dom.Element) classesNode).getElementsByTagName("class");
                       content.append("\n private static Model addClassEquivalence(Model model){\n" );
                        // Iterate over class elements
                        for (int j = 0; j < classList.getLength(); j++) {
                            Node classNode = classList.item(j);
                            if (classNode.getNodeType() == Node.ELEMENT_NODE) {
                                // Get the src, dest, and relation values
                                String src = ((org.w3c.dom.Element) classNode).getElementsByTagName("src").item(0).getTextContent();
                                String dest = ((org.w3c.dom.Element) classNode).getElementsByTagName("dest").item(0).getTextContent();
                                String relation = ((org.w3c.dom.Element) classNode).getElementsByTagName("relation").item(0).getTextContent();

                                // Do whatever you want with src, dest, and relation
//                                System.out.println("src: " + src);
//                                System.out.println("dest: " + dest);
//                                System.out.println("relation: " + relation);
                                       content.append("model.add(\""+src+"\" , "+relation+", \""+dest+"\");\n" );
                            }
                        }
                        content.append( "        return model;\n" +
                                "    }\n ");
                    }
                }
                for (int i = 0; i < propertiesList.getLength(); i++) {
                    Node propertiesNode = propertiesList.item(i);
                    if (propertiesNode.getNodeType() == Node.ELEMENT_NODE) {
                        // Get the NodeList of class elements under Classes
                        NodeList propertyList = ((org.w3c.dom.Element) propertiesNode).getElementsByTagName("property");
                        content.append("\n private static Model addPropertyEquivalence(Model model){");
                        // Iterate over class elements
                        for (int j = 0; j < propertyList.getLength(); j++) {
                            Node propertyNode = propertyList.item(j);
                            if (propertyNode.getNodeType() == Node.ELEMENT_NODE) {
                                // Get the src, dest, and relation values
                                String src = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("src").item(0).getTextContent();
                                String dest = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("dest").item(0).getTextContent();
                                String relation = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("relation").item(0).getTextContent();

                                content.append("model.add(\""+src+"\" , "+relation+", \""+dest+"\");\n" );
                            }
                        }
                        content.append(" return model;\n" +
                                "    }\n");
                    }
                }
                content.append("private static void writeModelToFile(Model model, String fileName) throws IOException {\n" +
                        "        try{\n" +
                        "            String resourceFolderPath = \"src/main/resources/\";\n" +
                        "\n" +
                        "            String absoluteFilePath = resourceFolderPath + fileName;\n" +
                        "\n" +
                        "            OutputStream outputStream = new FileOutputStream(absoluteFilePath);\n" +
                        "\n" +
                        "            model.write(outputStream, \"RDF/XML\");\n" +
                        "\n" +
                        "            outputStream.close();\n" +
                        "\n" +
                        "            System.out.println(\"Model written to: \" + absoluteFilePath);\n" +
                        "        } catch (IOException e) {\n" +
                        "            e.printStackTrace();\n" +
                        "        }\n" +
                        "    }\n" +
                        "\n" +
                        "    public Model getMergedModel() throws IOException {\n" +
                        "        return mergedModel;\n" +
                        "    }\n" +
                        "}\n");
            } catch (Exception e) {
                e.printStackTrace();
            }
//            System.out.println(content);
            try {
                FileWriter Writer
                        = new FileWriter("/home/asmita/Documents/myfile.java");
                Writer.write(String.valueOf(content));
                Writer.close();
                System.out.println("Successfully written.");
            }
            catch (IOException e) {
                System.out.println("An error has occurred.");
                e.printStackTrace();
            }
        }
}
