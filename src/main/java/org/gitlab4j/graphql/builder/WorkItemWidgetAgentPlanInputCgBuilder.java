package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetAgentPlanInputCgBuilder extends CgInputBuilder<WorkItemWidgetAgentPlanInputCgBuilder> {

    public WorkItemWidgetAgentPlanInputCgBuilder() {
        super("WorkItemWidgetAgentPlanInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder $_addAllFields() {
        $_field("content");
        $_field("readinessScore");
        $_field("readinessScoreFeedback");
        return this;
    }

    /**
     * Content of the agent plan.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the agent plan.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Readiness score of the agent plan (0-100). Null when the score is not yet available. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder readinessScore() {
        return $_field("readinessScore");
    }

    /**
     * Readiness score of the agent plan (0-100). Null when the score is not yet available. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder readinessScore(Consumer<CgInputFieldBuilder> options) {
        return $_field("readinessScore", options);
    }

    /**
     * Markdown feedback explaining the readiness score. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder readinessScoreFeedback() {
        return $_field("readinessScoreFeedback");
    }

    /**
     * Markdown feedback explaining the readiness score. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanInputCgBuilder readinessScoreFeedback(Consumer<CgInputFieldBuilder> options) {
        return $_field("readinessScoreFeedback", options);
    }
}
