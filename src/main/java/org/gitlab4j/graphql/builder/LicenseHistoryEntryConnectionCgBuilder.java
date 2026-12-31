package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for LicenseHistoryEntry.
 */
public class LicenseHistoryEntryConnectionCgBuilder extends CgTypeBuilder<LicenseHistoryEntryConnectionCgBuilder> {

    public LicenseHistoryEntryConnectionCgBuilder() {
        super("LicenseHistoryEntryConnection");
    }

    /**
     * A list of edges.
     */
    public LicenseHistoryEntryConnectionCgBuilder edges(Consumer<LicenseHistoryEntryEdgeCgBuilder> selection) {
        return $_field("edges", new LicenseHistoryEntryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public LicenseHistoryEntryConnectionCgBuilder edges(LicenseHistoryEntryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public LicenseHistoryEntryConnectionCgBuilder edges(Consumer<LicenseHistoryEntryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new LicenseHistoryEntryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public LicenseHistoryEntryConnectionCgBuilder edges(LicenseHistoryEntryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LicenseHistoryEntryConnectionCgBuilder nodes(Consumer<LicenseHistoryEntryCgBuilder> selection) {
        return $_field("nodes", new LicenseHistoryEntryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public LicenseHistoryEntryConnectionCgBuilder nodes(LicenseHistoryEntryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public LicenseHistoryEntryConnectionCgBuilder nodes(Consumer<LicenseHistoryEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new LicenseHistoryEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LicenseHistoryEntryConnectionCgBuilder nodes(LicenseHistoryEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LicenseHistoryEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LicenseHistoryEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LicenseHistoryEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LicenseHistoryEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
