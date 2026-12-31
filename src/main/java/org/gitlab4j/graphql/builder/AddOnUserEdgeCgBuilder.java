package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AddOnUserEdgeCgBuilder extends CgTypeBuilder<AddOnUserEdgeCgBuilder> {

    public AddOnUserEdgeCgBuilder() {
        super("AddOnUserEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AddOnUserEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AddOnUserEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AddOnUserEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AddOnUserEdgeCgBuilder node(Consumer<AddOnUserCgBuilder> selection) {
        return $_field("node", new AddOnUserCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AddOnUserEdgeCgBuilder node(AddOnUserCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AddOnUserEdgeCgBuilder node(Consumer<AddOnUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AddOnUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AddOnUserEdgeCgBuilder node(AddOnUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
