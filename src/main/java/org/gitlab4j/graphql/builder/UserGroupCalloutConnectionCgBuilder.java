package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for UserGroupCallout.
 */
public class UserGroupCalloutConnectionCgBuilder extends CgTypeBuilder<UserGroupCalloutConnectionCgBuilder> {

    public UserGroupCalloutConnectionCgBuilder() {
        super("UserGroupCalloutConnection");
    }

    /**
     * A list of edges.
     */
    public UserGroupCalloutConnectionCgBuilder edges(Consumer<UserGroupCalloutEdgeCgBuilder> selection) {
        return $_field("edges", new UserGroupCalloutEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public UserGroupCalloutConnectionCgBuilder edges(UserGroupCalloutEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public UserGroupCalloutConnectionCgBuilder edges(Consumer<UserGroupCalloutEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new UserGroupCalloutEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public UserGroupCalloutConnectionCgBuilder edges(UserGroupCalloutEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserGroupCalloutConnectionCgBuilder nodes(Consumer<UserGroupCalloutCgBuilder> selection) {
        return $_field("nodes", new UserGroupCalloutCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public UserGroupCalloutConnectionCgBuilder nodes(UserGroupCalloutCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public UserGroupCalloutConnectionCgBuilder nodes(Consumer<UserGroupCalloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new UserGroupCalloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserGroupCalloutConnectionCgBuilder nodes(UserGroupCalloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserGroupCalloutConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserGroupCalloutConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserGroupCalloutConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserGroupCalloutConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
