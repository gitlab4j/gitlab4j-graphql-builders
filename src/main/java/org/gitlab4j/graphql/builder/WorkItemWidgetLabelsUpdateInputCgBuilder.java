package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetLabelsUpdateInputCgBuilder extends CgInputBuilder<WorkItemWidgetLabelsUpdateInputCgBuilder> {

    public WorkItemWidgetLabelsUpdateInputCgBuilder() {
        super("WorkItemWidgetLabelsUpdateInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetLabelsUpdateInputCgBuilder $_addAllFields() {
        $_field("addLabelIds");
        $_field("removeLabelIds");
        return this;
    }

    /**
     * Global IDs of labels to be added to the work item.
     */
    public WorkItemWidgetLabelsUpdateInputCgBuilder addLabelIds() {
        return $_field("addLabelIds");
    }

    /**
     * Global IDs of labels to be added to the work item.
     */
    public WorkItemWidgetLabelsUpdateInputCgBuilder addLabelIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("addLabelIds", options);
    }

    /**
     * Global IDs of labels to be removed from the work item.
     */
    public WorkItemWidgetLabelsUpdateInputCgBuilder removeLabelIds() {
        return $_field("removeLabelIds");
    }

    /**
     * Global IDs of labels to be removed from the work item.
     */
    public WorkItemWidgetLabelsUpdateInputCgBuilder removeLabelIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("removeLabelIds", options);
    }
}
