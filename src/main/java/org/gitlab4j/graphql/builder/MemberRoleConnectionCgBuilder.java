package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for MemberRole.
 */
public class MemberRoleConnectionCgBuilder extends CgTypeBuilder<MemberRoleConnectionCgBuilder> {

    public MemberRoleConnectionCgBuilder() {
        super("MemberRoleConnection");
    }

    /**
     * A list of edges.
     */
    public MemberRoleConnectionCgBuilder edges(Consumer<MemberRoleEdgeCgBuilder> selection) {
        return $_field("edges", new MemberRoleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public MemberRoleConnectionCgBuilder edges(MemberRoleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public MemberRoleConnectionCgBuilder edges(Consumer<MemberRoleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new MemberRoleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public MemberRoleConnectionCgBuilder edges(MemberRoleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MemberRoleConnectionCgBuilder nodes(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("nodes", new MemberRoleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public MemberRoleConnectionCgBuilder nodes(MemberRoleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public MemberRoleConnectionCgBuilder nodes(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public MemberRoleConnectionCgBuilder nodes(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public MemberRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
