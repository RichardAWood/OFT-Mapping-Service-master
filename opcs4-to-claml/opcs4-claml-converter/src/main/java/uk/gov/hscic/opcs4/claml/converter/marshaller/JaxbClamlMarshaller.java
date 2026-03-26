package uk.gov.hscic.opcs4.claml.converter.marshaller;

import java.io.Writer;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.MarshalException;
import javax.xml.bind.Marshaller;
import uk.gov.hscic.claml.xml.ClaML;

public final class JaxbClamlMarshaller implements ClamlMarshaller<ClaML> {

  public void marshal(final ClaML claml, final Writer writer) throws MarshalException {

    try {

      JAXBContext jaxbContext = JAXBContext.newInstance(ClaML.class);
      Marshaller marshaller = jaxbContext.createMarshaller();
      marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
      marshaller.marshal(claml, writer);

    } catch (JAXBException jaxbe) {
      throw new MarshalException(jaxbe);
    }
  }
}
