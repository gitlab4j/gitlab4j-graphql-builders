package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GroupSecret.
 */
public class GroupSecretConnectionCgBuilder extends CgTypeBuilder<GroupSecretConnectionCgBuilder> {

    public GroupSecretConnectionCgBuilder() {
        super("GroupSecretConnection");
    }

    /**
     * A list of edges.
     */
    public GroupSecretConnectionCgBuilder edges(Consumer<GroupSecretEdgeCgBuilder> selection) {
        return $_field("edges", new GroupSecretEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GroupSecretConnectionCgBuilder edges(GroupSecretEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GroupSecretConnectionCgBuilder edges(Consumer<GroupSecretEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GroupSecretEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GroupSecretConnectionCgBuilder edges(GroupSecretEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretConnectionCgBuilder nodes(Consumer<GroupSecretCgBuilder> selection) {
        return $_field("nodes", new GroupSecretCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretConnectionCgBuilder nodes(GroupSecretCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretConnectionCgBuilder nodes(Consumer<GroupSecretCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GroupSecretCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupSecretConnectionCgBuilder nodes(GroupSecretCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupSecretConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
