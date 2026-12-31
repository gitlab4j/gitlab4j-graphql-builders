package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AdminMemberRole.
 */
public class AdminMemberRoleConnectionCgBuilder extends CgTypeBuilder<AdminMemberRoleConnectionCgBuilder> {

    public AdminMemberRoleConnectionCgBuilder() {
        super("AdminMemberRoleConnection");
    }

    /**
     * A list of edges.
     */
    public AdminMemberRoleConnectionCgBuilder edges(Consumer<AdminMemberRoleEdgeCgBuilder> selection) {
        return $_field("edges", new AdminMemberRoleEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AdminMemberRoleConnectionCgBuilder edges(AdminMemberRoleEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AdminMemberRoleConnectionCgBuilder edges(Consumer<AdminMemberRoleEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AdminMemberRoleEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AdminMemberRoleConnectionCgBuilder edges(AdminMemberRoleEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AdminMemberRoleConnectionCgBuilder nodes(Consumer<AdminMemberRoleCgBuilder> selection) {
        return $_field("nodes", new AdminMemberRoleCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AdminMemberRoleConnectionCgBuilder nodes(AdminMemberRoleCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AdminMemberRoleConnectionCgBuilder nodes(Consumer<AdminMemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AdminMemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AdminMemberRoleConnectionCgBuilder nodes(AdminMemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminMemberRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminMemberRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminMemberRoleConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminMemberRoleConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
