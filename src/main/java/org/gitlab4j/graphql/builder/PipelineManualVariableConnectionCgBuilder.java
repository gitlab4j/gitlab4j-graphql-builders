package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineManualVariable.
 */
public class PipelineManualVariableConnectionCgBuilder extends CgTypeBuilder<PipelineManualVariableConnectionCgBuilder> {

    public PipelineManualVariableConnectionCgBuilder() {
        super("PipelineManualVariableConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineManualVariableConnectionCgBuilder edges(Consumer<PipelineManualVariableEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineManualVariableEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineManualVariableConnectionCgBuilder edges(PipelineManualVariableEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineManualVariableConnectionCgBuilder edges(Consumer<PipelineManualVariableEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineManualVariableEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineManualVariableConnectionCgBuilder edges(PipelineManualVariableEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineManualVariableConnectionCgBuilder nodes(Consumer<PipelineManualVariableCgBuilder> selection) {
        return $_field("nodes", new PipelineManualVariableCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineManualVariableConnectionCgBuilder nodes(PipelineManualVariableCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineManualVariableConnectionCgBuilder nodes(Consumer<PipelineManualVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineManualVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineManualVariableConnectionCgBuilder nodes(PipelineManualVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineManualVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineManualVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineManualVariableConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineManualVariableConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
