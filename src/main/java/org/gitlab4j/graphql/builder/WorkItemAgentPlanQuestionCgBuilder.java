package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a question a workplan flow asked on a work item.
 */
public class WorkItemAgentPlanQuestionCgBuilder extends CgTypeBuilder<WorkItemAgentPlanQuestionCgBuilder> {

    public WorkItemAgentPlanQuestionCgBuilder() {
        super("WorkItemAgentPlanQuestion");
    }

    /**
     * Indicates the thread the question was asked in is resolved. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder answered() {
        return $_field("answered");
    }

    /**
     * Indicates the thread the question was asked in is resolved. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder answered(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("answered", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the thread the question was asked in. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder discussionId() {
        return $_field("discussionId");
    }

    /**
     * Global ID of the thread the question was asked in. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder discussionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the comment that asked the question. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder noteId() {
        return $_field("noteId");
    }

    /**
     * Global ID of the comment that asked the question. Introduced in GitLab 19.5: Status: Experiment.
     */
    public WorkItemAgentPlanQuestionCgBuilder noteId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteId", new CgFieldBuilder.WithoutArgs(), options);
    }
}
