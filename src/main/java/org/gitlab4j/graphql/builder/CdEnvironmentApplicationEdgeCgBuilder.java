package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdEnvironmentApplicationEdgeCgBuilder extends CgTypeBuilder<CdEnvironmentApplicationEdgeCgBuilder> {

    public CdEnvironmentApplicationEdgeCgBuilder() {
        super("CdEnvironmentApplicationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdEnvironmentApplicationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdEnvironmentApplicationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdEnvironmentApplicationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentApplicationEdgeCgBuilder node(Consumer<CdEnvironmentApplicationCgBuilder> selection) {
        return $_field("node", new CdEnvironmentApplicationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentApplicationEdgeCgBuilder node(CdEnvironmentApplicationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentApplicationEdgeCgBuilder node(Consumer<CdEnvironmentApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdEnvironmentApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdEnvironmentApplicationEdgeCgBuilder node(CdEnvironmentApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
