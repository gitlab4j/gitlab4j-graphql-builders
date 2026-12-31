package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class StringEdgeCgBuilder extends CgTypeBuilder<StringEdgeCgBuilder> {

    public StringEdgeCgBuilder() {
        super("StringEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StringEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        $_field("node");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public StringEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public StringEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public StringEdgeCgBuilder node() {
        return $_field("node");
    }

    /**
     * The item at the end of the edge.
     */
    public StringEdgeCgBuilder node(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CgFieldBuilder.WithoutArgs(), options);
    }
}
