package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AmazonS3ConfigurationType.
 */
public class AmazonS3ConfigurationTypeConnectionCgBuilder extends CgTypeBuilder<AmazonS3ConfigurationTypeConnectionCgBuilder> {

    public AmazonS3ConfigurationTypeConnectionCgBuilder() {
        super("AmazonS3ConfigurationTypeConnection");
    }

    /**
     * A list of edges.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder edges(Consumer<AmazonS3ConfigurationTypeEdgeCgBuilder> selection) {
        return $_field("edges", new AmazonS3ConfigurationTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder edges(AmazonS3ConfigurationTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder edges(Consumer<AmazonS3ConfigurationTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AmazonS3ConfigurationTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder edges(AmazonS3ConfigurationTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder nodes(Consumer<AmazonS3ConfigurationTypeCgBuilder> selection) {
        return $_field("nodes", new AmazonS3ConfigurationTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder nodes(AmazonS3ConfigurationTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder nodes(Consumer<AmazonS3ConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AmazonS3ConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder nodes(AmazonS3ConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AmazonS3ConfigurationTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
