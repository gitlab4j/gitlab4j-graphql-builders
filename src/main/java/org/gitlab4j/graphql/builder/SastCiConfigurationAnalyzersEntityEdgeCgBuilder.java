package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SastCiConfigurationAnalyzersEntityEdgeCgBuilder extends CgTypeBuilder<SastCiConfigurationAnalyzersEntityEdgeCgBuilder> {

    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder() {
        super("SastCiConfigurationAnalyzersEntityEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder node(Consumer<SastCiConfigurationAnalyzersEntityCgBuilder> selection) {
        return $_field("node", new SastCiConfigurationAnalyzersEntityCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder node(SastCiConfigurationAnalyzersEntityCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder node(Consumer<SastCiConfigurationAnalyzersEntityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SastCiConfigurationAnalyzersEntityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SastCiConfigurationAnalyzersEntityEdgeCgBuilder node(SastCiConfigurationAnalyzersEntityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
