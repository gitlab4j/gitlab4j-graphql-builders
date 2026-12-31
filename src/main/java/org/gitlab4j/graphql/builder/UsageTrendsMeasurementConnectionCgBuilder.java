package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for UsageTrendsMeasurement.
 */
public class UsageTrendsMeasurementConnectionCgBuilder extends CgTypeBuilder<UsageTrendsMeasurementConnectionCgBuilder> {

    public UsageTrendsMeasurementConnectionCgBuilder() {
        super("UsageTrendsMeasurementConnection");
    }

    /**
     * A list of edges.
     */
    public UsageTrendsMeasurementConnectionCgBuilder edges(Consumer<UsageTrendsMeasurementEdgeCgBuilder> selection) {
        return $_field("edges", new UsageTrendsMeasurementEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public UsageTrendsMeasurementConnectionCgBuilder edges(UsageTrendsMeasurementEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public UsageTrendsMeasurementConnectionCgBuilder edges(Consumer<UsageTrendsMeasurementEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new UsageTrendsMeasurementEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public UsageTrendsMeasurementConnectionCgBuilder edges(UsageTrendsMeasurementEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UsageTrendsMeasurementConnectionCgBuilder nodes(Consumer<UsageTrendsMeasurementCgBuilder> selection) {
        return $_field("nodes", new UsageTrendsMeasurementCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public UsageTrendsMeasurementConnectionCgBuilder nodes(UsageTrendsMeasurementCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public UsageTrendsMeasurementConnectionCgBuilder nodes(Consumer<UsageTrendsMeasurementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new UsageTrendsMeasurementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public UsageTrendsMeasurementConnectionCgBuilder nodes(UsageTrendsMeasurementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UsageTrendsMeasurementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UsageTrendsMeasurementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public UsageTrendsMeasurementConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public UsageTrendsMeasurementConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
