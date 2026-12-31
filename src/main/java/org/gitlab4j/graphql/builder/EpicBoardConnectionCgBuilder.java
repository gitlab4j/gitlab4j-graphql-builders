package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for EpicBoard.
 */
public class EpicBoardConnectionCgBuilder extends CgTypeBuilder<EpicBoardConnectionCgBuilder> {

    public EpicBoardConnectionCgBuilder() {
        super("EpicBoardConnection");
    }

    /**
     * A list of edges.
     */
    public EpicBoardConnectionCgBuilder edges(Consumer<EpicBoardEdgeCgBuilder> selection) {
        return $_field("edges", new EpicBoardEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public EpicBoardConnectionCgBuilder edges(EpicBoardEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public EpicBoardConnectionCgBuilder edges(Consumer<EpicBoardEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new EpicBoardEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public EpicBoardConnectionCgBuilder edges(EpicBoardEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EpicBoardConnectionCgBuilder nodes(Consumer<EpicBoardCgBuilder> selection) {
        return $_field("nodes", new EpicBoardCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public EpicBoardConnectionCgBuilder nodes(EpicBoardCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public EpicBoardConnectionCgBuilder nodes(Consumer<EpicBoardCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new EpicBoardCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public EpicBoardConnectionCgBuilder nodes(EpicBoardCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicBoardConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicBoardConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicBoardConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public EpicBoardConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
