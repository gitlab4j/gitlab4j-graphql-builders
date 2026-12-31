package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the notifications widget
 */
public class WorkItemWidgetNotificationsCgBuilder extends CgTypeBuilder<WorkItemWidgetNotificationsCgBuilder> {

    public WorkItemWidgetNotificationsCgBuilder() {
        super("WorkItemWidgetNotifications");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetNotificationsCgBuilder $_addAllFields() {
        $_field("subscribed");
        $_field("type");
        return this;
    }

    /**
     * Whether the current user is subscribed to notifications on the work item.
     */
    public WorkItemWidgetNotificationsCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Whether the current user is subscribed to notifications on the work item.
     */
    public WorkItemWidgetNotificationsCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetNotificationsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetNotificationsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
