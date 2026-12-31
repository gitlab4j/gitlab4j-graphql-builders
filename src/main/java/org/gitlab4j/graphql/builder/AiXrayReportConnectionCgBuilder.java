package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiXrayReport.
 */
public class AiXrayReportConnectionCgBuilder extends CgTypeBuilder<AiXrayReportConnectionCgBuilder> {

    public AiXrayReportConnectionCgBuilder() {
        super("AiXrayReportConnection");
    }

    /**
     * A list of edges.
     */
    public AiXrayReportConnectionCgBuilder edges(Consumer<AiXrayReportEdgeCgBuilder> selection) {
        return $_field("edges", new AiXrayReportEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiXrayReportConnectionCgBuilder edges(AiXrayReportEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiXrayReportConnectionCgBuilder edges(Consumer<AiXrayReportEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiXrayReportEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiXrayReportConnectionCgBuilder edges(AiXrayReportEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiXrayReportConnectionCgBuilder nodes(Consumer<AiXrayReportCgBuilder> selection) {
        return $_field("nodes", new AiXrayReportCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiXrayReportConnectionCgBuilder nodes(AiXrayReportCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiXrayReportConnectionCgBuilder nodes(Consumer<AiXrayReportCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiXrayReportCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiXrayReportConnectionCgBuilder nodes(AiXrayReportCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiXrayReportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiXrayReportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiXrayReportConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiXrayReportConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
