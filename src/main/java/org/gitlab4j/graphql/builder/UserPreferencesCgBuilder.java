package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserPreferencesCgBuilder extends CgTypeBuilder<UserPreferencesCgBuilder> {

    public UserPreferencesCgBuilder() {
        super("UserPreferences");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserPreferencesCgBuilder $_addAllFields() {
        $_field("extensionsMarketplaceOptInStatus");
        $_field("issuesSort");
        $_field("mergeRequestDashboardListType");
        $_field("mergeRequestDashboardShowDrafts");
        $_field("projectsSort");
        $_field("visibilityPipelineIdType");
        $_field("workItemsDisplaySettings");
        return this;
    }

    /**
     * Default namespace context for Duo features when namespace cannot be inferred.
     */
    public UserPreferencesCgBuilder duoDefaultNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("duoDefaultNamespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Default namespace context for Duo features when namespace cannot be inferred.
     */
    public UserPreferencesCgBuilder duoDefaultNamespace(NamespaceCgBuilder selection) {
        return $_field("duoDefaultNamespace", selection);
    }

    /**
     * Default namespace context for Duo features when namespace cannot be inferred.
     */
    public UserPreferencesCgBuilder duoDefaultNamespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoDefaultNamespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default namespace context for Duo features when namespace cannot be inferred.
     */
    public UserPreferencesCgBuilder duoDefaultNamespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoDefaultNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the Web IDE Extension Marketplace opt-in for the user.
     */
    public UserPreferencesCgBuilder extensionsMarketplaceOptInStatus() {
        return $_field("extensionsMarketplaceOptInStatus");
    }

    /**
     * Status of the Web IDE Extension Marketplace opt-in for the user.
     */
    public UserPreferencesCgBuilder extensionsMarketplaceOptInStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("extensionsMarketplaceOptInStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sort order for issue lists.
     */
    public UserPreferencesCgBuilder issuesSort() {
        return $_field("issuesSort");
    }

    /**
     * Sort order for issue lists.
     */
    public UserPreferencesCgBuilder issuesSort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesSort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Governing and billing namespace for Orbit.
     */
    public UserPreferencesCgBuilder knowledgeGraphGoverningNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("knowledgeGraphGoverningNamespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Governing and billing namespace for Orbit.
     */
    public UserPreferencesCgBuilder knowledgeGraphGoverningNamespace(NamespaceCgBuilder selection) {
        return $_field("knowledgeGraphGoverningNamespace", selection);
    }

    /**
     * Governing and billing namespace for Orbit.
     */
    public UserPreferencesCgBuilder knowledgeGraphGoverningNamespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("knowledgeGraphGoverningNamespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Governing and billing namespace for Orbit.
     */
    public UserPreferencesCgBuilder knowledgeGraphGoverningNamespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("knowledgeGraphGoverningNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request dashboard list rendering type.
     */
    public UserPreferencesCgBuilder mergeRequestDashboardListType() {
        return $_field("mergeRequestDashboardListType");
    }

    /**
     * Merge request dashboard list rendering type.
     */
    public UserPreferencesCgBuilder mergeRequestDashboardListType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestDashboardListType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Show draft merge requests on merge request dashboard.
     */
    public UserPreferencesCgBuilder mergeRequestDashboardShowDrafts() {
        return $_field("mergeRequestDashboardShowDrafts");
    }

    /**
     * Show draft merge requests on merge request dashboard.
     */
    public UserPreferencesCgBuilder mergeRequestDashboardShowDrafts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestDashboardShowDrafts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Orbit agent settings for the user. Introduced in GitLab 19.0: Status: Experiment.
     */
    public UserPreferencesCgBuilder orbitSettings() {
        return $_field("orbitSettings");
    }

    /**
     * Orbit agent settings for the user. Introduced in GitLab 19.0: Status: Experiment.
     */
    public UserPreferencesCgBuilder orbitSettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("orbitSettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default list view for organization groups and projects. Introduced in GitLab 17.2: Status: Experiment.
     */
    public UserPreferencesCgBuilder organizationGroupsProjectsDisplay() {
        return $_field("organizationGroupsProjectsDisplay");
    }

    /**
     * Default list view for organization groups and projects. Introduced in GitLab 17.2: Status: Experiment.
     */
    public UserPreferencesCgBuilder organizationGroupsProjectsDisplay(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationGroupsProjectsDisplay", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sort order for organization groups and projects. Introduced in GitLab 17.2: Status: Experiment.
     */
    public UserPreferencesCgBuilder organizationGroupsProjectsSort() {
        return $_field("organizationGroupsProjectsSort");
    }

    /**
     * Sort order for organization groups and projects. Introduced in GitLab 17.2: Status: Experiment.
     */
    public UserPreferencesCgBuilder organizationGroupsProjectsSort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organizationGroupsProjectsSort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sort order for projects.
     */
    public UserPreferencesCgBuilder projectsSort() {
        return $_field("projectsSort");
    }

    /**
     * Sort order for projects.
     */
    public UserPreferencesCgBuilder projectsSort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectsSort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timezone of the user. Introduced in GitLab 17.7: Status: Experiment.
     */
    public UserPreferencesCgBuilder timezone() {
        return $_field("timezone");
    }

    /**
     * Timezone of the user. Introduced in GitLab 17.7: Status: Experiment.
     */
    public UserPreferencesCgBuilder timezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Use work item view instead of legacy issue view. Deprecated in GitLab 19.5: Work item view is always used.
     *
     * @deprecated Work item view is always used. Deprecated in GitLab 19.5.
     */
    @Deprecated
    public UserPreferencesCgBuilder useWorkItemsView() {
        return $_field("useWorkItemsView");
    }

    /**
     * Use work item view instead of legacy issue view. Deprecated in GitLab 19.5: Work item view is always used.
     *
     * @deprecated Work item view is always used. Deprecated in GitLab 19.5.
     */
    @Deprecated
    public UserPreferencesCgBuilder useWorkItemsView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("useWorkItemsView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Determines whether the pipeline list shows ID or IID.
     */
    public UserPreferencesCgBuilder visibilityPipelineIdType() {
        return $_field("visibilityPipelineIdType");
    }

    /**
     * Determines whether the pipeline list shows ID or IID.
     */
    public UserPreferencesCgBuilder visibilityPipelineIdType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visibilityPipelineIdType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether to skip the commit message modal and use the auto-generated commit message when saving changes to a wiki document. Introduced in GitLab 18.10: Status: Experiment.
     */
    public UserPreferencesCgBuilder wikiUseAutoCommitMessage() {
        return $_field("wikiUseAutoCommitMessage");
    }

    /**
     * Whether to skip the commit message modal and use the auto-generated commit message when saving changes to a wiki document. Introduced in GitLab 18.10: Status: Experiment.
     */
    public UserPreferencesCgBuilder wikiUseAutoCommitMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiUseAutoCommitMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display settings for the work item lists.
     */
    public UserPreferencesCgBuilder workItemsDisplaySettings() {
        return $_field("workItemsDisplaySettings");
    }

    /**
     * Display settings for the work item lists.
     */
    public UserPreferencesCgBuilder workItemsDisplaySettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemsDisplaySettings", new CgFieldBuilder.WithoutArgs(), options);
    }
}
