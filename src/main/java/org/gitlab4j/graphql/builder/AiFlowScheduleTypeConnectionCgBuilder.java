package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiFlowScheduleType.
 */
public class AiFlowScheduleTypeConnectionCgBuilder extends CgTypeBuilder<AiFlowScheduleTypeConnectionCgBuilder> {

    public AiFlowScheduleTypeConnectionCgBuilder() {
        super("AiFlowScheduleTypeConnection");
    }

    /**
     * A list of edges.
     */
    public AiFlowScheduleTypeConnectionCgBuilder edges(Consumer<AiFlowScheduleTypeEdgeCgBuilder> selection) {
        return $_field("edges", new AiFlowScheduleTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiFlowScheduleTypeConnectionCgBuilder edges(AiFlowScheduleTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiFlowScheduleTypeConnectionCgBuilder edges(Consumer<AiFlowScheduleTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiFlowScheduleTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiFlowScheduleTypeConnectionCgBuilder edges(AiFlowScheduleTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFlowScheduleTypeConnectionCgBuilder nodes(Consumer<AiFlowScheduleTypeCgBuilder> selection) {
        return $_field("nodes", new AiFlowScheduleTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiFlowScheduleTypeConnectionCgBuilder nodes(AiFlowScheduleTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiFlowScheduleTypeConnectionCgBuilder nodes(Consumer<AiFlowScheduleTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiFlowScheduleTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFlowScheduleTypeConnectionCgBuilder nodes(AiFlowScheduleTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFlowScheduleTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFlowScheduleTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFlowScheduleTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFlowScheduleTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
