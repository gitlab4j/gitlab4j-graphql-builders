package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Feature Discovery user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class featureDiscoveryUserMetricsCgBuilder extends CgTypeBuilder<featureDiscoveryUserMetricsCgBuilder> {

    public featureDiscoveryUserMetricsCgBuilder() {
        super("featureDiscoveryUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public featureDiscoveryUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("resolveFeatureDiscoverySearchEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Date of the last Feature Discovery activity for the user.
     */
    public featureDiscoveryUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Feature Discovery activity for the user.
     */
    public featureDiscoveryUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `resolve_feature_discovery_search` event.
     */
    public featureDiscoveryUserMetricsCgBuilder resolveFeatureDiscoverySearchEventCount() {
        return $_field("resolveFeatureDiscoverySearchEventCount");
    }

    /**
     * Total count of `resolve_feature_discovery_search` event.
     */
    public featureDiscoveryUserMetricsCgBuilder resolveFeatureDiscoverySearchEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolveFeatureDiscoverySearchEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Feature Discovery events for the user.
     */
    public featureDiscoveryUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Feature Discovery events for the user.
     */
    public featureDiscoveryUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
