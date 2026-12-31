package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for ScannedResource.
 */
public class ScannedResourceConnectionCgBuilder extends CgTypeBuilder<ScannedResourceConnectionCgBuilder> {

    public ScannedResourceConnectionCgBuilder() {
        super("ScannedResourceConnection");
    }

    /**
     * A list of edges.
     */
    public ScannedResourceConnectionCgBuilder edges(Consumer<ScannedResourceEdgeCgBuilder> selection) {
        return $_field("edges", new ScannedResourceEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public ScannedResourceConnectionCgBuilder edges(ScannedResourceEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public ScannedResourceConnectionCgBuilder edges(Consumer<ScannedResourceEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new ScannedResourceEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public ScannedResourceConnectionCgBuilder edges(ScannedResourceEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScannedResourceConnectionCgBuilder nodes(Consumer<ScannedResourceCgBuilder> selection) {
        return $_field("nodes", new ScannedResourceCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public ScannedResourceConnectionCgBuilder nodes(ScannedResourceCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public ScannedResourceConnectionCgBuilder nodes(Consumer<ScannedResourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new ScannedResourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public ScannedResourceConnectionCgBuilder nodes(ScannedResourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScannedResourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScannedResourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public ScannedResourceConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public ScannedResourceConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
