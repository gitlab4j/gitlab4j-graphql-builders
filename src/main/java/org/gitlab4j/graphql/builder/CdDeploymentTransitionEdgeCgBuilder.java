package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdDeploymentTransitionEdgeCgBuilder extends CgTypeBuilder<CdDeploymentTransitionEdgeCgBuilder> {

    public CdDeploymentTransitionEdgeCgBuilder() {
        super("CdDeploymentTransitionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdDeploymentTransitionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdDeploymentTransitionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdDeploymentTransitionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentTransitionEdgeCgBuilder node(Consumer<CdDeploymentTransitionCgBuilder> selection) {
        return $_field("node", new CdDeploymentTransitionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentTransitionEdgeCgBuilder node(CdDeploymentTransitionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentTransitionEdgeCgBuilder node(Consumer<CdDeploymentTransitionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdDeploymentTransitionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentTransitionEdgeCgBuilder node(CdDeploymentTransitionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
