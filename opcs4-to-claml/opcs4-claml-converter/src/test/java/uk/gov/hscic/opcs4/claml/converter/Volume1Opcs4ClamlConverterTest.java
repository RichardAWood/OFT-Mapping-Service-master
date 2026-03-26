package uk.gov.hscic.opcs4.claml.converter;

import uk.gov.hscic.opcs4.claml.converter.marshaller.JaxbOpcs4Unmarshaller;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.xml.bind.MarshalException;
import javax.xml.bind.UnmarshalException;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;
import uk.gov.hscic.claml.xml.ClaML;
import uk.gov.hscic.opcs4.claml.converter.marshaller.ClamlMarshaller;
import uk.gov.hscic.opcs4.claml.converter.marshaller.JaxbClamlMarshaller;
import uk.gov.hscic.opcs4.claml.converter.marshaller.Opcs4Unmarshaller;
import uk.gov.hscic.opcs4.xml.Volume;

public class Volume1Opcs4ClamlConverterTest {

  private static final String OPCS4_FILE = "src/test/resources/volume1.xml";
  private static final String CLAML_FILE = "target/opcs4.xml";

  public Volume1Opcs4ClamlConverterTest() {
  }

  @Test
  public void testConvert() throws FileNotFoundException, UnmarshalException, MarshalException {

    FileReader reader = new FileReader(OPCS4_FILE);
    Opcs4Unmarshaller<Volume> unmarshaller = new JaxbOpcs4Unmarshaller();
    Volume opcs4 = unmarshaller.unmarshal(reader);
    Opcs4ClamlConverter<Volume, ClaML> converter = new Volume1Opcs4ClamlConverter();
    ClaML claml = converter.convert(opcs4);

    assertNotNull(claml);

    ClamlMarshaller<ClaML> marshaller = new JaxbClamlMarshaller();
    marshaller.marshal(claml, new OutputStreamWriter(new FileOutputStream(CLAML_FILE)));

    assertTrue(Files.exists(Paths.get(CLAML_FILE)));
  }
}
