package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an agent plan widget.
 */
public class WorkItemWidgetAgentPlanCgBuilder extends CgTypeBuilder<WorkItemWidgetAgentPlanCgBuilder> {

    public WorkItemWidgetAgentPlanCgBuilder() {
        super("WorkItemWidgetAgentPlan");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetAgentPlanCgBuilder $_addAllFields() {
        $_field("aiPlanningEnabled");
        $_field("content");
        $_field("contentHtml");
        $_field("type");
        return this;
    }

    /**
     * Indicates whether AI planning is enabled for the work item.
     */
    public WorkItemWidgetAgentPlanCgBuilder aiPlanningEnabled() {
        return $_field("aiPlanningEnabled");
    }

    /**
     * Indicates whether AI planning is enabled for the work item.
     */
    public WorkItemWidgetAgentPlanCgBuilder aiPlanningEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiPlanningEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the agent plan. This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetAgentPlanCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the agent plan. This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetAgentPlanCgBuilder content(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("content", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `content`. This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetAgentPlanCgBuilder contentHtml() {
        return $_field("contentHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `content`. This field can only be resolved for one work item in any single request.
     */
    public WorkItemWidgetAgentPlanCgBuilder contentHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contentHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the asynchronous workplan generation flow for the work item. Reflects the most recent `workplan/v1` Duo Agent Platform workflow, if any; creation of that workflow is currently gated by the `duo_workplan_async_flow` feature flag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder generationStatus() {
        return $_field("generationStatus");
    }

    /**
     * Status of the asynchronous workplan generation flow for the work item. Reflects the most recent `workplan/v1` Duo Agent Platform workflow, if any; creation of that workflow is currently gated by the `duo_workplan_async_flow` feature flag. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder generationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of questions asked by workplan flows whose thread is not resolved, across every run on the work item. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder openQuestionsCount() {
        return $_field("openQuestionsCount");
    }

    /**
     * Number of questions asked by workplan flows whose thread is not resolved, across every run on the work item. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder openQuestionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("openQuestionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Questions asked by workplan flows, across every run on the work item, oldest first. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder questions(Consumer<WorkItemAgentPlanQuestionConnectionCgBuilder> selection) {
        return $_field("questions", new WorkItemAgentPlanQuestionConnectionCgBuilder(), selection);
    }

    /**
     * Questions asked by workplan flows, across every run on the work item, oldest first. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder questions(WorkItemAgentPlanQuestionConnectionCgBuilder selection) {
        return $_field("questions", selection);
    }

    /**
     * Questions asked by workplan flows, across every run on the work item, oldest first. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder questions(Consumer<WorkItemAgentPlanQuestionConnectionCgBuilder> selection, Consumer<QuestionsArgs> options) {
        return $_field("questions", new WorkItemAgentPlanQuestionConnectionCgBuilder(), selection, new QuestionsArgs(), options);
    }

    /**
     * Questions asked by workplan flows, across every run on the work item, oldest first. Null when no workplan flow has run on the work item. Only available when the `duo_workplan_async_flow` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder questions(WorkItemAgentPlanQuestionConnectionCgBuilder selection, Consumer<QuestionsArgs> options) {
        return $_field("questions", selection, new QuestionsArgs(), options);
    }

    /**
     * Readiness score of the agent plan (0-100). Null when the score is not yet available. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScore() {
        return $_field("readinessScore");
    }

    /**
     * Readiness score of the agent plan (0-100). Null when the score is not yet available. Only available when the `workplan_score` feature flag is enabled. Introduced in GitLab 19.3: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScore(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readinessScore", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Markdown feedback explaining the readiness score. Null when no feedback is available. Only available when the `workplan_score` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScoreFeedback() {
        return $_field("readinessScoreFeedback");
    }

    /**
     * Markdown feedback explaining the readiness score. Null when no feedback is available. Only available when the `workplan_score` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScoreFeedback(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readinessScoreFeedback", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readiness_score_feedback`. Only available when the `workplan_score` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScoreFeedbackHtml() {
        return $_field("readinessScoreFeedbackHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readiness_score_feedback`. Only available when the `workplan_score` feature flag is enabled. This field can only be resolved for one work item in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetAgentPlanCgBuilder readinessScoreFeedbackHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readinessScoreFeedbackHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAgentPlanCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAgentPlanCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>questions</code>. The required ones are always parameters of the method.
     */
    public static class QuestionsArgs extends CgFieldBuilder<QuestionsArgs> {

        public QuestionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public QuestionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public QuestionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public QuestionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public QuestionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public QuestionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public QuestionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public QuestionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public QuestionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
