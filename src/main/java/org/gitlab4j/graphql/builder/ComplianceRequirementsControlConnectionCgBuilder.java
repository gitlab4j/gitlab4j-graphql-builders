package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceRequirementsControl.
 */
public class ComplianceRequirementsControlConnectionCgBuilder extends CgTypeBuilder<ComplianceRequirementsControlConnectionCgBuilder> {

    public ComplianceRequirementsControlConnectionCgBuilder() {
        super("ComplianceRequirementsControlConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementsControlConnectionCgBuilder edges(Consumer<ComplianceRequirementsControlEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceRequirementsControlEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementsControlConnectionCgBuilder edges(ComplianceRequirementsControlEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementsControlConnectionCgBuilder edges(Consumer<ComplianceRequirementsControlEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceRequirementsControlEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementsControlConnectionCgBuilder edges(ComplianceRequirementsControlEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementsControlConnectionCgBuilder nodes(Consumer<ComplianceRequirementsControlCgBuilder> selection) {
        return $_field("nodes", new ComplianceRequirementsControlCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementsControlConnectionCgBuilder nodes(ComplianceRequirementsControlCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementsControlConnectionCgBuilder nodes(Consumer<ComplianceRequirementsControlCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceRequirementsControlCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementsControlConnectionCgBuilder nodes(ComplianceRequirementsControlCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementsControlConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementsControlConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementsControlConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementsControlConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
