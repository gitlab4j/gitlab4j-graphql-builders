package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Ai Catalog user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class aiCatalogUserMetricsCgBuilder extends CgTypeBuilder<aiCatalogUserMetricsCgBuilder> {

    public aiCatalogUserMetricsCgBuilder() {
        super("aiCatalogUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public aiCatalogUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("restoreAiCatalogItemEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Date of the last Ai Catalog activity for the user.
     */
    public aiCatalogUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Ai Catalog activity for the user.
     */
    public aiCatalogUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `restore_ai_catalog_item` event.
     */
    public aiCatalogUserMetricsCgBuilder restoreAiCatalogItemEventCount() {
        return $_field("restoreAiCatalogItemEventCount");
    }

    /**
     * Total count of `restore_ai_catalog_item` event.
     */
    public aiCatalogUserMetricsCgBuilder restoreAiCatalogItemEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("restoreAiCatalogItemEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Ai Catalog events for the user.
     */
    public aiCatalogUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Ai Catalog events for the user.
     */
    public aiCatalogUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
