package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a color widget
 */
public class WorkItemWidgetColorCgBuilder extends CgTypeBuilder<WorkItemWidgetColorCgBuilder> {

    public WorkItemWidgetColorCgBuilder() {
        super("WorkItemWidgetColor");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetColorCgBuilder $_addAllFields() {
        $_field("color");
        $_field("textColor");
        $_field("type");
        return this;
    }

    /**
     * Color of the Work Item.
     */
    public WorkItemWidgetColorCgBuilder color() {
        return $_field("color");
    }

    /**
     * Color of the Work Item.
     */
    public WorkItemWidgetColorCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text color generated for the Work Item.
     */
    public WorkItemWidgetColorCgBuilder textColor() {
        return $_field("textColor");
    }

    /**
     * Text color generated for the Work Item.
     */
    public WorkItemWidgetColorCgBuilder textColor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("textColor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetColorCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetColorCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
