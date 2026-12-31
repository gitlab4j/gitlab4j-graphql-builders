package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DuoWorkflowSessionArtifactEdgeCgBuilder extends CgTypeBuilder<DuoWorkflowSessionArtifactEdgeCgBuilder> {

    public DuoWorkflowSessionArtifactEdgeCgBuilder() {
        super("DuoWorkflowSessionArtifactEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder node(Consumer<DuoWorkflowSessionArtifactCgBuilder> selection) {
        return $_field("node", new DuoWorkflowSessionArtifactCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder node(DuoWorkflowSessionArtifactCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder node(Consumer<DuoWorkflowSessionArtifactCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DuoWorkflowSessionArtifactCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DuoWorkflowSessionArtifactEdgeCgBuilder node(DuoWorkflowSessionArtifactCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
