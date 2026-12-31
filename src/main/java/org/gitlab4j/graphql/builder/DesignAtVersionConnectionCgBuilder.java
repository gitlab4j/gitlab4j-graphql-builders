package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for DesignAtVersion.
 */
public class DesignAtVersionConnectionCgBuilder extends CgTypeBuilder<DesignAtVersionConnectionCgBuilder> {

    public DesignAtVersionConnectionCgBuilder() {
        super("DesignAtVersionConnection");
    }

    /**
     * A list of edges.
     */
    public DesignAtVersionConnectionCgBuilder edges(Consumer<DesignAtVersionEdgeCgBuilder> selection) {
        return $_field("edges", new DesignAtVersionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public DesignAtVersionConnectionCgBuilder edges(DesignAtVersionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public DesignAtVersionConnectionCgBuilder edges(Consumer<DesignAtVersionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new DesignAtVersionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public DesignAtVersionConnectionCgBuilder edges(DesignAtVersionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DesignAtVersionConnectionCgBuilder nodes(Consumer<DesignAtVersionCgBuilder> selection) {
        return $_field("nodes", new DesignAtVersionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public DesignAtVersionConnectionCgBuilder nodes(DesignAtVersionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public DesignAtVersionConnectionCgBuilder nodes(Consumer<DesignAtVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new DesignAtVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public DesignAtVersionConnectionCgBuilder nodes(DesignAtVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignAtVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignAtVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignAtVersionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public DesignAtVersionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
