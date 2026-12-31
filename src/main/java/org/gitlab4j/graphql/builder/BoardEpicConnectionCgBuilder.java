package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for BoardEpic.
 */
public class BoardEpicConnectionCgBuilder extends CgTypeBuilder<BoardEpicConnectionCgBuilder> {

    public BoardEpicConnectionCgBuilder() {
        super("BoardEpicConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardEpicConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public BoardEpicConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Total count of collection. Returns limit + 1 for counts greater than the limit.
     */
    public BoardEpicConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public BoardEpicConnectionCgBuilder edges(Consumer<BoardEpicEdgeCgBuilder> selection) {
        return $_field("edges", new BoardEpicEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public BoardEpicConnectionCgBuilder edges(BoardEpicEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public BoardEpicConnectionCgBuilder edges(Consumer<BoardEpicEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new BoardEpicEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public BoardEpicConnectionCgBuilder edges(BoardEpicEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BoardEpicConnectionCgBuilder nodes(Consumer<BoardEpicCgBuilder> selection) {
        return $_field("nodes", new BoardEpicCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public BoardEpicConnectionCgBuilder nodes(BoardEpicCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public BoardEpicConnectionCgBuilder nodes(Consumer<BoardEpicCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new BoardEpicCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public BoardEpicConnectionCgBuilder nodes(BoardEpicCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardEpicConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardEpicConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardEpicConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public BoardEpicConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit applied to the count query, returns limit + 1. When not provided, returns the exact count.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
