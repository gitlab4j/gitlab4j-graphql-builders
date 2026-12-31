package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComplianceRequirement.
 */
public class ComplianceRequirementConnectionCgBuilder extends CgTypeBuilder<ComplianceRequirementConnectionCgBuilder> {

    public ComplianceRequirementConnectionCgBuilder() {
        super("ComplianceRequirementConnection");
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementConnectionCgBuilder edges(Consumer<ComplianceRequirementEdgeCgBuilder> selection) {
        return $_field("edges", new ComplianceRequirementEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementConnectionCgBuilder edges(ComplianceRequirementEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementConnectionCgBuilder edges(Consumer<ComplianceRequirementEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComplianceRequirementEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComplianceRequirementConnectionCgBuilder edges(ComplianceRequirementEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementConnectionCgBuilder nodes(Consumer<ComplianceRequirementCgBuilder> selection) {
        return $_field("nodes", new ComplianceRequirementCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementConnectionCgBuilder nodes(ComplianceRequirementCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementConnectionCgBuilder nodes(Consumer<ComplianceRequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComplianceRequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComplianceRequirementConnectionCgBuilder nodes(ComplianceRequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComplianceRequirementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
