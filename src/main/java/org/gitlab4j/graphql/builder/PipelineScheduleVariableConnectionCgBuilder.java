package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineScheduleVariable.
 */
public class PipelineScheduleVariableConnectionCgBuilder extends CgTypeBuilder<PipelineScheduleVariableConnectionCgBuilder> {

    public PipelineScheduleVariableConnectionCgBuilder() {
        super("PipelineScheduleVariableConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineScheduleVariableConnectionCgBuilder edges(Consumer<PipelineScheduleVariableEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineScheduleVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineScheduleVariableConnectionCgBuilder edges(PipelineScheduleVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineScheduleVariableConnectionCgBuilder edges(Consumer<PipelineScheduleVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineScheduleVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineScheduleVariableConnectionCgBuilder edges(PipelineScheduleVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineScheduleVariableConnectionCgBuilder nodes(Consumer<PipelineScheduleVariableCgBuilder> selection) {
        return $_field("nodes", new PipelineScheduleVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineScheduleVariableConnectionCgBuilder nodes(PipelineScheduleVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineScheduleVariableConnectionCgBuilder nodes(Consumer<PipelineScheduleVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineScheduleVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineScheduleVariableConnectionCgBuilder nodes(PipelineScheduleVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineScheduleVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineScheduleVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineScheduleVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineScheduleVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
