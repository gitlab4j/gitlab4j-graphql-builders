package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TreeEntry.
 */
public class TreeEntryConnectionCgBuilder extends CgTypeBuilder<TreeEntryConnectionCgBuilder> {

    public TreeEntryConnectionCgBuilder() {
        super("TreeEntryConnection");
    }

    /**
     * A list of edges.
     */
    public TreeEntryConnectionCgBuilder edges(Consumer<TreeEntryEdgeCgBuilder> selection) {
        return $_field("edges", new TreeEntryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TreeEntryConnectionCgBuilder edges(TreeEntryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TreeEntryConnectionCgBuilder edges(Consumer<TreeEntryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TreeEntryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TreeEntryConnectionCgBuilder edges(TreeEntryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TreeEntryConnectionCgBuilder nodes(Consumer<TreeEntryCgBuilder> selection) {
        return $_field("nodes", new TreeEntryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TreeEntryConnectionCgBuilder nodes(TreeEntryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TreeEntryConnectionCgBuilder nodes(Consumer<TreeEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TreeEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TreeEntryConnectionCgBuilder nodes(TreeEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TreeEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TreeEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TreeEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TreeEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
