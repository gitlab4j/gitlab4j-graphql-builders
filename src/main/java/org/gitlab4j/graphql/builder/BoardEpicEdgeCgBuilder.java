package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class BoardEpicEdgeCgBuilder extends CgTypeBuilder<BoardEpicEdgeCgBuilder> {

    public BoardEpicEdgeCgBuilder() {
        super("BoardEpicEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public BoardEpicEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public BoardEpicEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public BoardEpicEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BoardEpicEdgeCgBuilder node(Consumer<BoardEpicCgBuilder> selection) {
        return $_field("node", new BoardEpicCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BoardEpicEdgeCgBuilder node(BoardEpicCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public BoardEpicEdgeCgBuilder node(Consumer<BoardEpicCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new BoardEpicCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public BoardEpicEdgeCgBuilder node(BoardEpicCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
