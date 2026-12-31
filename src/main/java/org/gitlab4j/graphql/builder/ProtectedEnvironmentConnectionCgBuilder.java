package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ProtectedEnvironment.
 */
public class ProtectedEnvironmentConnectionCgBuilder extends CgTypeBuilder<ProtectedEnvironmentConnectionCgBuilder> {

    public ProtectedEnvironmentConnectionCgBuilder() {
        super("ProtectedEnvironmentConnection");
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentConnectionCgBuilder edges(Consumer<ProtectedEnvironmentEdgeCgBuilder> selection) {
        return $_field("edges", new ProtectedEnvironmentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentConnectionCgBuilder edges(ProtectedEnvironmentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentConnectionCgBuilder edges(Consumer<ProtectedEnvironmentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ProtectedEnvironmentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ProtectedEnvironmentConnectionCgBuilder edges(ProtectedEnvironmentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentCgBuilder> selection) {
        return $_field("nodes", new ProtectedEnvironmentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentConnectionCgBuilder nodes(ProtectedEnvironmentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentConnectionCgBuilder nodes(Consumer<ProtectedEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ProtectedEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ProtectedEnvironmentConnectionCgBuilder nodes(ProtectedEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ProtectedEnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
