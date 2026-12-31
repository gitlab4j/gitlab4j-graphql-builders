package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PagesDeploymentEdgeCgBuilder extends CgTypeBuilder<PagesDeploymentEdgeCgBuilder> {

    public PagesDeploymentEdgeCgBuilder() {
        super("PagesDeploymentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PagesDeploymentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PagesDeploymentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PagesDeploymentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentEdgeCgBuilder node(Consumer<PagesDeploymentCgBuilder> selection) {
        return $_field("node", new PagesDeploymentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentEdgeCgBuilder node(PagesDeploymentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentEdgeCgBuilder node(Consumer<PagesDeploymentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PagesDeploymentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentEdgeCgBuilder node(PagesDeploymentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
