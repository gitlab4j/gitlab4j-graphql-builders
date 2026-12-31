package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineExecutionPolicy.
 */
public class PipelineExecutionPolicyConnectionCgBuilder extends CgTypeBuilder<PipelineExecutionPolicyConnectionCgBuilder> {

    public PipelineExecutionPolicyConnectionCgBuilder() {
        super("PipelineExecutionPolicyConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionPolicyConnectionCgBuilder edges(Consumer<PipelineExecutionPolicyEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineExecutionPolicyEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionPolicyConnectionCgBuilder edges(PipelineExecutionPolicyEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionPolicyConnectionCgBuilder edges(Consumer<PipelineExecutionPolicyEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineExecutionPolicyEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineExecutionPolicyConnectionCgBuilder edges(PipelineExecutionPolicyEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionPolicyConnectionCgBuilder nodes(Consumer<PipelineExecutionPolicyCgBuilder> selection) {
        return $_field("nodes", new PipelineExecutionPolicyCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionPolicyConnectionCgBuilder nodes(PipelineExecutionPolicyCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionPolicyConnectionCgBuilder nodes(Consumer<PipelineExecutionPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineExecutionPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineExecutionPolicyConnectionCgBuilder nodes(PipelineExecutionPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionPolicyConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineExecutionPolicyConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
