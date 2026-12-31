package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DesignVersion.
 */
public class DesignVersionConnectionCgBuilder extends CgTypeBuilder<DesignVersionConnectionCgBuilder> {

    public DesignVersionConnectionCgBuilder() {
        super("DesignVersionConnection");
    }

    /**
     * A list of edges.
     */
    public DesignVersionConnectionCgBuilder edges(Consumer<DesignVersionEdgeCgBuilder> selection) {
        return $_field("edges", new DesignVersionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DesignVersionConnectionCgBuilder edges(DesignVersionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DesignVersionConnectionCgBuilder edges(Consumer<DesignVersionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DesignVersionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DesignVersionConnectionCgBuilder edges(DesignVersionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DesignVersionConnectionCgBuilder nodes(Consumer<DesignVersionCgBuilder> selection) {
        return $_field("nodes", new DesignVersionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DesignVersionConnectionCgBuilder nodes(DesignVersionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DesignVersionConnectionCgBuilder nodes(Consumer<DesignVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DesignVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DesignVersionConnectionCgBuilder nodes(DesignVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
