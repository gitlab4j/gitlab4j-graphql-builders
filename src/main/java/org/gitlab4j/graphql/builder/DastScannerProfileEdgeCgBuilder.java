package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DastScannerProfileEdgeCgBuilder extends CgTypeBuilder<DastScannerProfileEdgeCgBuilder> {

    public DastScannerProfileEdgeCgBuilder() {
        super("DastScannerProfileEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastScannerProfileEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DastScannerProfileEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DastScannerProfileEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastScannerProfileEdgeCgBuilder node(Consumer<DastScannerProfileCgBuilder> selection) {
        return $_field("node", new DastScannerProfileCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastScannerProfileEdgeCgBuilder node(DastScannerProfileCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastScannerProfileEdgeCgBuilder node(Consumer<DastScannerProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DastScannerProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastScannerProfileEdgeCgBuilder node(DastScannerProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
