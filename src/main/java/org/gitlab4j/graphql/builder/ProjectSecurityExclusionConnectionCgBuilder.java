package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectSecurityExclusion.
 */
public class ProjectSecurityExclusionConnectionCgBuilder extends CgTypeBuilder<ProjectSecurityExclusionConnectionCgBuilder> {

    public ProjectSecurityExclusionConnectionCgBuilder() {
        super("ProjectSecurityExclusionConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectSecurityExclusionConnectionCgBuilder edges(Consumer<ProjectSecurityExclusionEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectSecurityExclusionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecurityExclusionConnectionCgBuilder edges(ProjectSecurityExclusionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecurityExclusionConnectionCgBuilder edges(Consumer<ProjectSecurityExclusionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectSecurityExclusionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectSecurityExclusionConnectionCgBuilder edges(ProjectSecurityExclusionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecurityExclusionConnectionCgBuilder nodes(Consumer<ProjectSecurityExclusionCgBuilder> selection) {
        return $_field("nodes", new ProjectSecurityExclusionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecurityExclusionConnectionCgBuilder nodes(ProjectSecurityExclusionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecurityExclusionConnectionCgBuilder nodes(Consumer<ProjectSecurityExclusionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectSecurityExclusionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecurityExclusionConnectionCgBuilder nodes(ProjectSecurityExclusionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecurityExclusionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecurityExclusionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecurityExclusionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecurityExclusionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
