package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ValueStreamStageItems.
 */
public class ValueStreamStageItemsConnectionCgBuilder extends CgTypeBuilder<ValueStreamStageItemsConnectionCgBuilder> {

    public ValueStreamStageItemsConnectionCgBuilder() {
        super("ValueStreamStageItemsConnection");
    }

    /**
     * A list of edges.
     */
    public ValueStreamStageItemsConnectionCgBuilder edges(Consumer<ValueStreamStageItemsEdgeCgBuilder> selection) {
        return $_field("edges", new ValueStreamStageItemsEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ValueStreamStageItemsConnectionCgBuilder edges(ValueStreamStageItemsEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ValueStreamStageItemsConnectionCgBuilder edges(Consumer<ValueStreamStageItemsEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ValueStreamStageItemsEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ValueStreamStageItemsConnectionCgBuilder edges(ValueStreamStageItemsEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ValueStreamStageItemsConnectionCgBuilder nodes(Consumer<ValueStreamStageItemsCgBuilder> selection) {
        return $_field("nodes", new ValueStreamStageItemsCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ValueStreamStageItemsConnectionCgBuilder nodes(ValueStreamStageItemsCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ValueStreamStageItemsConnectionCgBuilder nodes(Consumer<ValueStreamStageItemsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ValueStreamStageItemsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ValueStreamStageItemsConnectionCgBuilder nodes(ValueStreamStageItemsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ValueStreamStageItemsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ValueStreamStageItemsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ValueStreamStageItemsConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ValueStreamStageItemsConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
