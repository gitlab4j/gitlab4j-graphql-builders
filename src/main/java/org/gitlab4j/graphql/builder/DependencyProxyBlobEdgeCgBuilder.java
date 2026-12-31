package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DependencyProxyBlobEdgeCgBuilder extends CgTypeBuilder<DependencyProxyBlobEdgeCgBuilder> {

    public DependencyProxyBlobEdgeCgBuilder() {
        super("DependencyProxyBlobEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyProxyBlobEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyProxyBlobEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyProxyBlobEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobEdgeCgBuilder node(Consumer<DependencyProxyBlobCgBuilder> selection) {
        return $_field("node", new DependencyProxyBlobCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobEdgeCgBuilder node(DependencyProxyBlobCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobEdgeCgBuilder node(Consumer<DependencyProxyBlobCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyProxyBlobCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyProxyBlobEdgeCgBuilder node(DependencyProxyBlobCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
