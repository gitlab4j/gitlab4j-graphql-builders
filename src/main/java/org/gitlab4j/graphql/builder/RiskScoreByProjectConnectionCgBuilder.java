package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for RiskScoreByProject.
 */
public class RiskScoreByProjectConnectionCgBuilder extends CgTypeBuilder<RiskScoreByProjectConnectionCgBuilder> {

    public RiskScoreByProjectConnectionCgBuilder() {
        super("RiskScoreByProjectConnection");
    }

    /**
     * A list of edges.
     */
    public RiskScoreByProjectConnectionCgBuilder edges(Consumer<RiskScoreByProjectEdgeCgBuilder> selection) {
        return $_field("edges", new RiskScoreByProjectEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public RiskScoreByProjectConnectionCgBuilder edges(RiskScoreByProjectEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public RiskScoreByProjectConnectionCgBuilder edges(Consumer<RiskScoreByProjectEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new RiskScoreByProjectEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public RiskScoreByProjectConnectionCgBuilder edges(RiskScoreByProjectEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RiskScoreByProjectConnectionCgBuilder nodes(Consumer<RiskScoreByProjectCgBuilder> selection) {
        return $_field("nodes", new RiskScoreByProjectCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public RiskScoreByProjectConnectionCgBuilder nodes(RiskScoreByProjectCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public RiskScoreByProjectConnectionCgBuilder nodes(Consumer<RiskScoreByProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new RiskScoreByProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public RiskScoreByProjectConnectionCgBuilder nodes(RiskScoreByProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RiskScoreByProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RiskScoreByProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public RiskScoreByProjectConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public RiskScoreByProjectConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
