package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SastCiConfigurationEntityEdgeCgBuilder extends CgTypeBuilder<SastCiConfigurationEntityEdgeCgBuilder> {

    public SastCiConfigurationEntityEdgeCgBuilder() {
        super("SastCiConfigurationEntityEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationEntityEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationEntityEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationEntityEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationEntityEdgeCgBuilder node(Consumer<SastCiConfigurationEntityCgBuilder> selection) {
        return $_field("node", new SastCiConfigurationEntityCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationEntityEdgeCgBuilder node(SastCiConfigurationEntityCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationEntityEdgeCgBuilder node(Consumer<SastCiConfigurationEntityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SastCiConfigurationEntityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationEntityEdgeCgBuilder node(SastCiConfigurationEntityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
