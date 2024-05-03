package com.example.datamodellingproject.Utilities;

import lombok.Getter;
import lombok.Setter;
import org.apache.jena.rdf.model.Model;
import org.apache.jena.vocabulary.OWL;
import org.springframework.stereotype.Component;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;

@Component
@Getter
@Setter
public class XMLMapper {

    public static Model mapXML(Model model) {
        try {
            // Load the XML file
            InputStream inputStream = XMLMapper.class.getClassLoader().getResourceAsStream("admissions.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(inputStream);

            // Process Classes
            NodeList classesList = document.getElementsByTagName("Classes");
            processNodes(classesList, "class", "src", "dest", "relation", "OWL.equivalentClass", model);

            // Process Properties
            NodeList propertiesList = document.getElementsByTagName("Properties");
            processNodes(propertiesList, "property", "src", "dest", "relation", "OWL.sameAs", model);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return model;
    }

    private static void processNodes(NodeList nodeList, String tagName, String srcTag, String destTag, String relationTag, String relationValue, Model model) {
        for (int i = 0; i < nodeList.getLength(); i++) {
            Element element = (Element) nodeList.item(i);
            NodeList childNodes = element.getElementsByTagName(tagName);
            for (int j = 0; j < childNodes.getLength(); j++) {
                Element childElement = (Element) childNodes.item(j);
                String src = childElement.getElementsByTagName(srcTag).item(0).getTextContent();
                String dest = childElement.getElementsByTagName(destTag).item(0).getTextContent();
                String relation = childElement.getElementsByTagName(relationTag).item(0).getTextContent();
                if (relation.equals(relationValue)) {
                    model.add(model.createResource(src), OWL.sameAs, model.createResource(dest));
                }
            }
        }
    }
}
