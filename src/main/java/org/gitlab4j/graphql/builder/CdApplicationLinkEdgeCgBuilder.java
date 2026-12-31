package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdApplicationLinkEdgeCgBuilder extends CgTypeBuilder<CdApplicationLinkEdgeCgBuilder> {

    public CdApplicationLinkEdgeCgBuilder() {
        super("CdApplicationLinkEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationLinkEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdApplicationLinkEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdApplicationLinkEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationLinkEdgeCgBuilder node(Consumer<CdApplicationLinkCgBuilder> selection) {
        return $_field("node", new CdApplicationLinkCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationLinkEdgeCgBuilder node(CdApplicationLinkCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationLinkEdgeCgBuilder node(Consumer<CdApplicationLinkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdApplicationLinkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdApplicationLinkEdgeCgBuilder node(CdApplicationLinkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
