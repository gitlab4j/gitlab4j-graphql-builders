package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiModelSelectionNamespaceFeatureSetting.
 */
public class AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder extends CgTypeBuilder<AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder> {

    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder() {
        super("AiModelSelectionNamespaceFeatureSettingConnection");
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder edges(Consumer<AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder> selection) {
        return $_field("edges", new AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder edges(AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder edges(Consumer<AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder edges(AiModelSelectionNamespaceFeatureSettingEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder nodes(Consumer<AiModelSelectionNamespaceFeatureSettingCgBuilder> selection) {
        return $_field("nodes", new AiModelSelectionNamespaceFeatureSettingCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder nodes(AiModelSelectionNamespaceFeatureSettingCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder nodes(Consumer<AiModelSelectionNamespaceFeatureSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiModelSelectionNamespaceFeatureSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder nodes(AiModelSelectionNamespaceFeatureSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiModelSelectionNamespaceFeatureSettingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
