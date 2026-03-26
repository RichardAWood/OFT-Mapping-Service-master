package uk.gov.hscic.opcs4.claml.converter;

import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import uk.gov.hscic.claml.xml.ClaML;
import uk.gov.hscic.claml.xml.Class;
import uk.gov.hscic.claml.xml.ClassKind;
import uk.gov.hscic.claml.xml.ClassKinds;
import uk.gov.hscic.claml.xml.Identifier;
import uk.gov.hscic.claml.xml.Label;
import uk.gov.hscic.claml.xml.Meta;
import uk.gov.hscic.claml.xml.ObjectFactory;
import uk.gov.hscic.claml.xml.Rubric;
import uk.gov.hscic.claml.xml.RubricKind;
import uk.gov.hscic.claml.xml.RubricKinds;
import uk.gov.hscic.claml.xml.SubClass;
import uk.gov.hscic.claml.xml.SuperClass;
import uk.gov.hscic.claml.xml.Title;
import uk.gov.hscic.claml.xml.UsageKind;
import uk.gov.hscic.claml.xml.UsageKinds;
import uk.gov.hscic.opcs4.xml.Catagory;
import uk.gov.hscic.opcs4.xml.CatagoryEntry;
import uk.gov.hscic.opcs4.xml.Chapter;
import uk.gov.hscic.opcs4.xml.Entry;
import uk.gov.hscic.opcs4.xml.Part;
import uk.gov.hscic.opcs4.xml.PseudoSection;
import uk.gov.hscic.opcs4.xml.Subsection;
import uk.gov.hscic.opcs4.xml.Volume;

public final class Volume1Opcs4ClamlConverter implements Opcs4ClamlConverter<Volume, ClaML> {

  private static final Map<String, ClassKind> CLASS_KINDS = new HashMap<>();
  private static final Map<String, UsageKind> USAGE_KINDS = new HashMap<>();
  private static final Map<String, RubricKind> RUBRIC_KINDS = new HashMap<>();

  private final ObjectFactory clamlFactory;

  public Volume1Opcs4ClamlConverter() {
    clamlFactory = new ObjectFactory();

    initKinds();
  }

  private void initKinds() {

    CLASS_KINDS.put("category", createClassKind("category"));
    CLASS_KINDS.put("block", createClassKind("block"));
    CLASS_KINDS.put("chapter", createClassKind("chapter"));

    USAGE_KINDS.put("aster", createUsageKind("aster", "*"));
    USAGE_KINDS.put("daggar", createUsageKind("daggar", "+"));

    RUBRIC_KINDS.put("footnote", createRubricKind("footnote", "false"));
    RUBRIC_KINDS.put("text", createRubricKind("text", "false"));
    RUBRIC_KINDS.put("coding-hint", createRubricKind("coding-hint", "false"));
    RUBRIC_KINDS.put("definition", createRubricKind("definition", "false"));
    RUBRIC_KINDS.put("introduction", createRubricKind("introduction", "false"));
    RUBRIC_KINDS.put("modifierlink", createRubricKind("modifierlink", "false"));
    RUBRIC_KINDS.put("note", createRubricKind("note", "false"));
    RUBRIC_KINDS.put("exclusion", createRubricKind("exclusion", "false"));
    RUBRIC_KINDS.put("inclusion", createRubricKind("inclusion", "false"));
    RUBRIC_KINDS.put("preferredLong", createRubricKind("preferredLong", "false"));
    RUBRIC_KINDS.put("preferred", createRubricKind("preferred", "false"));
  }

  private ClassKind createClassKind(final String name) {

    ClassKind classKindElement = clamlFactory.createClassKind();
    classKindElement.setName(name);

    return classKindElement;
  }

  private UsageKind createUsageKind(final String name, final String mark) {

    UsageKind usageKindElement = clamlFactory.createUsageKind();
    usageKindElement.setName(name);
    usageKindElement.setMark(mark);

    return usageKindElement;
  }

  private RubricKind createRubricKind(final String name, final String inherited) {

    RubricKind rubricKindElement = clamlFactory.createRubricKind();
    rubricKindElement.setName(name);
    rubricKindElement.setInherited(inherited);

    return rubricKindElement;
  }

  private Class createClass(final String code, final String title, final String kind) {

    Label labelElement = clamlFactory.createLabel();
    labelElement.setvalue(title);

    Rubric rubricElement = clamlFactory.createRubric();
    rubricElement.setId(code);
    rubricElement.setKind(RUBRIC_KINDS.get("text"));
    rubricElement.getLabel().add(labelElement);

    Class classElement = clamlFactory.createClass();
    classElement.setCode(code);
    classElement.setKind(CLASS_KINDS.get(kind));
    classElement.getRubric().add(rubricElement);

    return classElement;
  }

  private SubClass createSubClass(final String code) {

    SubClass subClassElement = clamlFactory.createSubClass();
    subClassElement.setCode(code);

    return subClassElement;
  }

  private SuperClass createSuperClass(final String code) {

    SuperClass superClassElement = clamlFactory.createSuperClass();
    superClassElement.setCode(code);

    return superClassElement;
  }

