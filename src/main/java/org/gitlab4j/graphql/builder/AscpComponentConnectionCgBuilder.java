package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AscpComponent.
 */
public class AscpComponentConnectionCgBuilder extends CgTypeBuilder<AscpComponentConnectionCgBuilder> {

    public AscpComponentConnectionCgBuilder() {
        super("AscpComponentConnection");
    }

    /**
     * A list of edges.
     */
    public AscpComponentConnectionCgBuilder edges(Consumer<AscpComponentEdgeCgBuilder> selection) {
        return $_field("edges", new AscpComponentEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AscpComponentConnectionCgBuilder edges(AscpComponentEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AscpComponentConnectionCgBuilder edges(Consumer<AscpComponentEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AscpComponentEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AscpComponentConnectionCgBuilder edges(AscpComponentEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpComponentConnectionCgBuilder nodes(Consumer<AscpComponentCgBuilder> selection) {
        return $_field("nodes", new AscpComponentCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AscpComponentConnectionCgBuilder nodes(AscpComponentCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AscpComponentConnectionCgBuilder nodes(Consumer<AscpComponentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AscpComponentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AscpComponentConnectionCgBuilder nodes(AscpComponentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpComponentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpComponentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpComponentConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AscpComponentConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
