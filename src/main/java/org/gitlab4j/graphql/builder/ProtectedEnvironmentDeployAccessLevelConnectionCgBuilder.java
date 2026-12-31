package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProtectedEnvironmentDeployAccessLevel.
 */
public class ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder extends CgTypeBuilder<ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder> {

    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder() {
        super("ProtectedEnvironmentDeployAccessLevelConnection");
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder edges(Consumer<ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder> selection) {
        return $_field("edges", new ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder edges(ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder edges(Consumer<ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder edges(ProtectedEnvironmentDeployAccessLevelEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentDeployAccessLevelCgBuilder> selection) {
        return $_field("nodes", new ProtectedEnvironmentDeployAccessLevelCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder nodes(ProtectedEnvironmentDeployAccessLevelCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentDeployAccessLevelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProtectedEnvironmentDeployAccessLevelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder nodes(ProtectedEnvironmentDeployAccessLevelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentDeployAccessLevelConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
