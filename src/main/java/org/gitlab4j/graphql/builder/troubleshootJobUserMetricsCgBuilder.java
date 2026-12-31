package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Troubleshoot Job user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class troubleshootJobUserMetricsCgBuilder extends CgTypeBuilder<troubleshootJobUserMetricsCgBuilder> {

    public troubleshootJobUserMetricsCgBuilder() {
        super("troubleshootJobUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public troubleshootJobUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        $_field("troubleshootJobEventCount");
        return this;
    }

    /**
     * Date of the last Troubleshoot Job activity for the user.
     */
    public troubleshootJobUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Troubleshoot Job activity for the user.
     */
    public troubleshootJobUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Troubleshoot Job events for the user.
     */
    public troubleshootJobUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Troubleshoot Job events for the user.
     */
    public troubleshootJobUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `troubleshoot_job` event.
     */
    public troubleshootJobUserMetricsCgBuilder troubleshootJobEventCount() {
        return $_field("troubleshootJobEventCount");
    }

    /**
     * Total count of `troubleshoot_job` event.
     */
    public troubleshootJobUserMetricsCgBuilder troubleshootJobEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshootJobEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
