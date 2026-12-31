package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AlertManagementAlert.
 */
public class AlertManagementAlertConnectionCgBuilder extends CgTypeBuilder<AlertManagementAlertConnectionCgBuilder> {

    public AlertManagementAlertConnectionCgBuilder() {
        super("AlertManagementAlertConnection");
    }

    /**
     * A list of edges.
     */
    public AlertManagementAlertConnectionCgBuilder edges(Consumer<AlertManagementAlertEdgeCgBuilder> selection) {
        return $_field("edges", new AlertManagementAlertEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementAlertConnectionCgBuilder edges(AlertManagementAlertEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AlertManagementAlertConnectionCgBuilder edges(Consumer<AlertManagementAlertEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AlertManagementAlertEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AlertManagementAlertConnectionCgBuilder edges(AlertManagementAlertEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementAlertConnectionCgBuilder nodes(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("nodes", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementAlertConnectionCgBuilder nodes(AlertManagementAlertCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementAlertConnectionCgBuilder nodes(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AlertManagementAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AlertManagementAlertConnectionCgBuilder nodes(AlertManagementAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementAlertConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementAlertConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementAlertConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AlertManagementAlertConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
