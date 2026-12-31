package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdServiceEnvironmentHealthEdgeCgBuilder extends CgTypeBuilder<CdServiceEnvironmentHealthEdgeCgBuilder> {

    public CdServiceEnvironmentHealthEdgeCgBuilder() {
        super("CdServiceEnvironmentHealthEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder node(Consumer<CdServiceEnvironmentHealthCgBuilder> selection) {
        return $_field("node", new CdServiceEnvironmentHealthCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder node(CdServiceEnvironmentHealthCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder node(Consumer<CdServiceEnvironmentHealthCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdServiceEnvironmentHealthCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdServiceEnvironmentHealthEdgeCgBuilder node(CdServiceEnvironmentHealthCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
