package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetNotificationsUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetNotificationsUpdateInputCgBuilder> {

    public WorkItemWidgetNotificationsUpdateInputCgBuilder() {
        super("WorkItemWidgetNotificationsUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetNotificationsUpdateInputCgBuilder $_addAllFields() {
        $_field("subscribed");
        return this;
    }

    /**
     * Desired state of the subscription.
     */
    public WorkItemWidgetNotificationsUpdateInputCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Desired state of the subscription.
     */
    public WorkItemWidgetNotificationsUpdateInputCgBuilder subscribed(Consumer<CgInputFieldBuilder> options) {
        return $_field("subscribed", options);
    }
}
