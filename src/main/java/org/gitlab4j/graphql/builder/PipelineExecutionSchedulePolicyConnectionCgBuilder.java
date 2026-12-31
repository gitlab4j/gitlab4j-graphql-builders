package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineExecutionSchedulePolicy.
 */
public class PipelineExecutionSchedulePolicyConnectionCgBuilder extends CgTypeBuilder<PipelineExecutionSchedulePolicyConnectionCgBuilder> {

    public PipelineExecutionSchedulePolicyConnectionCgBuilder() {
        super("PipelineExecutionSchedulePolicyConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder edges(Consumer<PipelineExecutionSchedulePolicyEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineExecutionSchedulePolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder edges(PipelineExecutionSchedulePolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder edges(Consumer<PipelineExecutionSchedulePolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineExecutionSchedulePolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder edges(PipelineExecutionSchedulePolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder nodes(Consumer<PipelineExecutionSchedulePolicyCgBuilder> selection) {
        return $_field("nodes", new PipelineExecutionSchedulePolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder nodes(PipelineExecutionSchedulePolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder nodes(Consumer<PipelineExecutionSchedulePolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineExecutionSchedulePolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder nodes(PipelineExecutionSchedulePolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionSchedulePolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
