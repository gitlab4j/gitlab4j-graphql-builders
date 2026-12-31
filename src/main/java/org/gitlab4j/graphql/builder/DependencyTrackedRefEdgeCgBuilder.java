package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DependencyTrackedRefEdgeCgBuilder extends CgTypeBuilder<DependencyTrackedRefEdgeCgBuilder> {

    public DependencyTrackedRefEdgeCgBuilder() {
        super("DependencyTrackedRefEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DependencyTrackedRefEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyTrackedRefEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DependencyTrackedRefEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyTrackedRefEdgeCgBuilder node(Consumer<DependencyTrackedRefCgBuilder> selection) {
        return $_field("node", new DependencyTrackedRefCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyTrackedRefEdgeCgBuilder node(DependencyTrackedRefCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyTrackedRefEdgeCgBuilder node(Consumer<DependencyTrackedRefCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DependencyTrackedRefCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DependencyTrackedRefEdgeCgBuilder node(DependencyTrackedRefCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
