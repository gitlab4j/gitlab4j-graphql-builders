package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AlertManagementHttpIntegration.
 */
public class AlertManagementHttpIntegrationConnectionCgBuilder extends CgTypeBuilder<AlertManagementHttpIntegrationConnectionCgBuilder> {

    public AlertManagementHttpIntegrationConnectionCgBuilder() {
        super("AlertManagementHttpIntegrationConnection");
    }

    /**
     * A list of edges.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder edges(Consumer<AlertManagementHttpIntegrationEdgeCgBuilder> selection) {
        return $_field("edges", new AlertManagementHttpIntegrationEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder edges(AlertManagementHttpIntegrationEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder edges(Consumer<AlertManagementHttpIntegrationEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AlertManagementHttpIntegrationEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder edges(AlertManagementHttpIntegrationEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder nodes(Consumer<AlertManagementHttpIntegrationCgBuilder> selection) {
        return $_field("nodes", new AlertManagementHttpIntegrationCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder nodes(AlertManagementHttpIntegrationCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder nodes(Consumer<AlertManagementHttpIntegrationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AlertManagementHttpIntegrationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder nodes(AlertManagementHttpIntegrationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementHttpIntegrationConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
