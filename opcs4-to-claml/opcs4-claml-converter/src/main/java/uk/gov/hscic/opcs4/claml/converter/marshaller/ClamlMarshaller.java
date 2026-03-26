package uk.gov.hscic.opcs4.claml.converter.marshaller;

import java.io.Writer;
import javax.xml.bind.MarshalException;

public interface ClamlMarshaller<C> {

  void marshal(C claml, Writer writer) throws MarshalException;

}
