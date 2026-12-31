package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PagesDeploymentRegistryEdgeCgBuilder extends CgTypeBuilder<PagesDeploymentRegistryEdgeCgBuilder> {

    public PagesDeploymentRegistryEdgeCgBuilder() {
        super("PagesDeploymentRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PagesDeploymentRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PagesDeploymentRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PagesDeploymentRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentRegistryEdgeCgBuilder node(Consumer<PagesDeploymentRegistryCgBuilder> selection) {
        return $_field("node", new PagesDeploymentRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentRegistryEdgeCgBuilder node(PagesDeploymentRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentRegistryEdgeCgBuilder node(Consumer<PagesDeploymentRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PagesDeploymentRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PagesDeploymentRegistryEdgeCgBuilder node(PagesDeploymentRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
