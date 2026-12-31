package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AdminDuoAvailabilityLockedAncestor.
 */
public class AdminDuoAvailabilityLockedAncestorConnectionCgBuilder extends CgTypeBuilder<AdminDuoAvailabilityLockedAncestorConnectionCgBuilder> {

    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder() {
        super("AdminDuoAvailabilityLockedAncestorConnection");
    }

    /**
     * A list of edges.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder edges(Consumer<AdminDuoAvailabilityLockedAncestorEdgeCgBuilder> selection) {
        return $_field("edges", new AdminDuoAvailabilityLockedAncestorEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder edges(AdminDuoAvailabilityLockedAncestorEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder edges(Consumer<AdminDuoAvailabilityLockedAncestorEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AdminDuoAvailabilityLockedAncestorEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder edges(AdminDuoAvailabilityLockedAncestorEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder nodes(Consumer<AdminDuoAvailabilityLockedAncestorCgBuilder> selection) {
        return $_field("nodes", new AdminDuoAvailabilityLockedAncestorCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder nodes(AdminDuoAvailabilityLockedAncestorCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder nodes(Consumer<AdminDuoAvailabilityLockedAncestorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AdminDuoAvailabilityLockedAncestorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder nodes(AdminDuoAvailabilityLockedAncestorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AdminDuoAvailabilityLockedAncestorConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
