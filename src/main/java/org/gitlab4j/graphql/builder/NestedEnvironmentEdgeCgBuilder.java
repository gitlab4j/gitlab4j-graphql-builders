package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class NestedEnvironmentEdgeCgBuilder extends CgTypeBuilder<NestedEnvironmentEdgeCgBuilder> {

    public NestedEnvironmentEdgeCgBuilder() {
        super("NestedEnvironmentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NestedEnvironmentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public NestedEnvironmentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public NestedEnvironmentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public NestedEnvironmentEdgeCgBuilder node(Consumer<NestedEnvironmentCgBuilder> selection) {
        return $_field("node", new NestedEnvironmentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public NestedEnvironmentEdgeCgBuilder node(NestedEnvironmentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public NestedEnvironmentEdgeCgBuilder node(Consumer<NestedEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new NestedEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public NestedEnvironmentEdgeCgBuilder node(NestedEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
