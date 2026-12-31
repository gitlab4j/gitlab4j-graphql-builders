package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceFrameworkCoverageDetail.
 */
public class ComplianceFrameworkCoverageDetailConnectionCgBuilder extends CgTypeBuilder<ComplianceFrameworkCoverageDetailConnectionCgBuilder> {

    public ComplianceFrameworkCoverageDetailConnectionCgBuilder() {
        super("ComplianceFrameworkCoverageDetailConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder edges(Consumer<ComplianceFrameworkCoverageDetailEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceFrameworkCoverageDetailEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder edges(ComplianceFrameworkCoverageDetailEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder edges(Consumer<ComplianceFrameworkCoverageDetailEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceFrameworkCoverageDetailEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder edges(ComplianceFrameworkCoverageDetailEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder nodes(Consumer<ComplianceFrameworkCoverageDetailCgBuilder> selection) {
        return $_field("nodes", new ComplianceFrameworkCoverageDetailCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder nodes(ComplianceFrameworkCoverageDetailCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder nodes(Consumer<ComplianceFrameworkCoverageDetailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceFrameworkCoverageDetailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder nodes(ComplianceFrameworkCoverageDetailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceFrameworkCoverageDetailConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
