package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SecurityTrackedRefEdgeCgBuilder extends CgTypeBuilder<SecurityTrackedRefEdgeCgBuilder> {

    public SecurityTrackedRefEdgeCgBuilder() {
        super("SecurityTrackedRefEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SecurityTrackedRefEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SecurityTrackedRefEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SecurityTrackedRefEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityTrackedRefEdgeCgBuilder node(Consumer<SecurityTrackedRefCgBuilder> selection) {
        return $_field("node", new SecurityTrackedRefCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityTrackedRefEdgeCgBuilder node(SecurityTrackedRefCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityTrackedRefEdgeCgBuilder node(Consumer<SecurityTrackedRefCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SecurityTrackedRefCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SecurityTrackedRefEdgeCgBuilder node(SecurityTrackedRefCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
