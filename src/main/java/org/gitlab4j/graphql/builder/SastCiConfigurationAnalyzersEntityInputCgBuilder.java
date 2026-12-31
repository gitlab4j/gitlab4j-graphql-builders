package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Represents the analyzers entity in SAST CI configuration
 */
public class SastCiConfigurationAnalyzersEntityInputCgBuilder extends CgInputBuilder<SastCiConfigurationAnalyzersEntityInputCgBuilder> {

    public SastCiConfigurationAnalyzersEntityInputCgBuilder() {
        super("SastCiConfigurationAnalyzersEntityInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("enabled");
        $_field("variables");
        return this;
    }

    /**
     * Name of analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * State of the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * State of the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }

    /**
     * List of variables for the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder variables() {
        return $_field("variables");
    }

    /**
     * List of variables for the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder variables(Consumer<SastCiConfigurationEntityInputCgBuilder> selection) {
        return $_field("variables", new SastCiConfigurationEntityInputCgBuilder(), selection);
    }

    /**
     * List of variables for the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityInputCgBuilder variables(Consumer<SastCiConfigurationEntityInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("variables", new SastCiConfigurationEntityInputCgBuilder(), selection, options);
    }
}
