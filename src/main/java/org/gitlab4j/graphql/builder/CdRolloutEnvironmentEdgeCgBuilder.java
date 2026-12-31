package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CdRolloutEnvironmentEdgeCgBuilder extends CgTypeBuilder<CdRolloutEnvironmentEdgeCgBuilder> {

    public CdRolloutEnvironmentEdgeCgBuilder() {
        super("CdRolloutEnvironmentEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutEnvironmentEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CdRolloutEnvironmentEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CdRolloutEnvironmentEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutEnvironmentEdgeCgBuilder node(Consumer<CdRolloutEnvironmentCgBuilder> selection) {
        return $_field("node", new CdRolloutEnvironmentCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutEnvironmentEdgeCgBuilder node(CdRolloutEnvironmentCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutEnvironmentEdgeCgBuilder node(Consumer<CdRolloutEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CdRolloutEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CdRolloutEnvironmentEdgeCgBuilder node(CdRolloutEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
