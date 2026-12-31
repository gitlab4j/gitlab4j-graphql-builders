package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for LinkedWorkItemType.
 */
public class LinkedWorkItemTypeConnectionCgBuilder extends CgTypeBuilder<LinkedWorkItemTypeConnectionCgBuilder> {

    public LinkedWorkItemTypeConnectionCgBuilder() {
        super("LinkedWorkItemTypeConnection");
    }

    /**
     * A list of edges.
     */
    public LinkedWorkItemTypeConnectionCgBuilder edges(Consumer<LinkedWorkItemTypeEdgeCgBuilder> selection) {
        return $_field("edges", new LinkedWorkItemTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public LinkedWorkItemTypeConnectionCgBuilder edges(LinkedWorkItemTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public LinkedWorkItemTypeConnectionCgBuilder edges(Consumer<LinkedWorkItemTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new LinkedWorkItemTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public LinkedWorkItemTypeConnectionCgBuilder edges(LinkedWorkItemTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LinkedWorkItemTypeConnectionCgBuilder nodes(Consumer<LinkedWorkItemTypeCgBuilder> selection) {
        return $_field("nodes", new LinkedWorkItemTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public LinkedWorkItemTypeConnectionCgBuilder nodes(LinkedWorkItemTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public LinkedWorkItemTypeConnectionCgBuilder nodes(Consumer<LinkedWorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new LinkedWorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public LinkedWorkItemTypeConnectionCgBuilder nodes(LinkedWorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LinkedWorkItemTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LinkedWorkItemTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public LinkedWorkItemTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public LinkedWorkItemTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
