package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for EpicList.
 */
public class EpicListConnectionCgBuilder extends CgTypeBuilder<EpicListConnectionCgBuilder> {

    public EpicListConnectionCgBuilder() {
        super("EpicListConnection");
    }

    /**
     * A list of edges.
     */
    public EpicListConnectionCgBuilder edges(Consumer<EpicListEdgeCgBuilder> selection) {
        return $_field("edges", new EpicListEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EpicListConnectionCgBuilder edges(EpicListEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EpicListConnectionCgBuilder edges(Consumer<EpicListEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EpicListEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EpicListConnectionCgBuilder edges(EpicListEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EpicListConnectionCgBuilder nodes(Consumer<EpicListCgBuilder> selection) {
        return $_field("nodes", new EpicListCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EpicListConnectionCgBuilder nodes(EpicListCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EpicListConnectionCgBuilder nodes(Consumer<EpicListCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EpicListCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EpicListConnectionCgBuilder nodes(EpicListCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicListConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicListConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicListConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicListConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
