package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for UserAddOnAssignment.
 */
public class UserAddOnAssignmentConnectionCgBuilder extends CgTypeBuilder<UserAddOnAssignmentConnectionCgBuilder> {

    public UserAddOnAssignmentConnectionCgBuilder() {
        super("UserAddOnAssignmentConnection");
    }

    /**
     * A list of edges.
     */
    public UserAddOnAssignmentConnectionCgBuilder edges(Consumer<UserAddOnAssignmentEdgeCgBuilder> selection) {
        return $_field("edges", new UserAddOnAssignmentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public UserAddOnAssignmentConnectionCgBuilder edges(UserAddOnAssignmentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public UserAddOnAssignmentConnectionCgBuilder edges(Consumer<UserAddOnAssignmentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new UserAddOnAssignmentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public UserAddOnAssignmentConnectionCgBuilder edges(UserAddOnAssignmentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserAddOnAssignmentConnectionCgBuilder nodes(Consumer<UserAddOnAssignmentCgBuilder> selection) {
        return $_field("nodes", new UserAddOnAssignmentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public UserAddOnAssignmentConnectionCgBuilder nodes(UserAddOnAssignmentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public UserAddOnAssignmentConnectionCgBuilder nodes(Consumer<UserAddOnAssignmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new UserAddOnAssignmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserAddOnAssignmentConnectionCgBuilder nodes(UserAddOnAssignmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserAddOnAssignmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserAddOnAssignmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserAddOnAssignmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserAddOnAssignmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
