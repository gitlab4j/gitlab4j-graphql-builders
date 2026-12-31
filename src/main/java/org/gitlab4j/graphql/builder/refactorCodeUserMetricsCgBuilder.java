package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Refactor Code user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class refactorCodeUserMetricsCgBuilder extends CgTypeBuilder<refactorCodeUserMetricsCgBuilder> {

    public refactorCodeUserMetricsCgBuilder() {
        super("refactorCodeUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public refactorCodeUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("refactorCodeEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Date of the last Refactor Code activity for the user.
     */
    public refactorCodeUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Refactor Code activity for the user.
     */
    public refactorCodeUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `refactor_code` event.
     */
    public refactorCodeUserMetricsCgBuilder refactorCodeEventCount() {
        return $_field("refactorCodeEventCount");
    }

    /**
     * Total count of `refactor_code` event.
     */
    public refactorCodeUserMetricsCgBuilder refactorCodeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("refactorCodeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Refactor Code events for the user.
     */
    public refactorCodeUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Refactor Code events for the user.
     */
    public refactorCodeUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
