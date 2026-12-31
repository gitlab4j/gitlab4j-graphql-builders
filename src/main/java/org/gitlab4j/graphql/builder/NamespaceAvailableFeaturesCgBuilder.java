package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceAvailableFeaturesCgBuilder extends CgTypeBuilder<NamespaceAvailableFeaturesCgBuilder> {

    public NamespaceAvailableFeaturesCgBuilder() {
        super("NamespaceAvailableFeatures");
    }

    /**
     * Whether blocked issues are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasBlockedIssuesFeature() {
        return $_field("hasBlockedIssuesFeature");
    }

    /**
     * Whether blocked issues are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasBlockedIssuesFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasBlockedIssuesFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether custom fields are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasCustomFieldsFeature() {
        return $_field("hasCustomFieldsFeature");
    }

    /**
     * Whether custom fields are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasCustomFieldsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasCustomFieldsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether design management is enabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasDesignManagementFeature() {
        return $_field("hasDesignManagementFeature");
    }

    /**
     * Whether design management is enabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasDesignManagementFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasDesignManagementFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether Duo remote flows are enabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasDuoRemoteFlowsFeature() {
        return $_field("hasDuoRemoteFlowsFeature");
    }

    /**
     * Whether Duo remote flows are enabled for the namespace. Introduced in GitLab 18.6: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasDuoRemoteFlowsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasDuoRemoteFlowsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether epics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasEpicsFeature() {
        return $_field("hasEpicsFeature");
    }

    /**
     * Whether epics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasEpicsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasEpicsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether group bulk edit is enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasGroupBulkEditFeature() {
        return $_field("hasGroupBulkEditFeature");
    }

    /**
     * Whether group bulk edit is enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasGroupBulkEditFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasGroupBulkEditFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether issuable health status is enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIssuableHealthStatusFeature() {
        return $_field("hasIssuableHealthStatusFeature");
    }

    /**
     * Whether issuable health status is enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIssuableHealthStatusFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasIssuableHealthStatusFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether issue weights are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIssueWeightsFeature() {
        return $_field("hasIssueWeightsFeature");
    }

    /**
     * Whether issue weights are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIssueWeightsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasIssueWeightsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether iterations are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIterationsFeature() {
        return $_field("hasIterationsFeature");
    }

    /**
     * Whether iterations are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasIterationsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasIterationsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether linked items epics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasLinkedItemsEpicsFeature() {
        return $_field("hasLinkedItemsEpicsFeature");
    }

    /**
     * Whether linked items epics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasLinkedItemsEpicsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasLinkedItemsEpicsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether OKRs are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasOkrsFeature() {
        return $_field("hasOkrsFeature");
    }

    /**
     * Whether OKRs are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasOkrsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasOkrsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether quality management is enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasQualityManagementFeature() {
        return $_field("hasQualityManagementFeature");
    }

    /**
     * Whether quality management is enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasQualityManagementFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasQualityManagementFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether scoped labels are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasScopedLabelsFeature() {
        return $_field("hasScopedLabelsFeature");
    }

    /**
     * Whether scoped labels are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasScopedLabelsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasScopedLabelsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether subepics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasSubepicsFeature() {
        return $_field("hasSubepicsFeature");
    }

    /**
     * Whether subepics are enabled for the namespace. Introduced in GitLab 18.1: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasSubepicsFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasSubepicsFeature", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether work item statuses are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasWorkItemStatusFeature() {
        return $_field("hasWorkItemStatusFeature");
    }

    /**
     * Whether work item statuses are enabled for the namespace. Introduced in GitLab 18.3: Status: Experiment.
     */
    public NamespaceAvailableFeaturesCgBuilder hasWorkItemStatusFeature(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasWorkItemStatusFeature", new CgFieldBuilder.WithoutArgs(), options);
    }
}
