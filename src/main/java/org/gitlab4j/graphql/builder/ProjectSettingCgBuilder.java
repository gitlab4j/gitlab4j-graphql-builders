package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectSettingCgBuilder extends CgTypeBuilder<ProjectSettingCgBuilder> {

    public ProjectSettingCgBuilder() {
        super("ProjectSetting");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectSettingCgBuilder $_addAllFields() {
        $_field("duoAutoModeEnabled");
        $_field("duoFeaturesEnabled");
        $_field("toolApprovalForSessionEnabled");
        return this;
    }

    /**
     * Indicates whether AI audit events are stored for the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectSettingCgBuilder aiAuditEventsStorageEnabled() {
        return $_field("aiAuditEventsStorageEnabled");
    }

    /**
     * Indicates whether AI audit events are stored for the project. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ProjectSettingCgBuilder aiAuditEventsStorageEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiAuditEventsStorageEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether Duo Agent Platform auto mode is enabled for the project.
     */
    public ProjectSettingCgBuilder duoAutoModeEnabled() {
        return $_field("duoAutoModeEnabled");
    }

    /**
     * Indicates whether Duo Agent Platform auto mode is enabled for the project.
     */
    public ProjectSettingCgBuilder duoAutoModeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoAutoModeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Settings for excluding files from Duo context.
     */
    public ProjectSettingCgBuilder duoContextExclusionSettings(Consumer<DuoContextExclusionSettingsCgBuilder> selection) {
        return $_field("duoContextExclusionSettings", new DuoContextExclusionSettingsCgBuilder(), selection);
    }

    /**
     * Settings for excluding files from Duo context.
     */
    public ProjectSettingCgBuilder duoContextExclusionSettings(DuoContextExclusionSettingsCgBuilder selection) {
        return $_field("duoContextExclusionSettings", selection);
    }

    /**
     * Settings for excluding files from Duo context.
     */
    public ProjectSettingCgBuilder duoContextExclusionSettings(Consumer<DuoContextExclusionSettingsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoContextExclusionSettings", new DuoContextExclusionSettingsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Settings for excluding files from Duo context.
     */
    public ProjectSettingCgBuilder duoContextExclusionSettings(DuoContextExclusionSettingsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoContextExclusionSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the project.
     */
    public ProjectSettingCgBuilder duoFeaturesEnabled() {
        return $_field("duoFeaturesEnabled");
    }

    /**
     * Indicates whether GitLab Duo features are enabled for the project.
     */
    public ProjectSettingCgBuilder duoFeaturesEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoFeaturesEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the settings belong to.
     */
    public ProjectSettingCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the settings belong to.
     */
    public ProjectSettingCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the settings belong to.
     */
    public ProjectSettingCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the settings belong to.
     */
    public ProjectSettingCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether tool approval for Duo Workflow sessions is enabled for the project.
     */
    public ProjectSettingCgBuilder toolApprovalForSessionEnabled() {
        return $_field("toolApprovalForSessionEnabled");
    }

    /**
     * Indicates whether tool approval for Duo Workflow sessions is enabled for the project.
     */
    public ProjectSettingCgBuilder toolApprovalForSessionEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("toolApprovalForSessionEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether web-based commit signing is enabled for the project. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectSettingCgBuilder webBasedCommitSigningEnabled() {
        return $_field("webBasedCommitSigningEnabled");
    }

    /**
     * Indicates whether web-based commit signing is enabled for the project. Introduced in GitLab 18.2: Status: Experiment.
     */
    public ProjectSettingCgBuilder webBasedCommitSigningEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webBasedCommitSigningEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }
}
