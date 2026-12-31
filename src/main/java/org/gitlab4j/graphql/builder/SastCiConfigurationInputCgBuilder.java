package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents a CI configuration of SAST
 */
public class SastCiConfigurationInputCgBuilder extends CgInputBuilder<SastCiConfigurationInputCgBuilder> {

    public SastCiConfigurationInputCgBuilder() {
        super("SastCiConfigurationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SastCiConfigurationInputCgBuilder $_addAllFields() {
        $_field("global");
        $_field("pipeline");
        $_field("analyzers");
        return this;
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder global() {
        return $_field("global");
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder global(Consumer<SastCiConfigurationEntityInputCgBuilder> selection) {
        return $_field("global", new SastCiConfigurationEntityInputCgBuilder(), selection);
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder global(Consumer<SastCiConfigurationEntityInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("global", new SastCiConfigurationEntityInputCgBuilder(), selection, options);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder pipeline() {
        return $_field("pipeline");
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder pipeline(Consumer<SastCiConfigurationEntityInputCgBuilder> selection) {
        return $_field("pipeline", new SastCiConfigurationEntityInputCgBuilder(), selection);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder pipeline(Consumer<SastCiConfigurationEntityInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("pipeline", new SastCiConfigurationEntityInputCgBuilder(), selection, options);
    }

    /**
     * List of analyzers and related variables for the SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder analyzers() {
        return $_field("analyzers");
    }

    /**
     * List of analyzers and related variables for the SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder analyzers(Consumer<SastCiConfigurationAnalyzersEntityInputCgBuilder> selection) {
        return $_field("analyzers", new SastCiConfigurationAnalyzersEntityInputCgBuilder(), selection);
    }

    /**
     * List of analyzers and related variables for the SAST configuration.
     */
    public SastCiConfigurationInputCgBuilder analyzers(Consumer<SastCiConfigurationAnalyzersEntityInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("analyzers", new SastCiConfigurationAnalyzersEntityInputCgBuilder(), selection, options);
    }
}
