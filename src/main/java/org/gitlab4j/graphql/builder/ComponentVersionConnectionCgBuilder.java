package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ComponentVersion.
 */
public class ComponentVersionConnectionCgBuilder extends CgTypeBuilder<ComponentVersionConnectionCgBuilder> {

    public ComponentVersionConnectionCgBuilder() {
        super("ComponentVersionConnection");
    }

    /**
     * A list of edges.
     */
    public ComponentVersionConnectionCgBuilder edges(Consumer<ComponentVersionEdgeCgBuilder> selection) {
        return $_field("edges", new ComponentVersionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ComponentVersionConnectionCgBuilder edges(ComponentVersionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ComponentVersionConnectionCgBuilder edges(Consumer<ComponentVersionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ComponentVersionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ComponentVersionConnectionCgBuilder edges(ComponentVersionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComponentVersionConnectionCgBuilder nodes(Consumer<ComponentVersionCgBuilder> selection) {
        return $_field("nodes", new ComponentVersionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ComponentVersionConnectionCgBuilder nodes(ComponentVersionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ComponentVersionConnectionCgBuilder nodes(Consumer<ComponentVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ComponentVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ComponentVersionConnectionCgBuilder nodes(ComponentVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComponentVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComponentVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ComponentVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ComponentVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
