package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DesignAtVersionEdgeCgBuilder extends CgTypeBuilder<DesignAtVersionEdgeCgBuilder> {

    public DesignAtVersionEdgeCgBuilder() {
        super("DesignAtVersionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DesignAtVersionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignAtVersionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DesignAtVersionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignAtVersionEdgeCgBuilder node(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_field("node", new DesignAtVersionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignAtVersionEdgeCgBuilder node(DesignAtVersionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignAtVersionEdgeCgBuilder node(Consumer<DesignAtVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DesignAtVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DesignAtVersionEdgeCgBuilder node(DesignAtVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
