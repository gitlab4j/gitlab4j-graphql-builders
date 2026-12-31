package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Fix Code user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class fixCodeUserMetricsCgBuilder extends CgTypeBuilder<fixCodeUserMetricsCgBuilder> {

    public fixCodeUserMetricsCgBuilder() {
        super("fixCodeUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public fixCodeUserMetricsCgBuilder $_addAllFields() {
        $_field("fixCodeEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `fix_code` event.
     */
    public fixCodeUserMetricsCgBuilder fixCodeEventCount() {
        return $_field("fixCodeEventCount");
    }

    /**
     * Total count of `fix_code` event.
     */
    public fixCodeUserMetricsCgBuilder fixCodeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixCodeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Fix Code activity for the user.
     */
    public fixCodeUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Fix Code activity for the user.
     */
    public fixCodeUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Fix Code events for the user.
     */
    public fixCodeUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Fix Code events for the user.
     */
    public fixCodeUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
