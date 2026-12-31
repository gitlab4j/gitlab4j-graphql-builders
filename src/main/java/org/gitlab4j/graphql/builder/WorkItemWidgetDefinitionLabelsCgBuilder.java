package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a labels widget definition
 */
public class WorkItemWidgetDefinitionLabelsCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionLabelsCgBuilder> {

    public WorkItemWidgetDefinitionLabelsCgBuilder() {
        super("WorkItemWidgetDefinitionLabels");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionLabelsCgBuilder $_addAllFields() {
        $_field("allowsScopedLabels");
        $_field("type");
        return this;
    }

    /**
     * Indicates whether scoped labels are available.
     */
    public WorkItemWidgetDefinitionLabelsCgBuilder allowsScopedLabels() {
        return $_field("allowsScopedLabels");
    }

    /**
     * Indicates whether scoped labels are available.
     */
    public WorkItemWidgetDefinitionLabelsCgBuilder allowsScopedLabels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsScopedLabels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionLabelsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionLabelsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
