package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for a continuous deployment service.
 */
public class CdServiceInputCgBuilder extends CgInputBuilder<CdServiceInputCgBuilder> {

    public CdServiceInputCgBuilder() {
        super("CdServiceInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CdServiceInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("description");
        $_field("artifactSources");
        return this;
    }

    /**
     * Name of the service.
     */
    public CdServiceInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the service.
     */
    public CdServiceInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Description of the service.
     */
    public CdServiceInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the service.
     */
    public CdServiceInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Artifact sources to create for the service, up to 1000.
     */
    public CdServiceInputCgBuilder artifactSources() {
        return $_field("artifactSources");
    }

    /**
     * Artifact sources to create for the service, up to 1000.
     */
    public CdServiceInputCgBuilder artifactSources(Consumer<CdArtifactSourceInputCgBuilder> selection) {
        return $_field("artifactSources", new CdArtifactSourceInputCgBuilder(), selection);
    }

    /**
     * Artifact sources to create for the service, up to 1000.
     */
    public CdServiceInputCgBuilder artifactSources(Consumer<CdArtifactSourceInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("artifactSources", new CdArtifactSourceInputCgBuilder(), selection, options);
    }
}
