package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetLabelsCreateInputCgBuilder extends CgInputBuilder<WorkItemWidgetLabelsCreateInputCgBuilder> {

    public WorkItemWidgetLabelsCreateInputCgBuilder() {
        super("WorkItemWidgetLabelsCreateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetLabelsCreateInputCgBuilder $_addAllFields() {
        $_field("labelIds");
        return this;
    }

    /**
     * IDs of labels to be added to the work item.
     */
    public WorkItemWidgetLabelsCreateInputCgBuilder labelIds() {
        return $_field("labelIds");
    }

    /**
     * IDs of labels to be added to the work item.
     */
    public WorkItemWidgetLabelsCreateInputCgBuilder labelIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelIds", options);
    }
}
