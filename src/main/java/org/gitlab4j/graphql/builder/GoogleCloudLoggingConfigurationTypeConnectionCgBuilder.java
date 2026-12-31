package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GoogleCloudLoggingConfigurationType.
 */
public class GoogleCloudLoggingConfigurationTypeConnectionCgBuilder extends CgTypeBuilder<GoogleCloudLoggingConfigurationTypeConnectionCgBuilder> {

    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder() {
        super("GoogleCloudLoggingConfigurationTypeConnection");
    }

    /**
     * A list of edges.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(Consumer<GoogleCloudLoggingConfigurationTypeEdgeCgBuilder> selection) {
        return $_field("edges", new GoogleCloudLoggingConfigurationTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(GoogleCloudLoggingConfigurationTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(Consumer<GoogleCloudLoggingConfigurationTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GoogleCloudLoggingConfigurationTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(GoogleCloudLoggingConfigurationTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(Consumer<GoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_field("nodes", new GoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(GoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(Consumer<GoogleCloudLoggingConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GoogleCloudLoggingConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(GoogleCloudLoggingConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
