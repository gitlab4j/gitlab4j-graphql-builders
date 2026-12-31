package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProjectSecret.
 */
public class ProjectSecretConnectionCgBuilder extends CgTypeBuilder<ProjectSecretConnectionCgBuilder> {

    public ProjectSecretConnectionCgBuilder() {
        super("ProjectSecretConnection");
    }

    /**
     * A list of edges.
     */
    public ProjectSecretConnectionCgBuilder edges(Consumer<ProjectSecretEdgeCgBuilder> selection) {
        return $_field("edges", new ProjectSecretEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretConnectionCgBuilder edges(ProjectSecretEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretConnectionCgBuilder edges(Consumer<ProjectSecretEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProjectSecretEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProjectSecretConnectionCgBuilder edges(ProjectSecretEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretConnectionCgBuilder nodes(Consumer<ProjectSecretCgBuilder> selection) {
        return $_field("nodes", new ProjectSecretCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretConnectionCgBuilder nodes(ProjectSecretCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretConnectionCgBuilder nodes(Consumer<ProjectSecretCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProjectSecretCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProjectSecretConnectionCgBuilder nodes(ProjectSecretCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProjectSecretConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
