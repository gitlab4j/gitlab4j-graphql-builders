package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for InstanceGoogleCloudLoggingConfigurationType.
 */
public class InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder extends CgTypeBuilder<InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder> {

    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder() {
        super("InstanceGoogleCloudLoggingConfigurationTypeConnection");
    }

    /**
     * A list of edges.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(Consumer<InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder> selection) {
        return $_field("edges", new InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(Consumer<InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder edges(InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(Consumer<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_field("nodes", new InstanceGoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(InstanceGoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(Consumer<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new InstanceGoogleCloudLoggingConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder nodes(InstanceGoogleCloudLoggingConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
