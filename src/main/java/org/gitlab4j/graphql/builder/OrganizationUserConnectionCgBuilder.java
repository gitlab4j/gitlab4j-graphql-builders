package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for OrganizationUser.
 */
public class OrganizationUserConnectionCgBuilder extends CgTypeBuilder<OrganizationUserConnectionCgBuilder> {

    public OrganizationUserConnectionCgBuilder() {
        super("OrganizationUserConnection");
    }

    /**
     * A list of edges.
     */
    public OrganizationUserConnectionCgBuilder edges(Consumer<OrganizationUserEdgeCgBuilder> selection) {
        return $_field("edges", new OrganizationUserEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public OrganizationUserConnectionCgBuilder edges(OrganizationUserEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public OrganizationUserConnectionCgBuilder edges(Consumer<OrganizationUserEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new OrganizationUserEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public OrganizationUserConnectionCgBuilder edges(OrganizationUserEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrganizationUserConnectionCgBuilder nodes(Consumer<OrganizationUserCgBuilder> selection) {
        return $_field("nodes", new OrganizationUserCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public OrganizationUserConnectionCgBuilder nodes(OrganizationUserCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public OrganizationUserConnectionCgBuilder nodes(Consumer<OrganizationUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new OrganizationUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public OrganizationUserConnectionCgBuilder nodes(OrganizationUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrganizationUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrganizationUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public OrganizationUserConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public OrganizationUserConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
