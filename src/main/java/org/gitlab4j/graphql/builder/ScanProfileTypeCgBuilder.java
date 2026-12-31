package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A scan profile.
 */
public class ScanProfileTypeCgBuilder extends CgTypeBuilder<ScanProfileTypeCgBuilder> {

    public ScanProfileTypeCgBuilder() {
        super("ScanProfileType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanProfileTypeCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("gitlabRecommended");
        $_field("id");
        $_field("name");
        $_field("scanType");
        $_field("updatedAt");
        return this;
    }

    /**
     * Configuration object of the scan profile. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder configuration() {
        return $_field("configuration");
    }

    /**
     * Configuration object of the scan profile. Introduced in GitLab 19.2: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder configuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the scan profile was created.
     */
    public ScanProfileTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the scan profile was created.
     */
    public ScanProfileTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the security scan profile.
     */
    public ScanProfileTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the security scan profile.
     */
    public ScanProfileTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the scan profile is a default profile.
     */
    public ScanProfileTypeCgBuilder gitlabRecommended() {
        return $_field("gitlabRecommended");
    }

    /**
     * Indicates whether the scan profile is a default profile.
     */
    public ScanProfileTypeCgBuilder gitlabRecommended(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitlabRecommended", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the security scan profile.
     */
    public ScanProfileTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the security scan profile.
     */
    public ScanProfileTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security scan profile.
     */
    public ScanProfileTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security scan profile.
     */
    public ScanProfileTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects the scan profile is attached to, excluding archived projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Number of projects the scan profile is attached to, excluding archived projects. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan profile type.
     */
    public ScanProfileTypeCgBuilder scanType() {
        return $_field("scanType");
    }

    /**
     * Scan profile type.
     */
    public ScanProfileTypeCgBuilder scanType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger settings, including effective configuration, for the scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggerSettings(Consumer<ScanProfileTriggerSettingCgBuilder> selection) {
        return $_field("triggerSettings", new ScanProfileTriggerSettingCgBuilder(), selection);
    }

    /**
     * Trigger settings, including effective configuration, for the scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggerSettings(ScanProfileTriggerSettingCgBuilder selection) {
        return $_field("triggerSettings", selection);
    }

    /**
     * Trigger settings, including effective configuration, for the scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggerSettings(Consumer<ScanProfileTriggerSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerSettings", new ScanProfileTriggerSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger settings, including effective configuration, for the scan profile. Introduced in GitLab 19.3: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggerSettings(ScanProfileTriggerSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggerSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger types for the scan profile. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggers() {
        return $_field("triggers");
    }

    /**
     * Trigger types for the scan profile. Introduced in GitLab 18.10: Status: Experiment.
     */
    public ScanProfileTypeCgBuilder triggers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the scan profile was last updated.
     */
    public ScanProfileTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the scan profile was last updated.
     */
    public ScanProfileTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
