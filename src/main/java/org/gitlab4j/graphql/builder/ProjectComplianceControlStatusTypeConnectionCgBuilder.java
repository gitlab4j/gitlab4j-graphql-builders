package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectComplianceControlStatusType.
 */
public class ProjectComplianceControlStatusTypeConnectionCgBuilder extends CgTypeBuilder<ProjectComplianceControlStatusTypeConnectionCgBuilder> {

    public ProjectComplianceControlStatusTypeConnectionCgBuilder() {
        super("ProjectComplianceControlStatusTypeConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder edges(Consumer<ProjectComplianceControlStatusTypeEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectComplianceControlStatusTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder edges(ProjectComplianceControlStatusTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder edges(Consumer<ProjectComplianceControlStatusTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectComplianceControlStatusTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder edges(ProjectComplianceControlStatusTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder nodes(Consumer<ProjectComplianceControlStatusTypeCgBuilder> selection) {
        return $_field("nodes", new ProjectComplianceControlStatusTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder nodes(ProjectComplianceControlStatusTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder nodes(Consumer<ProjectComplianceControlStatusTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectComplianceControlStatusTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder nodes(ProjectComplianceControlStatusTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectComplianceControlStatusTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