  @Override
  public ClaML convert(final Volume opcs4) {

    ClaML claml = createClaml();
    Meta topLevelSort = addTopLevelSort(claml);
    addLang(claml);
    addIdentifier(claml);
    setTitle(claml);
    setClassKinds(claml);
    setUsageKinds(claml);
    setRubricKinds(claml);

    List<Part> parts = sortParts(opcs4);

    Map<String, Catagory> guidCatagoryLookup = processPart2(parts.get(1));

    for (Chapter chapter : parts.get(0).getChapter()) {

      addToTopLevelSort(topLevelSort, chapter.getValue());

      Class chapterClass = createClass(chapter.getValue(), chapter.getDescription(), "chapter");
      addClass(claml, chapterClass);

      for (Object chapterChild : chapter.getSubsectionOrPseudoSection()) {

        Subsection subsection;
        if (chapterChild instanceof Subsection) {
          subsection = (Subsection) chapterChild;
        } else {
          continue;
        }

        Class subsectionClass = createClass(subsection.getRange(), subsection.getName(), "block");
        addClass(claml, chapterClass, subsectionClass);

        for (Object subsectionChild : subsection.getRangeItemOrEntryOrSectionNotesOrCatagoryOrPseudoSection()) {

          Entry entry;
          if (subsectionChild instanceof Entry) {
            entry = (Entry) subsectionChild;
          } else {
            continue;
          }

          Class entryClass = createClass(entry.getCode(), entry.getDescription(), "category");
          addClass(claml, subsectionClass, entryClass);

          for (Object catagoryChild : guidCatagoryLookup.get(entry.getGuid()).getCatagoryEntryOrSectionNotes()) {

            CatagoryEntry catagoryEntry;
            if (catagoryChild instanceof CatagoryEntry) {
              catagoryEntry = (CatagoryEntry) catagoryChild;
            } else {
              continue;
            }

            Class catagoryEntryClass = createClass(catagoryEntry.getCode(), catagoryEntry.getDescription(), "category");
            addClass(claml, entryClass, catagoryEntryClass);
          }
        }
      }
    }

    return claml;
  }

  private Map<String, Catagory> processPart2(final Part part) {

    Map<String, Catagory> guidCatagoryLookup = new HashMap<>();

    for (Chapter chapter : part.getChapter()) {

      for (Object chapterChild : chapter.getSubsectionOrPseudoSection()) {

        if (chapterChild instanceof Subsection) {

          for (Object subsectionChild : ((Subsection) chapterChild).getRangeItemOrEntryOrSectionNotesOrCatagoryOrPseudoSection()) {

            if (subsectionChild instanceof Catagory) {
              Catagory catagory = (Catagory) subsectionChild;
              guidCatagoryLookup.put((catagory).getGuid(), catagory);
            }
          }

        } else if (chapterChild instanceof PseudoSection) {

          for (Object pseudoSectionChild : ((PseudoSection) chapterChild).getCatagory()) {

            if (pseudoSectionChild instanceof Catagory) {
              Catagory catagory = (Catagory) pseudoSectionChild;
              guidCatagoryLookup.put((catagory).getGuid(), catagory);
            }
          }
        }
      }
    }

    return guidCatagoryLookup;
  }

  private void addClass(final ClaML claml, Class clazz) {
    claml.getClazz().add(clazz);
  }

  private void addClass(ClaML claml, final Class superClass, final Class clazz) {

    clazz.getSuperClass().add(createSuperClass(superClass.getCode()));
    superClass.getSubClass().add(createSubClass(clazz.getCode()));

    addClass(claml, clazz);
  }

  private void setRubricKinds(final ClaML claml) {

    RubricKinds rubricKindsElement = clamlFactory.createRubricKinds();
    claml.setRubricKinds(rubricKindsElement);
    claml.getRubricKinds().getRubricKind().addAll(RUBRIC_KINDS.values());
  }

  private void setUsageKinds(final ClaML claml) {

    UsageKinds usageKindsElement = clamlFactory.createUsageKinds();
    claml.setUsageKinds(usageKindsElement);
    claml.getUsageKinds().getUsageKind().addAll(USAGE_KINDS.values());
  }

  private void setClassKinds(final ClaML claml) {

    ClassKinds classKindsElement = clamlFactory.createClassKinds();
    claml.setClassKinds(classKindsElement);
    claml.getClassKinds().getClassKind().addAll(CLASS_KINDS.values());
  }

  private void setTitle(final ClaML claml) {

    Title titleElement = clamlFactory.createTitle();
    titleElement.setDate("2013-11-01");
    titleElement.setName("OPCS-4");
    titleElement.setVersion("2013-11-01");
    claml.setTitle(titleElement);
  }

  private void addIdentifier(final ClaML claml) {

    Identifier identifier = clamlFactory.createIdentifier();
    identifier.setAuthority("HSCIC");
    identifier.setUid("volume1.xml");
    claml.getIdentifier().add(identifier);
  }

  private void addLang(final ClaML claml) {

    Meta lang = new Meta();
    lang.setName("lang");
    lang.setValue("en");
    claml.getMeta().add(lang);
  }

  private Meta addTopLevelSort(final ClaML claml) {

    Meta topLevelSort = new Meta();
    topLevelSort.setName("TopLevelSort");
    topLevelSort.setValue("");
    claml.getMeta().add(topLevelSort);

    return topLevelSort;
  }

  private void addToTopLevelSort(final Meta topLevelSort, final String value) {

    String values = topLevelSort.getValue();
    if (!values.isEmpty()) {
      values += " ";
    }

    values += value;

    topLevelSort.setValue(values);
  }

  private ClaML createClaml() {

    return clamlFactory.createClaML();
  }

  private List<Part> sortParts(final Volume opcs4) {

    List<Part> parts = opcs4.getPart();

    Collections.sort(parts, new Comparator<Part>() {

      public int compare(final Part p1, final Part p2) {
        return p1.getNumber().compareTo(p1.getNumber());
      }
    });

    return parts;
  }
}
