package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DependencyProxyBlobRegistryEdgeCgBuilder extends CgTypeBuilder<DependencyProxyBlobRegistryEdgeCgBuilder> {

    public DependencyProxyBlobRegistryEdgeCgBuilder() {
        super("DependencyProxyBlobRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder node(Consumer<DependencyProxyBlobRegistryCgBuilder> selection) {
        return $_field("node", new DependencyProxyBlobRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder node(DependencyProxyBlobRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder node(Consumer<DependencyProxyBlobRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyProxyBlobRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobRegistryEdgeCgBuilder node(DependencyProxyBlobRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
