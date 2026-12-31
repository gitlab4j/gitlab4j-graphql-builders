package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Write Tests user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class writeTestsUserMetricsCgBuilder extends CgTypeBuilder<writeTestsUserMetricsCgBuilder> {

    public writeTestsUserMetricsCgBuilder() {
        super("writeTestsUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public writeTestsUserMetricsCgBuilder $_addAllFields() {
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        $_field("writeTestsEventCount");
        return this;
    }

    /**
     * Date of the last Write Tests activity for the user.
     */
    public writeTestsUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Write Tests activity for the user.
     */
    public writeTestsUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Write Tests events for the user.
     */
    public writeTestsUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Write Tests events for the user.
     */
    public writeTestsUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `write_tests` event.
     */
    public writeTestsUserMetricsCgBuilder writeTestsEventCount() {
        return $_field("writeTestsEventCount");
    }

    /**
     * Total count of `write_tests` event.
     */
    public writeTestsUserMetricsCgBuilder writeTestsEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("writeTestsEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
