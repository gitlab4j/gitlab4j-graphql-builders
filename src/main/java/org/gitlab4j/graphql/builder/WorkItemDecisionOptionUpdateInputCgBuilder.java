package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes to update on an existing option of a work item decision.
 */
public class WorkItemDecisionOptionUpdateInputCgBuilder extends CgInputBuilder<WorkItemDecisionOptionUpdateInputCgBuilder> {

    public WorkItemDecisionOptionUpdateInputCgBuilder() {
        super("WorkItemDecisionOptionUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("content");
        $_field("description");
        $_field("selected");
        return this;
    }

    /**
     * Global ID of the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Content of the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder content() {
        return $_field("content");
    }

    /**
     * Content of the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder content(Consumer<CgInputFieldBuilder> options) {
        return $_field("content", options);
    }

    /**
     * Reasoning behind the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Reasoning behind the decision option.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Indicates the option is selected. Can only be updated on resolved decisions.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder selected() {
        return $_field("selected");
    }

    /**
     * Indicates the option is selected. Can only be updated on resolved decisions.
     */
    public WorkItemDecisionOptionUpdateInputCgBuilder selected(Consumer<CgInputFieldBuilder> options) {
        return $_field("selected", options);
    }
}
