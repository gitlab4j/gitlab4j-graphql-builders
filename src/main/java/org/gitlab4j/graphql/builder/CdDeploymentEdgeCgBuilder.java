package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdDeploymentEdgeCgBuilder extends CgTypeBuilder<CdDeploymentEdgeCgBuilder> {

    public CdDeploymentEdgeCgBuilder() {
        super("CdDeploymentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdDeploymentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdDeploymentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdDeploymentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentEdgeCgBuilder node(Consumer<CdDeploymentCgBuilder> selection) {
        return $_field("node", new CdDeploymentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentEdgeCgBuilder node(CdDeploymentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentEdgeCgBuilder node(Consumer<CdDeploymentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdDeploymentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdDeploymentEdgeCgBuilder node(CdDeploymentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
