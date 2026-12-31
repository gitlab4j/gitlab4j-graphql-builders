package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ContributionAnalyticsContribution.
 */
public class ContributionAnalyticsContributionConnectionCgBuilder extends CgTypeBuilder<ContributionAnalyticsContributionConnectionCgBuilder> {

    public ContributionAnalyticsContributionConnectionCgBuilder() {
        super("ContributionAnalyticsContributionConnection");
    }

    /**
     * A list of edges.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder edges(Consumer<ContributionAnalyticsContributionEdgeCgBuilder> selection) {
        return $_field("edges", new ContributionAnalyticsContributionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder edges(ContributionAnalyticsContributionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder edges(Consumer<ContributionAnalyticsContributionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ContributionAnalyticsContributionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder edges(ContributionAnalyticsContributionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder nodes(Consumer<ContributionAnalyticsContributionCgBuilder> selection) {
        return $_field("nodes", new ContributionAnalyticsContributionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder nodes(ContributionAnalyticsContributionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder nodes(Consumer<ContributionAnalyticsContributionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ContributionAnalyticsContributionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder nodes(ContributionAnalyticsContributionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ContributionAnalyticsContributionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
