package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an assignees widget definition
 */
public class WorkItemWidgetDefinitionAssigneesCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionAssigneesCgBuilder> {

    public WorkItemWidgetDefinitionAssigneesCgBuilder() {
        super("WorkItemWidgetDefinitionAssignees");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder $_addAllFields() {
        $_field("allowsMultipleAssignees");
        $_field("canInviteMembers");
        $_field("type");
        return this;
    }

    /**
     * Indicates whether multiple assignees are allowed.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder allowsMultipleAssignees() {
        return $_field("allowsMultipleAssignees");
    }

    /**
     * Indicates whether multiple assignees are allowed.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder allowsMultipleAssignees(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleAssignees", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the current user can invite members to the work item's parent.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder canInviteMembers() {
        return $_field("canInviteMembers");
    }

    /**
     * Indicates whether the current user can invite members to the work item's parent.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder canInviteMembers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canInviteMembers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionAssigneesCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
