package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the severity widget
 */
public class WorkItemWidgetSeverityCgBuilder extends CgTypeBuilder<WorkItemWidgetSeverityCgBuilder> {

    public WorkItemWidgetSeverityCgBuilder() {
        super("WorkItemWidgetSeverity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetSeverityCgBuilder $_addAllFields() {
        $_field("severity");
        $_field("type");
        return this;
    }

    /**
     * Severity of the work item.
     */
    public WorkItemWidgetSeverityCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the work item.
     */
    public WorkItemWidgetSeverityCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetSeverityCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetSeverityCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
