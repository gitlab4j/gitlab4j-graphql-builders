package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceStandardsAdherence.
 */
public class ComplianceStandardsAdherenceConnectionCgBuilder extends CgTypeBuilder<ComplianceStandardsAdherenceConnectionCgBuilder> {

    public ComplianceStandardsAdherenceConnectionCgBuilder() {
        super("ComplianceStandardsAdherenceConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder edges(Consumer<ComplianceStandardsAdherenceEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceStandardsAdherenceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder edges(ComplianceStandardsAdherenceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder edges(Consumer<ComplianceStandardsAdherenceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceStandardsAdherenceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder edges(ComplianceStandardsAdherenceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder nodes(Consumer<ComplianceStandardsAdherenceCgBuilder> selection) {
        return $_field("nodes", new ComplianceStandardsAdherenceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder nodes(ComplianceStandardsAdherenceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder nodes(Consumer<ComplianceStandardsAdherenceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceStandardsAdherenceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder nodes(ComplianceStandardsAdherenceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceStandardsAdherenceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
