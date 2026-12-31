package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiUsageEvent.
 */
public class AiUsageEventConnectionCgBuilder extends CgTypeBuilder<AiUsageEventConnectionCgBuilder> {

    public AiUsageEventConnectionCgBuilder() {
        super("AiUsageEventConnection");
    }

    /**
     * A list of edges.
     */
    public AiUsageEventConnectionCgBuilder edges(Consumer<AiUsageEventEdgeCgBuilder> selection) {
        return $_field("edges", new AiUsageEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiUsageEventConnectionCgBuilder edges(AiUsageEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiUsageEventConnectionCgBuilder edges(Consumer<AiUsageEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiUsageEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiUsageEventConnectionCgBuilder edges(AiUsageEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiUsageEventConnectionCgBuilder nodes(Consumer<AiUsageEventCgBuilder> selection) {
        return $_field("nodes", new AiUsageEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiUsageEventConnectionCgBuilder nodes(AiUsageEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiUsageEventConnectionCgBuilder nodes(Consumer<AiUsageEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiUsageEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiUsageEventConnectionCgBuilder nodes(AiUsageEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUsageEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUsageEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUsageEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiUsageEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
