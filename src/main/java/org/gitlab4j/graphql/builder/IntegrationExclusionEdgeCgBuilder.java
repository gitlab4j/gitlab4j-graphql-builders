package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class IntegrationExclusionEdgeCgBuilder extends CgTypeBuilder<IntegrationExclusionEdgeCgBuilder> {

    public IntegrationExclusionEdgeCgBuilder() {
        super("IntegrationExclusionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IntegrationExclusionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public IntegrationExclusionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public IntegrationExclusionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IntegrationExclusionEdgeCgBuilder node(Consumer<IntegrationExclusionCgBuilder> selection) {
        return $_field("node", new IntegrationExclusionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IntegrationExclusionEdgeCgBuilder node(IntegrationExclusionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public IntegrationExclusionEdgeCgBuilder node(Consumer<IntegrationExclusionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new IntegrationExclusionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public IntegrationExclusionEdgeCgBuilder node(IntegrationExclusionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
