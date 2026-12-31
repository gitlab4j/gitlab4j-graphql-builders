package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for StandardRole.
 */
public class StandardRoleConnectionCgBuilder extends CgTypeBuilder<StandardRoleConnectionCgBuilder> {

    public StandardRoleConnectionCgBuilder() {
        super("StandardRoleConnection");
    }

    /**
     * A list of edges.
     */
    public StandardRoleConnectionCgBuilder edges(Consumer<StandardRoleEdgeCgBuilder> selection) {
        return $_field("edges", new StandardRoleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public StandardRoleConnectionCgBuilder edges(StandardRoleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public StandardRoleConnectionCgBuilder edges(Consumer<StandardRoleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new StandardRoleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public StandardRoleConnectionCgBuilder edges(StandardRoleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public StandardRoleConnectionCgBuilder nodes(Consumer<StandardRoleCgBuilder> selection) {
        return $_field("nodes", new StandardRoleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public StandardRoleConnectionCgBuilder nodes(StandardRoleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public StandardRoleConnectionCgBuilder nodes(Consumer<StandardRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new StandardRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public StandardRoleConnectionCgBuilder nodes(StandardRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public StandardRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public StandardRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public StandardRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public StandardRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
