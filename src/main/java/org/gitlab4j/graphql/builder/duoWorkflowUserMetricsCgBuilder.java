package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Duo Workflow user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class duoWorkflowUserMetricsCgBuilder extends CgTypeBuilder<duoWorkflowUserMetricsCgBuilder> {

    public duoWorkflowUserMetricsCgBuilder() {
        super("duoWorkflowUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public duoWorkflowUserMetricsCgBuilder $_addAllFields() {
        $_field("duoWorkflowWorkloadCompletedEventCount");
        $_field("lastDuoActivityOn");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `duo_workflow_workload_completed` event.
     */
    public duoWorkflowUserMetricsCgBuilder duoWorkflowWorkloadCompletedEventCount() {
        return $_field("duoWorkflowWorkloadCompletedEventCount");
    }

    /**
     * Total count of `duo_workflow_workload_completed` event.
     */
    public duoWorkflowUserMetricsCgBuilder duoWorkflowWorkloadCompletedEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoWorkflowWorkloadCompletedEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Duo Workflow activity for the user.
     */
    public duoWorkflowUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Duo Workflow activity for the user.
     */
    public duoWorkflowUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all Duo Workflow events for the user.
     */
    public duoWorkflowUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all Duo Workflow events for the user.
     */
    public duoWorkflowUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
