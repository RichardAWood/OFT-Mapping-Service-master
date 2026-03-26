package org.ihtsdo.otf.mapping.jpa.services;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.ihtsdo.otf.mapping.helpers.GraphHelper;
import org.ihtsdo.otf.mapping.rf2.Concept;
import org.ihtsdo.otf.mapping.services.ContentService;
import org.ihtsdo.otf.mapping.services.MetadataService;

public final class SnomedUkMetadataServiceJpaHelper extends RootServiceJpa implements MetadataService {

  private static final String IS_A_RELATIONSHIP_TYPE = "116680003";
  private static final String[] PARENT_TERMINOLOGY_IDS = {
    // Complex map extended with map block type reference set (foundation metadata concept)
    "999001671000000105"
  };

  private final SnomedMetadataServiceJpaHelper delegate;

  public SnomedUkMetadataServiceJpaHelper() throws Exception {

    super();

    delegate = new SnomedMetadataServiceJpaHelper();
  }

  @Override
  public Map<String, Map<String, String>> getAllMetadata(final String terminology, final String version) {

    return delegate.getAllMetadata(terminology, version);
  }

  @Override
  public Map<String, String> getModules(final String terminology, final String version) throws Exception {

    return delegate.getModules(terminology, version);
  }

  @Override
  public Map<String, String> getAttributeValueRefSets(final String terminology, final String version) throws Exception {

    return delegate.getAttributeValueRefSets(terminology, version);
  }

  @Override
  public Map<String, String> getComplexMapRefSets(final String terminology, final String version) throws Exception {

    Map<String, String> map = delegate.getComplexMapRefSets(terminology, version);

    ContentService contentService = new ContentServiceJpa();

    Set<Concept> descendants = new HashSet<>();
    for (String terminologyId : PARENT_TERMINOLOGY_IDS) {
      descendants.addAll(getDescendantConcepts(contentService, terminologyId, terminology, version, IS_A_RELATIONSHIP_TYPE));
    }

    contentService.close();

    for (Concept descendant : descendants) {
      if (descendant.isActive()) {
        map.put(descendant.getTerminologyId(), descendant.getDefaultPreferredName());
      }
    }

    return map;
  }

  @Override
  public Map<String, String> getLanguageRefSets(final String terminology, final String version) throws Exception {

    return delegate.getLanguageRefSets(terminology, version);
  }

  @Override
  public Map<String, String> getSimpleMapRefSets(final String terminology, final String version) throws Exception {

    return delegate.getSimpleMapRefSets(terminology, version);
  }

  @Override
  public Map<String, String> getSimpleRefSets(final String terminology, final String version) throws Exception {

    return delegate.getSimpleRefSets(terminology, version);
  }

  @Override
  public Map<String, String> getMapRelations(final String terminology, final String version) throws Exception {

    return delegate.getMapRelations(terminology, version);
  }

  @Override
  public Map<String, String> getDefinitionStatuses(final String terminology, final String version) throws Exception {

    return delegate.getDefinitionStatuses(terminology, version);
  }

  @Override
  public Map<String, String> getDescriptionTypes(final String terminology, final String version) throws Exception {

    return delegate.getDescriptionTypes(terminology, version);
  }

  @Override
  public Map<String, String> getCaseSignificances(final String terminology, final String version) throws Exception {

    return delegate.getCaseSignificances(terminology, version);
  }

  @Override
  public Map<String, String> getRelationshipTypes(final String terminology, final String version) throws Exception {

    return delegate.getRelationshipTypes(terminology, version);
  }

  @Override
  public Map<String, String> getHierarchicalRelationshipTypes(final String terminology, final String version) throws Exception {

    return delegate.getHierarchicalRelationshipTypes(terminology, version);
  }

  @Override
  public Map<String, String> getRelationshipCharacteristicTypes(final String terminology, final String version) throws Exception {

    return delegate.getRelationshipCharacteristicTypes(terminology, version);
  }

  @Override
  public Map<String, String> getRelationshipModifiers(final String terminology, final String version) throws Exception {

    return delegate.getRelationshipModifiers(terminology, version);
  }

  @Override
  public void close() {

    delegate.close();
  }

  @Override
  public List<String> getTerminologies() {

    return delegate.getTerminologies();
  }

  @Override
  public List<String> getVersions(final String terminology) {

    return delegate.getVersions(terminology);
  }

  @Override
  public String getLatestVersion(final String terminology) {

    return delegate.getLatestVersion(terminology);
  }

  @Override
  public String getPreviousVersion(final String terminology) {

    return delegate.getPreviousVersion(terminology);
  }

  @Override
  public Map<String, String> getTerminologyLatestVersions() {

    return delegate.getTerminologyLatestVersions();
  }

  @Override
  public void initializeFieldNames() throws Exception {

    delegate.initializeFieldNames();
  }

  private Set<Concept> getDescendantConcepts(
          final ContentService contentService, final String terminologyId,
          final String terminology, final String terminologyVersion,
          final String typeId) throws Exception {

    Concept concept = contentService.getConcept(terminologyId, terminology, terminologyVersion);

    return GraphHelper.getDescendantConcepts(concept, typeId);
  }
}
