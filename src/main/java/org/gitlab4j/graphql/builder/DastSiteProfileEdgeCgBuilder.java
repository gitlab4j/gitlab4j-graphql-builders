package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class DastSiteProfileEdgeCgBuilder extends CgTypeBuilder<DastSiteProfileEdgeCgBuilder> {

    public DastSiteProfileEdgeCgBuilder() {
        super("DastSiteProfileEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DastSiteProfileEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public DastSiteProfileEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public DastSiteProfileEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteProfileEdgeCgBuilder node(Consumer<DastSiteProfileCgBuilder> selection) {
        return $_field("node", new DastSiteProfileCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteProfileEdgeCgBuilder node(DastSiteProfileCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteProfileEdgeCgBuilder node(Consumer<DastSiteProfileCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new DastSiteProfileCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public DastSiteProfileEdgeCgBuilder node(DastSiteProfileCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
