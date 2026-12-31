package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a progress widget
 */
public class WorkItemWidgetProgressCgBuilder extends CgTypeBuilder<WorkItemWidgetProgressCgBuilder> {

    public WorkItemWidgetProgressCgBuilder() {
        super("WorkItemWidgetProgress");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetProgressCgBuilder $_addAllFields() {
        $_field("currentValue");
        $_field("endValue");
        $_field("progress");
        $_field("startValue");
        $_field("type");
        $_field("updatedAt");
        return this;
    }

    /**
     * Current value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder currentValue() {
        return $_field("currentValue");
    }

    /**
     * Current value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder currentValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder endValue() {
        return $_field("endValue");
    }

    /**
     * End value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder endValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Progress of the work item.
     */
    public WorkItemWidgetProgressCgBuilder progress() {
        return $_field("progress");
    }

    /**
     * Progress of the work item.
     */
    public WorkItemWidgetProgressCgBuilder progress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("progress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder startValue() {
        return $_field("startValue");
    }

    /**
     * Start value of the work item.
     */
    public WorkItemWidgetProgressCgBuilder startValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetProgressCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetProgressCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last progress update.
     */
    public WorkItemWidgetProgressCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of last progress update.
     */
    public WorkItemWidgetProgressCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
