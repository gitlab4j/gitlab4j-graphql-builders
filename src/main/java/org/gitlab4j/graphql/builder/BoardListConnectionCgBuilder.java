package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for BoardList.
 */
public class BoardListConnectionCgBuilder extends CgTypeBuilder<BoardListConnectionCgBuilder> {

    public BoardListConnectionCgBuilder() {
        super("BoardListConnection");
    }

    /**
     * A list of edges.
     */
    public BoardListConnectionCgBuilder edges(Consumer<BoardListEdgeCgBuilder> selection) {
        return $_field("edges", new BoardListEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public BoardListConnectionCgBuilder edges(BoardListEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public BoardListConnectionCgBuilder edges(Consumer<BoardListEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new BoardListEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public BoardListConnectionCgBuilder edges(BoardListEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BoardListConnectionCgBuilder nodes(Consumer<BoardListCgBuilder> selection) {
        return $_field("nodes", new BoardListCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public BoardListConnectionCgBuilder nodes(BoardListCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public BoardListConnectionCgBuilder nodes(Consumer<BoardListCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new BoardListCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BoardListConnectionCgBuilder nodes(BoardListCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardListConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardListConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardListConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardListConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
