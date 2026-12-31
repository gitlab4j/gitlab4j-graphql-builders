package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for NestedEnvironment.
 */
public class NestedEnvironmentConnectionCgBuilder extends CgTypeBuilder<NestedEnvironmentConnectionCgBuilder> {

    public NestedEnvironmentConnectionCgBuilder() {
        super("NestedEnvironmentConnection");
    }

    /**
     * A list of edges.
     */
    public NestedEnvironmentConnectionCgBuilder edges(Consumer<NestedEnvironmentEdgeCgBuilder> selection) {
        return $_field("edges", new NestedEnvironmentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public NestedEnvironmentConnectionCgBuilder edges(NestedEnvironmentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public NestedEnvironmentConnectionCgBuilder edges(Consumer<NestedEnvironmentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new NestedEnvironmentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public NestedEnvironmentConnectionCgBuilder edges(NestedEnvironmentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NestedEnvironmentConnectionCgBuilder nodes(Consumer<NestedEnvironmentCgBuilder> selection) {
        return $_field("nodes", new NestedEnvironmentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public NestedEnvironmentConnectionCgBuilder nodes(NestedEnvironmentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public NestedEnvironmentConnectionCgBuilder nodes(Consumer<NestedEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new NestedEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public NestedEnvironmentConnectionCgBuilder nodes(NestedEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NestedEnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NestedEnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public NestedEnvironmentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public NestedEnvironmentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
