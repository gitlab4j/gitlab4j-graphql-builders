package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for a candidate option of a work item decision.
 */
public class WorkItemDecisionOptionInputCgBuilder extends CgInputBuilder<WorkItemDecisionOptionInputCgBuilder> {

    public WorkItemDecisionOptionInputCgBuilder() {
        super("WorkItemDecisionOptionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemDecisionOptionInputCgBuilder $_addAllFields() {
        $_field("content");
        $_field("description");
        $_field("recommended");
        return this;
    }

    /**
     * Content of the decision option.
     */
    public WorkItemDecisionOptionInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the decision option.
     */
    public WorkItemDecisionOptionInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Reasoning behind the decision option.
     */
    public WorkItemDecisionOptionInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Reasoning behind the decision option.
     */
    public WorkItemDecisionOptionInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Indicates the option is recommended by GitLab Duo.
     */
    public WorkItemDecisionOptionInputCgBuilder recommended() {
        return $_field("recommended");
    }

    /**
     * Indicates the option is recommended by GitLab Duo.
     */
    public WorkItemDecisionOptionInputCgBuilder recommended(Consumer<CgInputFieldBuilder> options) {
        return $_field("recommended", options);
    }
}
