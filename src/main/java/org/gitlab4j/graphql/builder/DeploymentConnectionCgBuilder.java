package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Deployment.
 */
public class DeploymentConnectionCgBuilder extends CgTypeBuilder<DeploymentConnectionCgBuilder> {

    public DeploymentConnectionCgBuilder() {
        super("DeploymentConnection");
    }

    /**
     * A list of edges.
     */
    public DeploymentConnectionCgBuilder edges(Consumer<DeploymentEdgeCgBuilder> selection) {
        return $_field("edges", new DeploymentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DeploymentConnectionCgBuilder edges(DeploymentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DeploymentConnectionCgBuilder edges(Consumer<DeploymentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DeploymentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DeploymentConnectionCgBuilder edges(DeploymentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DeploymentConnectionCgBuilder nodes(Consumer<DeploymentCgBuilder> selection) {
        return $_field("nodes", new DeploymentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DeploymentConnectionCgBuilder nodes(DeploymentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DeploymentConnectionCgBuilder nodes(Consumer<DeploymentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DeploymentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DeploymentConnectionCgBuilder nodes(DeploymentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DeploymentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
