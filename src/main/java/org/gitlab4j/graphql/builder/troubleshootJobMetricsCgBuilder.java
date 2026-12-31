package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class troubleshootJobMetricsCgBuilder extends CgTypeBuilder<troubleshootJobMetricsCgBuilder> {

    public troubleshootJobMetricsCgBuilder() {
        super("troubleshootJobMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public troubleshootJobMetricsCgBuilder $_addAllFields() {
        $_field("troubleshootJobEventCount");
        return this;
    }

    /**
     * Total count of `troubleshoot_job` event.
     */
    public troubleshootJobMetricsCgBuilder troubleshootJobEventCount() {
        return $_field("troubleshootJobEventCount");
    }

    /**
     * Total count of `troubleshoot_job` event.
     */
    public troubleshootJobMetricsCgBuilder troubleshootJobEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("troubleshootJobEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
