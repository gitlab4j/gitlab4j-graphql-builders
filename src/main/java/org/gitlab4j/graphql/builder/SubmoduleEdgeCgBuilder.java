package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SubmoduleEdgeCgBuilder extends CgTypeBuilder<SubmoduleEdgeCgBuilder> {

    public SubmoduleEdgeCgBuilder() {
        super("SubmoduleEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SubmoduleEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SubmoduleEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SubmoduleEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SubmoduleEdgeCgBuilder node(Consumer<SubmoduleCgBuilder> selection) {
        return $_field("node", new SubmoduleCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SubmoduleEdgeCgBuilder node(SubmoduleCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SubmoduleEdgeCgBuilder node(Consumer<SubmoduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SubmoduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SubmoduleEdgeCgBuilder node(SubmoduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
