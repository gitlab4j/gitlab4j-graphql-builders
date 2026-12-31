package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a generic widget definition
 */
public class WorkItemWidgetDefinitionGenericCgBuilder extends CgTypeBuilder<WorkItemWidgetDefinitionGenericCgBuilder> {

    public WorkItemWidgetDefinitionGenericCgBuilder() {
        super("WorkItemWidgetDefinitionGeneric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDefinitionGenericCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionGenericCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDefinitionGenericCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
