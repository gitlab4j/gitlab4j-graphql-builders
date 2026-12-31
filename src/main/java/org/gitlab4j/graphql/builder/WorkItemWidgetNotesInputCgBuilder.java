package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetNotesInputCgBuilder extends CgInputBuilder<WorkItemWidgetNotesInputCgBuilder> {

    public WorkItemWidgetNotesInputCgBuilder() {
        super("WorkItemWidgetNotesInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetNotesInputCgBuilder $_addAllFields() {
        $_field("discussionLocked");
        return this;
    }

    /**
     * Discussion lock attribute for notes widget of the work item.
     */
    public WorkItemWidgetNotesInputCgBuilder discussionLocked() {
        return $_field("discussionLocked");
    }

    /**
     * Discussion lock attribute for notes widget of the work item.
     */
    public WorkItemWidgetNotesInputCgBuilder discussionLocked(Consumer<CgInputFieldBuilder> options) {
        return $_field("discussionLocked", options);
    }
}
