package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the escalation status widget
 */
public class WorkItemWidgetEscalationStatusCgBuilder extends CgTypeBuilder<WorkItemWidgetEscalationStatusCgBuilder> {

    public WorkItemWidgetEscalationStatusCgBuilder() {
        super("WorkItemWidgetEscalationStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetEscalationStatusCgBuilder $_addAllFields() {
        $_field("escalationStatus");
        $_field("type");
        return this;
    }

    /**
     * Escalation status of the work item.
     */
    public WorkItemWidgetEscalationStatusCgBuilder escalationStatus() {
        return $_field("escalationStatus");
    }

    /**
     * Escalation status of the work item.
     */
    public WorkItemWidgetEscalationStatusCgBuilder escalationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEscalationStatusCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetEscalationStatusCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
