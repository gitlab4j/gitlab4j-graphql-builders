package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetMilestoneInputCgBuilder extends CgInputBuilder<WorkItemWidgetMilestoneInputCgBuilder> {

    public WorkItemWidgetMilestoneInputCgBuilder() {
        super("WorkItemWidgetMilestoneInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetMilestoneInputCgBuilder $_addAllFields() {
        $_field("milestoneId");
        return this;
    }

    /**
     * Milestone to assign to the work item.
     */
    public WorkItemWidgetMilestoneInputCgBuilder milestoneId() {
        return $_field("milestoneId");
    }

    /**
     * Milestone to assign to the work item.
     */
    public WorkItemWidgetMilestoneInputCgBuilder milestoneId(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneId", options);
    }
}
