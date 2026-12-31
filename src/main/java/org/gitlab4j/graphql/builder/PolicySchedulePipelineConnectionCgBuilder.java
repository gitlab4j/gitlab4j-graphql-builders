package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PolicySchedulePipeline.
 */
public class PolicySchedulePipelineConnectionCgBuilder extends CgTypeBuilder<PolicySchedulePipelineConnectionCgBuilder> {

    public PolicySchedulePipelineConnectionCgBuilder() {
        super("PolicySchedulePipelineConnection");
    }

    /**
     * A list of edges.
     */
    public PolicySchedulePipelineConnectionCgBuilder edges(Consumer<PolicySchedulePipelineEdgeCgBuilder> selection) {
        return $_field("edges", new PolicySchedulePipelineEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PolicySchedulePipelineConnectionCgBuilder edges(PolicySchedulePipelineEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PolicySchedulePipelineConnectionCgBuilder edges(Consumer<PolicySchedulePipelineEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PolicySchedulePipelineEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PolicySchedulePipelineConnectionCgBuilder edges(PolicySchedulePipelineEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PolicySchedulePipelineConnectionCgBuilder nodes(Consumer<PolicySchedulePipelineCgBuilder> selection) {
        return $_field("nodes", new PolicySchedulePipelineCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PolicySchedulePipelineConnectionCgBuilder nodes(PolicySchedulePipelineCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PolicySchedulePipelineConnectionCgBuilder nodes(Consumer<PolicySchedulePipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PolicySchedulePipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PolicySchedulePipelineConnectionCgBuilder nodes(PolicySchedulePipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicySchedulePipelineConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicySchedulePipelineConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicySchedulePipelineConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PolicySchedulePipelineConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
