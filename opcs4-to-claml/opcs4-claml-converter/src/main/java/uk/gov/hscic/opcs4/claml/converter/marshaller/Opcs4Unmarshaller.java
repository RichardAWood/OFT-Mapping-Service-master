package uk.gov.hscic.opcs4.claml.converter.marshaller;

import java.io.Reader;
import javax.xml.bind.UnmarshalException;

public interface Opcs4Unmarshaller<O> {

  O unmarshal(Reader xml) throws UnmarshalException;

}
