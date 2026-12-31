package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Environment.
 */
public class EnvironmentConnectionCgBuilder extends CgTypeBuilder<EnvironmentConnectionCgBuilder> {

    public EnvironmentConnectionCgBuilder() {
        super("EnvironmentConnection");
    }

    /**
     * A list of edges.
     */
    public EnvironmentConnectionCgBuilder edges(Consumer<EnvironmentEdgeCgBuilder> selection) {
        return $_field("edges", new EnvironmentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EnvironmentConnectionCgBuilder edges(EnvironmentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EnvironmentConnectionCgBuilder edges(Consumer<EnvironmentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EnvironmentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EnvironmentConnectionCgBuilder edges(EnvironmentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EnvironmentConnectionCgBuilder nodes(Consumer<EnvironmentCgBuilder> selection) {
        return $_field("nodes", new EnvironmentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EnvironmentConnectionCgBuilder nodes(EnvironmentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EnvironmentConnectionCgBuilder nodes(Consumer<EnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EnvironmentConnectionCgBuilder nodes(EnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
