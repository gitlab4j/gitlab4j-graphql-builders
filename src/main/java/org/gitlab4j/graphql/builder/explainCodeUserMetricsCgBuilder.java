package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Explain Code user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class explainCodeUserMetricsCgBuilder extends CgTypeBuilder<explainCodeUserMetricsCgBuilder> {

    public explainCodeUserMetricsCgBuilder() {
        super("explainCodeUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public explainCodeUserMetricsCgBuilder $_addAllFields() {
        $_field("explainCodeEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `explain_code` event.
     */
    public explainCodeUserMetricsCgBuilder explainCodeEventCount() {
        return $_field("explainCodeEventCount");
    }

    /**
     * Total count of `explain_code` event.
     */
    public explainCodeUserMetricsCgBuilder explainCodeEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("explainCodeEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Explain Code activity for the user.
     */
    public explainCodeUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Explain Code activity for the user.
     */
    public explainCodeUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Explain Code events for the user.
     */
    public explainCodeUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Explain Code events for the user.
     */
    public explainCodeUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
