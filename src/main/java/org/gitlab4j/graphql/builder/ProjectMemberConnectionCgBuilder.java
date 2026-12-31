package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectMember.
 */
public class ProjectMemberConnectionCgBuilder extends CgTypeBuilder<ProjectMemberConnectionCgBuilder> {

    public ProjectMemberConnectionCgBuilder() {
        super("ProjectMemberConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectMemberConnectionCgBuilder edges(Consumer<ProjectMemberEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectMemberEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectMemberConnectionCgBuilder edges(ProjectMemberEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectMemberConnectionCgBuilder edges(Consumer<ProjectMemberEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectMemberEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectMemberConnectionCgBuilder edges(ProjectMemberEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectMemberConnectionCgBuilder nodes(Consumer<ProjectMemberCgBuilder> selection) {
        return $_field("nodes", new ProjectMemberCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectMemberConnectionCgBuilder nodes(ProjectMemberCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectMemberConnectionCgBuilder nodes(Consumer<ProjectMemberCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectMemberCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectMemberConnectionCgBuilder nodes(ProjectMemberCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectMemberConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectMemberConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectMemberConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectMemberConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
