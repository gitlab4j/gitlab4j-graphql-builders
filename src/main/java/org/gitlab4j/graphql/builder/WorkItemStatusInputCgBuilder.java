package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class WorkItemStatusInputCgBuilder extends CgInputBuilder<WorkItemStatusInputCgBuilder> {

    public WorkItemStatusInputCgBuilder() {
        super("WorkItemStatusInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public WorkItemStatusInputCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("color");
        $_field("description");
        $_field("category");
        return this;
    }

    /**
     * ID of the status. If not provided, a new status will be created.
     */
    public WorkItemStatusInputCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the status. If not provided, a new status will be created.
     */
    public WorkItemStatusInputCgBuilder id(Consumer<CgInputFieldBuilder> options) {
        return $_field("id", options);
    }

    /**
     * Name of the status.
     */
    public WorkItemStatusInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the status.
     */
    public WorkItemStatusInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Color of the status.
     */
    public WorkItemStatusInputCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the status.
     */
    public WorkItemStatusInputCgBuilder color(Consumer<CgInputFieldBuilder> options) {
        return $_field("color", options);
    }

    /**
     * Description of the status.
     */
    public WorkItemStatusInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the status.
     */
    public WorkItemStatusInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Category of the status.
     */
    public WorkItemStatusInputCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of the status.
     */
    public WorkItemStatusInputCgBuilder category(Consumer<CgInputFieldBuilder> options) {
        return $_field("category", options);
    }
}
