package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComponentVersionEdgeCgBuilder extends CgTypeBuilder<ComponentVersionEdgeCgBuilder> {

    public ComponentVersionEdgeCgBuilder() {
        super("ComponentVersionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComponentVersionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComponentVersionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComponentVersionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComponentVersionEdgeCgBuilder node(Consumer<ComponentVersionCgBuilder> selection) {
        return $_field("node", new ComponentVersionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComponentVersionEdgeCgBuilder node(ComponentVersionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComponentVersionEdgeCgBuilder node(Consumer<ComponentVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComponentVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComponentVersionEdgeCgBuilder node(ComponentVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
