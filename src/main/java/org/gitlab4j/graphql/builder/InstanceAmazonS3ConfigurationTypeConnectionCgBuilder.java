package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for InstanceAmazonS3ConfigurationType.
 */
public class InstanceAmazonS3ConfigurationTypeConnectionCgBuilder extends CgTypeBuilder<InstanceAmazonS3ConfigurationTypeConnectionCgBuilder> {

    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder() {
        super("InstanceAmazonS3ConfigurationTypeConnection");
    }

    /**
     * A list of edges.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder edges(Consumer<InstanceAmazonS3ConfigurationTypeEdgeCgBuilder> selection) {
        return $_field("edges", new InstanceAmazonS3ConfigurationTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder edges(InstanceAmazonS3ConfigurationTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder edges(Consumer<InstanceAmazonS3ConfigurationTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new InstanceAmazonS3ConfigurationTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder edges(InstanceAmazonS3ConfigurationTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder nodes(Consumer<InstanceAmazonS3ConfigurationTypeCgBuilder> selection) {
        return $_field("nodes", new InstanceAmazonS3ConfigurationTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder nodes(InstanceAmazonS3ConfigurationTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder nodes(Consumer<InstanceAmazonS3ConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new InstanceAmazonS3ConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder nodes(InstanceAmazonS3ConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public InstanceAmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
