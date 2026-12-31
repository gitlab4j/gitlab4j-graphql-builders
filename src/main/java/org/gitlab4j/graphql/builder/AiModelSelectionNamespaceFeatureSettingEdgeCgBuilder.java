package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder extends CgTypeBuilder<AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder> {

    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder() {
        super("AiModelSelectionNamespaceFeatureSettingEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder node(Consumer<AiModelSelectionNamespaceFeatureSettingCgBuilder> selection) {
        return $_field("node", new AiModelSelectionNamespaceFeatureSettingCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder node(AiModelSelectionNamespaceFeatureSettingCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder node(Consumer<AiModelSelectionNamespaceFeatureSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AiModelSelectionNamespaceFeatureSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder node(AiModelSelectionNamespaceFeatureSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
