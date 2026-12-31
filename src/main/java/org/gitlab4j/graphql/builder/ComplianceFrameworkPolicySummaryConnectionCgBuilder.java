package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceFrameworkPolicySummary.
 */
public class ComplianceFrameworkPolicySummaryConnectionCgBuilder extends CgTypeBuilder<ComplianceFrameworkPolicySummaryConnectionCgBuilder> {

    public ComplianceFrameworkPolicySummaryConnectionCgBuilder() {
        super("ComplianceFrameworkPolicySummaryConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder edges(Consumer<ComplianceFrameworkPolicySummaryEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceFrameworkPolicySummaryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder edges(ComplianceFrameworkPolicySummaryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder edges(Consumer<ComplianceFrameworkPolicySummaryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceFrameworkPolicySummaryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder edges(ComplianceFrameworkPolicySummaryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder nodes(Consumer<ComplianceFrameworkPolicySummaryCgBuilder> selection) {
        return $_field("nodes", new ComplianceFrameworkPolicySummaryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder nodes(ComplianceFrameworkPolicySummaryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder nodes(Consumer<ComplianceFrameworkPolicySummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceFrameworkPolicySummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder nodes(ComplianceFrameworkPolicySummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkPolicySummaryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
