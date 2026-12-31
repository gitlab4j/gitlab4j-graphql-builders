package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetStatusFilterInputCgBuilder extends CgInputBuilder<WorkItemWidgetStatusFilterInputCgBuilder> {

    public WorkItemWidgetStatusFilterInputCgBuilder() {
        super("WorkItemWidgetStatusFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetStatusFilterInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Global ID of the status.
     */
    public WorkItemWidgetStatusFilterInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the status.
     */
    public WorkItemWidgetStatusFilterInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Name of the status.
     */
    public WorkItemWidgetStatusFilterInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the status.
     */
    public WorkItemWidgetStatusFilterInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }
}
