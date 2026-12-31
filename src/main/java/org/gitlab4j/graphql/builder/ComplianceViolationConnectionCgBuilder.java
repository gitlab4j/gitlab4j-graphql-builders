package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceViolation.
 */
public class ComplianceViolationConnectionCgBuilder extends CgTypeBuilder<ComplianceViolationConnectionCgBuilder> {

    public ComplianceViolationConnectionCgBuilder() {
        super("ComplianceViolationConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceViolationConnectionCgBuilder edges(Consumer<ComplianceViolationEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceViolationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceViolationConnectionCgBuilder edges(ComplianceViolationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceViolationConnectionCgBuilder edges(Consumer<ComplianceViolationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceViolationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceViolationConnectionCgBuilder edges(ComplianceViolationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceViolationConnectionCgBuilder nodes(Consumer<ComplianceViolationCgBuilder> selection) {
        return $_field("nodes", new ComplianceViolationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceViolationConnectionCgBuilder nodes(ComplianceViolationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceViolationConnectionCgBuilder nodes(Consumer<ComplianceViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceViolationConnectionCgBuilder nodes(ComplianceViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceViolationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceViolationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceViolationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceViolationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
