package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiInstanceUsageEvent.
 */
public class AiInstanceUsageEventConnectionCgBuilder extends CgTypeBuilder<AiInstanceUsageEventConnectionCgBuilder> {

    public AiInstanceUsageEventConnectionCgBuilder() {
        super("AiInstanceUsageEventConnection");
    }

    /**
     * A list of edges.
     */
    public AiInstanceUsageEventConnectionCgBuilder edges(Consumer<AiInstanceUsageEventEdgeCgBuilder> selection) {
        return $_field("edges", new AiInstanceUsageEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiInstanceUsageEventConnectionCgBuilder edges(AiInstanceUsageEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiInstanceUsageEventConnectionCgBuilder edges(Consumer<AiInstanceUsageEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiInstanceUsageEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiInstanceUsageEventConnectionCgBuilder edges(AiInstanceUsageEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiInstanceUsageEventConnectionCgBuilder nodes(Consumer<AiInstanceUsageEventCgBuilder> selection) {
        return $_field("nodes", new AiInstanceUsageEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiInstanceUsageEventConnectionCgBuilder nodes(AiInstanceUsageEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiInstanceUsageEventConnectionCgBuilder nodes(Consumer<AiInstanceUsageEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiInstanceUsageEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiInstanceUsageEventConnectionCgBuilder nodes(AiInstanceUsageEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiInstanceUsageEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiInstanceUsageEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiInstanceUsageEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiInstanceUsageEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
