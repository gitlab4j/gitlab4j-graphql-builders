package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdEnvironmentDriverBindingEdgeCgBuilder extends CgTypeBuilder<CdEnvironmentDriverBindingEdgeCgBuilder> {

    public CdEnvironmentDriverBindingEdgeCgBuilder() {
        super("CdEnvironmentDriverBindingEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder node(Consumer<CdEnvironmentDriverBindingCgBuilder> selection) {
        return $_field("node", new CdEnvironmentDriverBindingCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder node(CdEnvironmentDriverBindingCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder node(Consumer<CdEnvironmentDriverBindingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdEnvironmentDriverBindingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentDriverBindingEdgeCgBuilder node(CdEnvironmentDriverBindingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
