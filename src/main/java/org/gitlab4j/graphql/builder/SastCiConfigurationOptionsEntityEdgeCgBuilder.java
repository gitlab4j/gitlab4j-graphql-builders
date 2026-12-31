package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SastCiConfigurationOptionsEntityEdgeCgBuilder extends CgTypeBuilder<SastCiConfigurationOptionsEntityEdgeCgBuilder> {

    public SastCiConfigurationOptionsEntityEdgeCgBuilder() {
        super("SastCiConfigurationOptionsEntityEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder node(Consumer<SastCiConfigurationOptionsEntityCgBuilder> selection) {
        return $_field("node", new SastCiConfigurationOptionsEntityCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder node(SastCiConfigurationOptionsEntityCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder node(Consumer<SastCiConfigurationOptionsEntityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SastCiConfigurationOptionsEntityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationOptionsEntityEdgeCgBuilder node(SastCiConfigurationOptionsEntityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
