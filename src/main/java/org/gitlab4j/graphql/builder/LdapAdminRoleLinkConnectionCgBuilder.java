package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for LdapAdminRoleLink.
 */
public class LdapAdminRoleLinkConnectionCgBuilder extends CgTypeBuilder<LdapAdminRoleLinkConnectionCgBuilder> {

    public LdapAdminRoleLinkConnectionCgBuilder() {
        super("LdapAdminRoleLinkConnection");
    }

    /**
     * A list of edges.
     */
    public LdapAdminRoleLinkConnectionCgBuilder edges(Consumer<LdapAdminRoleLinkEdgeCgBuilder> selection) {
        return $_field("edges", new LdapAdminRoleLinkEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public LdapAdminRoleLinkConnectionCgBuilder edges(LdapAdminRoleLinkEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public LdapAdminRoleLinkConnectionCgBuilder edges(Consumer<LdapAdminRoleLinkEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new LdapAdminRoleLinkEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public LdapAdminRoleLinkConnectionCgBuilder edges(LdapAdminRoleLinkEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LdapAdminRoleLinkConnectionCgBuilder nodes(Consumer<LdapAdminRoleLinkCgBuilder> selection) {
        return $_field("nodes", new LdapAdminRoleLinkCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public LdapAdminRoleLinkConnectionCgBuilder nodes(LdapAdminRoleLinkCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public LdapAdminRoleLinkConnectionCgBuilder nodes(Consumer<LdapAdminRoleLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new LdapAdminRoleLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LdapAdminRoleLinkConnectionCgBuilder nodes(LdapAdminRoleLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LdapAdminRoleLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LdapAdminRoleLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LdapAdminRoleLinkConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LdapAdminRoleLinkConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
