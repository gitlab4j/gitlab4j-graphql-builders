package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TreeEntryEdgeCgBuilder extends CgTypeBuilder<TreeEntryEdgeCgBuilder> {

    public TreeEntryEdgeCgBuilder() {
        super("TreeEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TreeEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TreeEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TreeEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TreeEntryEdgeCgBuilder node(Consumer<TreeEntryCgBuilder> selection) {
        return $_field("node", new TreeEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TreeEntryEdgeCgBuilder node(TreeEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TreeEntryEdgeCgBuilder node(Consumer<TreeEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TreeEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TreeEntryEdgeCgBuilder node(TreeEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
