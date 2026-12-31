package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for UserCallout.
 */
public class UserCalloutConnectionCgBuilder extends CgTypeBuilder<UserCalloutConnectionCgBuilder> {

    public UserCalloutConnectionCgBuilder() {
        super("UserCalloutConnection");
    }

    /**
     * A list of edges.
     */
    public UserCalloutConnectionCgBuilder edges(Consumer<UserCalloutEdgeCgBuilder> selection) {
        return $_field("edges", new UserCalloutEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public UserCalloutConnectionCgBuilder edges(UserCalloutEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public UserCalloutConnectionCgBuilder edges(Consumer<UserCalloutEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new UserCalloutEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public UserCalloutConnectionCgBuilder edges(UserCalloutEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserCalloutConnectionCgBuilder nodes(Consumer<UserCalloutCgBuilder> selection) {
        return $_field("nodes", new UserCalloutCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public UserCalloutConnectionCgBuilder nodes(UserCalloutCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public UserCalloutConnectionCgBuilder nodes(Consumer<UserCalloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new UserCalloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UserCalloutConnectionCgBuilder nodes(UserCalloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserCalloutConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserCalloutConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UserCalloutConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UserCalloutConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
