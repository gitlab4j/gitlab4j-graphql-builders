package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AiFeatureSetting.
 */
public class AiFeatureSettingConnectionCgBuilder extends CgTypeBuilder<AiFeatureSettingConnectionCgBuilder> {

    public AiFeatureSettingConnectionCgBuilder() {
        super("AiFeatureSettingConnection");
    }

    /**
     * A list of edges.
     */
    public AiFeatureSettingConnectionCgBuilder edges(Consumer<AiFeatureSettingEdgeCgBuilder> selection) {
        return $_field("edges", new AiFeatureSettingEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AiFeatureSettingConnectionCgBuilder edges(AiFeatureSettingEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AiFeatureSettingConnectionCgBuilder edges(Consumer<AiFeatureSettingEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AiFeatureSettingEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AiFeatureSettingConnectionCgBuilder edges(AiFeatureSettingEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFeatureSettingConnectionCgBuilder nodes(Consumer<AiFeatureSettingCgBuilder> selection) {
        return $_field("nodes", new AiFeatureSettingCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AiFeatureSettingConnectionCgBuilder nodes(AiFeatureSettingCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AiFeatureSettingConnectionCgBuilder nodes(Consumer<AiFeatureSettingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AiFeatureSettingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AiFeatureSettingConnectionCgBuilder nodes(AiFeatureSettingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFeatureSettingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFeatureSettingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFeatureSettingConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AiFeatureSettingConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
