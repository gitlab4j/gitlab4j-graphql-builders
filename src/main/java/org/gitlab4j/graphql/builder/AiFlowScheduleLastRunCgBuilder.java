package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Details of the most recent execution attempt of a flow schedule.
 */
public class AiFlowScheduleLastRunCgBuilder extends CgTypeBuilder<AiFlowScheduleLastRunCgBuilder> {

    public AiFlowScheduleLastRunCgBuilder() {
        super("AiFlowScheduleLastRun");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowScheduleLastRunCgBuilder $_addAllFields() {
        $_field("error");
        $_field("ranAt");
        $_field("status");
        return this;
    }

    /**
     * Error message from the most recent failed execution.
     */
    public AiFlowScheduleLastRunCgBuilder error() {
        return $_field("error");
    }

    /**
     * Error message from the most recent failed execution.
     */
    public AiFlowScheduleLastRunCgBuilder error(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("error", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the most recent execution attempt.
     */
    public AiFlowScheduleLastRunCgBuilder ranAt() {
        return $_field("ranAt");
    }

    /**
     * Timestamp of the most recent execution attempt.
     */
    public AiFlowScheduleLastRunCgBuilder ranAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ranAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the most recent execution attempt.
     */
    public AiFlowScheduleLastRunCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the most recent execution attempt.
     */
    public AiFlowScheduleLastRunCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
