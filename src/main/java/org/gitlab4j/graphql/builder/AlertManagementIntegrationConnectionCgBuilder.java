package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AlertManagementIntegration.
 */
public class AlertManagementIntegrationConnectionCgBuilder extends CgTypeBuilder<AlertManagementIntegrationConnectionCgBuilder> {

    public AlertManagementIntegrationConnectionCgBuilder() {
        super("AlertManagementIntegrationConnection");
    }

    /**
     * A list of edges.
     */
    public AlertManagementIntegrationConnectionCgBuilder edges(Consumer<AlertManagementIntegrationEdgeCgBuilder> selection) {
        return $_field("edges", new AlertManagementIntegrationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementIntegrationConnectionCgBuilder edges(AlertManagementIntegrationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementIntegrationConnectionCgBuilder edges(Consumer<AlertManagementIntegrationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AlertManagementIntegrationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AlertManagementIntegrationConnectionCgBuilder edges(AlertManagementIntegrationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementIntegrationConnectionCgBuilder nodes(Consumer<AlertManagementIntegrationCgBuilder> selection) {
        return $_field("nodes", new AlertManagementIntegrationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementIntegrationConnectionCgBuilder nodes(AlertManagementIntegrationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementIntegrationConnectionCgBuilder nodes(Consumer<AlertManagementIntegrationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AlertManagementIntegrationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementIntegrationConnectionCgBuilder nodes(AlertManagementIntegrationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementIntegrationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementIntegrationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementIntegrationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementIntegrationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
