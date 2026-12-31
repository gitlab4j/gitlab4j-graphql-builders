package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for PipelineSecurityReportFinding.
 */
public class PipelineSecurityReportFindingConnectionCgBuilder extends CgTypeBuilder<PipelineSecurityReportFindingConnectionCgBuilder> {

    public PipelineSecurityReportFindingConnectionCgBuilder() {
        super("PipelineSecurityReportFindingConnection");
    }

    /**
     * A list of edges.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder edges(Consumer<PipelineSecurityReportFindingEdgeCgBuilder> selection) {
        return $_field("edges", new PipelineSecurityReportFindingEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder edges(PipelineSecurityReportFindingEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder edges(Consumer<PipelineSecurityReportFindingEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new PipelineSecurityReportFindingEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder edges(PipelineSecurityReportFindingEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder nodes(Consumer<PipelineSecurityReportFindingCgBuilder> selection) {
        return $_field("nodes", new PipelineSecurityReportFindingCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder nodes(PipelineSecurityReportFindingCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder nodes(Consumer<PipelineSecurityReportFindingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new PipelineSecurityReportFindingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder nodes(PipelineSecurityReportFindingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public PipelineSecurityReportFindingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
