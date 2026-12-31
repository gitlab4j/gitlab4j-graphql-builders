package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectComplianceViolation.
 */
public class ProjectComplianceViolationConnectionCgBuilder extends CgTypeBuilder<ProjectComplianceViolationConnectionCgBuilder> {

    public ProjectComplianceViolationConnectionCgBuilder() {
        super("ProjectComplianceViolationConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceViolationConnectionCgBuilder edges(Consumer<ProjectComplianceViolationEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectComplianceViolationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceViolationConnectionCgBuilder edges(ProjectComplianceViolationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceViolationConnectionCgBuilder edges(Consumer<ProjectComplianceViolationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectComplianceViolationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceViolationConnectionCgBuilder edges(ProjectComplianceViolationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceViolationConnectionCgBuilder nodes(Consumer<ProjectComplianceViolationCgBuilder> selection) {
        return $_field("nodes", new ProjectComplianceViolationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceViolationConnectionCgBuilder nodes(ProjectComplianceViolationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceViolationConnectionCgBuilder nodes(Consumer<ProjectComplianceViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectComplianceViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceViolationConnectionCgBuilder nodes(ProjectComplianceViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceViolationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceViolationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceViolationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceViolationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
