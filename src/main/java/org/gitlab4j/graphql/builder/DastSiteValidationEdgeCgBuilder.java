package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DastSiteValidationEdgeCgBuilder extends CgTypeBuilder<DastSiteValidationEdgeCgBuilder> {

    public DastSiteValidationEdgeCgBuilder() {
        super("DastSiteValidationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteValidationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DastSiteValidationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DastSiteValidationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteValidationEdgeCgBuilder node(Consumer<DastSiteValidationCgBuilder> selection) {
        return $_field("node", new DastSiteValidationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteValidationEdgeCgBuilder node(DastSiteValidationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteValidationEdgeCgBuilder node(Consumer<DastSiteValidationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DastSiteValidationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteValidationEdgeCgBuilder node(DastSiteValidationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
