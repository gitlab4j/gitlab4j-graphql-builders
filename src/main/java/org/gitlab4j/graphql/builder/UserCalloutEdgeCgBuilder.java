package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UserCalloutEdgeCgBuilder extends CgTypeBuilder<UserCalloutEdgeCgBuilder> {

    public UserCalloutEdgeCgBuilder() {
        super("UserCalloutEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserCalloutEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UserCalloutEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UserCalloutEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserCalloutEdgeCgBuilder node(Consumer<UserCalloutCgBuilder> selection) {
        return $_field("node", new UserCalloutCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserCalloutEdgeCgBuilder node(UserCalloutCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserCalloutEdgeCgBuilder node(Consumer<UserCalloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UserCalloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserCalloutEdgeCgBuilder node(UserCalloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
