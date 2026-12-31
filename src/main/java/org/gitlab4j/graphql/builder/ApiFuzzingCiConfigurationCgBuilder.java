package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Data associated with configuring API fuzzing scans in GitLab CI
 */
public class ApiFuzzingCiConfigurationCgBuilder extends CgTypeBuilder<ApiFuzzingCiConfigurationCgBuilder> {

    public ApiFuzzingCiConfigurationCgBuilder() {
        super("ApiFuzzingCiConfiguration");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ApiFuzzingCiConfigurationCgBuilder $_addAllFields() {
        $_field("scanModes");
        return this;
    }

    /**
     * All available scan modes.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanModes() {
        return $_field("scanModes");
    }

    /**
     * All available scan modes.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanModes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanModes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All default scan profiles.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanProfiles(Consumer<ApiFuzzingScanProfileCgBuilder> selection) {
        return $_field("scanProfiles", new ApiFuzzingScanProfileCgBuilder(), selection);
    }

    /**
     * All default scan profiles.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanProfiles(ApiFuzzingScanProfileCgBuilder selection) {
        return $_field("scanProfiles", selection);
    }

    /**
     * All default scan profiles.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanProfiles(Consumer<ApiFuzzingScanProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfiles", new ApiFuzzingScanProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All default scan profiles.
     */
    public ApiFuzzingCiConfigurationCgBuilder scanProfiles(ApiFuzzingScanProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfiles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
