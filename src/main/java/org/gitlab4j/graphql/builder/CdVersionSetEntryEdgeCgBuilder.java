package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdVersionSetEntryEdgeCgBuilder extends CgTypeBuilder<CdVersionSetEntryEdgeCgBuilder> {

    public CdVersionSetEntryEdgeCgBuilder() {
        super("CdVersionSetEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdVersionSetEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdVersionSetEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdVersionSetEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdVersionSetEntryEdgeCgBuilder node(Consumer<CdVersionSetEntryCgBuilder> selection) {
        return $_field("node", new CdVersionSetEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdVersionSetEntryEdgeCgBuilder node(CdVersionSetEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdVersionSetEntryEdgeCgBuilder node(Consumer<CdVersionSetEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdVersionSetEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdVersionSetEntryEdgeCgBuilder node(CdVersionSetEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
