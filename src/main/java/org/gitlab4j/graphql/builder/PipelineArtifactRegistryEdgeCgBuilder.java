package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PipelineArtifactRegistryEdgeCgBuilder extends CgTypeBuilder<PipelineArtifactRegistryEdgeCgBuilder> {

    public PipelineArtifactRegistryEdgeCgBuilder() {
        super("PipelineArtifactRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PipelineArtifactRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineArtifactRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PipelineArtifactRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineArtifactRegistryEdgeCgBuilder node(Consumer<PipelineArtifactRegistryCgBuilder> selection) {
        return $_field("node", new PipelineArtifactRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineArtifactRegistryEdgeCgBuilder node(PipelineArtifactRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineArtifactRegistryEdgeCgBuilder node(Consumer<PipelineArtifactRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PipelineArtifactRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PipelineArtifactRegistryEdgeCgBuilder node(PipelineArtifactRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
