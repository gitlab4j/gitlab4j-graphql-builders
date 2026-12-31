package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UserAddOnAssignmentEdgeCgBuilder extends CgTypeBuilder<UserAddOnAssignmentEdgeCgBuilder> {

    public UserAddOnAssignmentEdgeCgBuilder() {
        super("UserAddOnAssignmentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserAddOnAssignmentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UserAddOnAssignmentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UserAddOnAssignmentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserAddOnAssignmentEdgeCgBuilder node(Consumer<UserAddOnAssignmentCgBuilder> selection) {
        return $_field("node", new UserAddOnAssignmentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserAddOnAssignmentEdgeCgBuilder node(UserAddOnAssignmentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UserAddOnAssignmentEdgeCgBuilder node(Consumer<UserAddOnAssignmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UserAddOnAssignmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UserAddOnAssignmentEdgeCgBuilder node(UserAddOnAssignmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
