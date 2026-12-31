package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemWidgetStatusInputCgBuilder extends CgInputBuilder<WorkItemWidgetStatusInputCgBuilder> {

    public WorkItemWidgetStatusInputCgBuilder() {
        super("WorkItemWidgetStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemWidgetStatusInputCgBuilder $_addAllFields() {
        $_field("status");
        $_field("name");
        return this;
    }

    /**
     * Global ID of the status. Mutually exclusive with `name`.
     */
    public WorkItemWidgetStatusInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Global ID of the status. Mutually exclusive with `name`.
     */
    public WorkItemWidgetStatusInputCgBuilder status(Consumer<CgInputFieldBuilder> options) {
        return $_field("status", options);
    }

    /**
     * Name of the status. Resolved case-insensitively against the work item's status lifecycle. Mutually exclusive with `status`.
     */
    public WorkItemWidgetStatusInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the status. Resolved case-insensitively against the work item's status lifecycle. Mutually exclusive with `status`.
     */
    public WorkItemWidgetStatusInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }
}
