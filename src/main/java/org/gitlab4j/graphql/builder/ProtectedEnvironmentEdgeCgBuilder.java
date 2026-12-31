package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProtectedEnvironmentEdgeCgBuilder extends CgTypeBuilder<ProtectedEnvironmentEdgeCgBuilder> {

    public ProtectedEnvironmentEdgeCgBuilder() {
        super("ProtectedEnvironmentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProtectedEnvironmentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProtectedEnvironmentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentEdgeCgBuilder node(Consumer<ProtectedEnvironmentCgBuilder> selection) {
        return $_field("node", new ProtectedEnvironmentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentEdgeCgBuilder node(ProtectedEnvironmentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentEdgeCgBuilder node(Consumer<ProtectedEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProtectedEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProtectedEnvironmentEdgeCgBuilder node(ProtectedEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
