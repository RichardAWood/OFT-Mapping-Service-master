package org.ihtsdo.otf.mapping.jpa.handlers;

import java.util.Set;
import org.ihtsdo.otf.mapping.helpers.MapAdviceList;
import org.ihtsdo.otf.mapping.helpers.ProjectSpecificAlgorithmHandler;
import org.ihtsdo.otf.mapping.helpers.TreePositionList;
import org.ihtsdo.otf.mapping.helpers.ValidationResult;
import org.ihtsdo.otf.mapping.helpers.ValidationResultJpa;
import org.ihtsdo.otf.mapping.model.MapEntry;
import org.ihtsdo.otf.mapping.model.MapProject;
import org.ihtsdo.otf.mapping.model.MapRecord;
import org.ihtsdo.otf.mapping.model.MapRelation;
import org.ihtsdo.otf.mapping.model.MapUser;
import org.ihtsdo.otf.mapping.rf2.ComplexMapRefSetMember;
import org.ihtsdo.otf.mapping.rf2.Concept;
import org.ihtsdo.otf.mapping.workflow.TrackingRecord;

public final class NonValidatingICD10ProjectSpecificAlgorithmHandler implements ProjectSpecificAlgorithmHandler {

  private ICD10ProjectSpecificAlgorithmHandler delegate;

  public NonValidatingICD10ProjectSpecificAlgorithmHandler() {
    delegate = new ICD10ProjectSpecificAlgorithmHandler();
  }

  @Override
  public MapProject getMapProject() {
    return delegate.getMapProject();
  }

  @Override
  public void setMapProject(final MapProject mapProject) {
    delegate.setMapProject(mapProject);
  }

  @Override
  public ValidationResult validateRecord(final MapRecord mapRecord) throws Exception {
    return new ValidationResultJpa();
  }

  @Override
  public ValidationResult validateTargetCodes(final MapRecord mapRecord) throws Exception {
    return new ValidationResultJpa();
  }

  @Override
  public MapAdviceList computeMapAdvice(final MapRecord mapRecord, final MapEntry mapEntry) throws Exception {
    return delegate.computeMapAdvice(mapRecord, mapEntry);
  }

  @Override
  public MapRelation computeMapRelation(final MapRecord mapRecord, final MapEntry mapEntry) throws Exception {
    return delegate.computeMapRelation(mapRecord, mapEntry);
  }

  @Override
  public ValidationResult compareMapRecords(final MapRecord record1, final MapRecord record2) {
    return delegate.compareMapRecords(record1, record2);
  }

  @Override
  public boolean isTargetCodeValid(final String terminologyId) throws Exception {
    return true;
  }

  @Override
  public void computeTargetTerminologyNotes(final TreePositionList treePositions) throws Exception {
    delegate.computeTargetTerminologyNotes(treePositions);
  }

  @Override
  public Set<MapRecord> assignFromInitialRecord(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapRecord mapRecord, final MapUser mapUser) throws Exception {
    return delegate.assignFromInitialRecord(trackingRecord, mapRecords, mapRecord, mapUser);
  }

  @Override
  public Set<MapRecord> assignFromScratch(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final Concept concept, final MapUser mapUser) throws Exception {
    return delegate.assignFromScratch(trackingRecord, mapRecords, concept, mapUser);
  }

  @Override
  public Set<MapRecord> unassign(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapUser mapUser) throws Exception {
    return delegate.unassign(trackingRecord, mapRecords, mapUser);
  }

  @Override
  public Set<MapRecord> finishEditing(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapUser mapUser) throws Exception {
    return delegate.finishEditing(trackingRecord, mapRecords, mapUser);
  }

  @Override
  public Set<MapRecord> saveForLater(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapUser mapUser) throws Exception {
    return delegate.saveForLater(trackingRecord, mapRecords, mapUser);
  }

  @Override
  public Set<MapRecord> cancelWork(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapUser mapUser) throws Exception {
    return delegate.saveForLater(trackingRecord, mapRecords, mapUser);
  }

  @Override
  public Set<MapRecord> publish(final TrackingRecord trackingRecord, final Set<MapRecord> mapRecords, final MapUser mapUser) throws Exception {
    return delegate.publish(trackingRecord, mapRecords, mapUser);
  }

  @Override
  public Set<String> getDependentModules() {
    return delegate.getDependentModules();
  }

  @Override
  public String getModuleDependencyRefSetId() {
    return delegate.getModuleDependencyRefSetId();
  }

  @Override
  public ValidationResult validateForRelease(ComplexMapRefSetMember member) throws Exception {
    return new ValidationResultJpa();
  }

  @Override
  public MapRelation getDefaultUpPropagatedMapRelation() throws Exception {
    return delegate.getDefaultUpPropagatedMapRelation();
  }

  @Override
  public String getDefaultTargetNameForBlankTarget() {
    return delegate.getDefaultTargetNameForBlankTarget();
  }
}
