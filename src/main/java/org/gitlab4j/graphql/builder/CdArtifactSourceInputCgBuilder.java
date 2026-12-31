package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for a continuous deployment artifact source.
 */
public class CdArtifactSourceInputCgBuilder extends CgInputBuilder<CdArtifactSourceInputCgBuilder> {

    public CdArtifactSourceInputCgBuilder() {
        super("CdArtifactSourceInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CdArtifactSourceInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("sourceRef");
        $_field("sourceConfig");
        return this;
    }

    /**
     * Name of the artifact source.
     */
    public CdArtifactSourceInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the artifact source.
     */
    public CdArtifactSourceInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Reference of the artifact source.
     */
    public CdArtifactSourceInputCgBuilder sourceRef() {
        return $_field("sourceRef");
    }

    /**
     * Reference of the artifact source.
     */
    public CdArtifactSourceInputCgBuilder sourceRef(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceRef", options);
    }

    /**
     * Configuration of the artifact source, defined by the consuming driver.
     */
    public CdArtifactSourceInputCgBuilder sourceConfig() {
        return $_field("sourceConfig");
    }

    /**
     * Configuration of the artifact source, defined by the consuming driver.
     */
    public CdArtifactSourceInputCgBuilder sourceConfig(Consumer<CgInputFieldBuilder> options) {
        return $_field("sourceConfig", options);
    }
}
