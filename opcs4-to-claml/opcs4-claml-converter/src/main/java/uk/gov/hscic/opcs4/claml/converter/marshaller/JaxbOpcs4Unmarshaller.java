package uk.gov.hscic.opcs4.claml.converter.marshaller;

import java.io.Reader;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.UnmarshalException;
import javax.xml.bind.Unmarshaller;
import uk.gov.hscic.opcs4.xml.ObjectFactory;
import uk.gov.hscic.opcs4.xml.Volume;

public final class JaxbOpcs4Unmarshaller implements Opcs4Unmarshaller<Volume> {

  public Volume unmarshal(final Reader reader) throws UnmarshalException {

    try {

      JAXBContext jaxbContext = JAXBContext.newInstance(ObjectFactory.class);
      Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
      return (Volume) unmarshaller.unmarshal(reader);

    } catch (JAXBException jaxbe) {
      throw new UnmarshalException(jaxbe);
    }
  }
}
