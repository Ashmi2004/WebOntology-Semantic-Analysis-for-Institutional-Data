package com.example.datamodellingproject.Utilities;


import lombok.Getter;
import lombok.Setter;
import org.apache.jena.vocabulary.OWL;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.jena.rdf.model.Model;


@Component
@Getter
@Setter
public class XMLMapper {

    public static Model mapXML( Model model){

        try {
            // Load the XML file
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse("src/main/resources/admissions.xml");

            // Get the NodeList of Classes elements
            NodeList classesList = document.getElementsByTagName("Classes");
            NodeList propertiesList = document.getElementsByTagName("Properties");

            // Loop over Classes elements
            for (int i = 0; i < classesList.getLength(); i++) {
                Node classesNode = classesList.item(i);
                if (classesNode.getNodeType() == Node.ELEMENT_NODE) {
                    // Get the NodeList of class elements under Classes
                    NodeList classList = ((org.w3c.dom.Element) classesNode).getElementsByTagName("class");

                    for (int j = 0; j < classList.getLength(); j++) {
                        Node classNode = classList.item(j);
                        if (classNode.getNodeType() == Node.ELEMENT_NODE) {
                            // Get the src, dest, and relation values
                            String src = ((org.w3c.dom.Element) classNode).getElementsByTagName("src").item(0).getTextContent();
                            String dest = ((org.w3c.dom.Element) classNode).getElementsByTagName("dest").item(0).getTextContent();
                            String relation = ((org.w3c.dom.Element) classNode).getElementsByTagName("relation").item(0).getTextContent();
                            if(relation.equals("OWL.equivalentClass"))
                                model.add(model.createResource(src) , OWL.equivalentClass , model.createResource(dest));
                        }
                    }
                }
            }
            for (int i = 0; i < propertiesList.getLength(); i++) {
                Node propertiesNode = propertiesList.item(i);
                if (propertiesNode.getNodeType() == Node.ELEMENT_NODE) {
                    // Get the NodeList of class elements under Classes
                    NodeList propertyList = ((org.w3c.dom.Element) propertiesNode).getElementsByTagName("property");
//
                    for (int j = 0; j < propertyList.getLength(); j++) {
                        Node propertyNode = propertyList.item(j);
                        if (propertyNode.getNodeType() == Node.ELEMENT_NODE) {
                            // Get the src, dest, and relation values
                            String src = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("src").item(0).getTextContent();
                            String dest = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("dest").item(0).getTextContent();
                            String relation = ((org.w3c.dom.Element) propertyNode).getElementsByTagName("relation").item(0).getTextContent();

                            if(relation.equals("OWL.sameAs"))
                                model.add(model.createResource(src) , OWL.sameAs , model.createResource(dest));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return model;
    }
}