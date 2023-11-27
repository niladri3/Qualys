package com.qualys.nac.util;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import javax.xml.transform.stream.StreamSource;
import java.io.StringReader;

public class XMLGenericParserUtil {
    public static Object parseXML(String xml, JAXBContext context) throws JAXBException, XMLStreamException {

        Unmarshaller jaxbUnmarshaller = context.createUnmarshaller();
        XMLInputFactory xif = XMLInputFactory.newFactory();
        xif.setProperty(XMLInputFactory.SUPPORT_DTD, false);
        XMLStreamReader xsr = xif.createXMLStreamReader(new StreamSource(new StringReader(xml)));
        return jaxbUnmarshaller.unmarshal(xsr);
    }
}
