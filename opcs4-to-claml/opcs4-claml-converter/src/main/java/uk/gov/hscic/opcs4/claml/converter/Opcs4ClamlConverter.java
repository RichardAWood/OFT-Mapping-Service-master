package uk.gov.hscic.opcs4.claml.converter;

public interface Opcs4ClamlConverter<O, C> {

  C convert(O opcs4);
}
