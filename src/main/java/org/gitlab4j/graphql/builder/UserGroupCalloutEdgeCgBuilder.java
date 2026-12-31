package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UserGroupCalloutEdgeCgBuilder extends CgTypeBuilder<UserGroupCalloutEdgeCgBuilder> {

    public UserGroupCalloutEdgeCgBuilder() {
        super("UserGroupCalloutEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserGroupCalloutEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UserGroupCalloutEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UserGroupCalloutEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserGroupCalloutEdgeCgBuilder node(Consumer<UserGroupCalloutCgBuilder> selection) {
        return $_field("node", new UserGroupCalloutCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserGroupCalloutEdgeCgBuilder node(UserGroupCalloutCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserGroupCalloutEdgeCgBuilder node(Consumer<UserGroupCalloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UserGroupCalloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserGroupCalloutEdgeCgBuilder node(UserGroupCalloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
