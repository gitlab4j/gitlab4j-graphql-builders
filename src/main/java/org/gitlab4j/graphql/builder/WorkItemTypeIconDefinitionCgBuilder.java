package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an available icon for work item types.
 */
public class WorkItemTypeIconDefinitionCgBuilder extends CgTypeBuilder<WorkItemTypeIconDefinitionCgBuilder> {

    public WorkItemTypeIconDefinitionCgBuilder() {
        super("WorkItemTypeIconDefinition");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemTypeIconDefinitionCgBuilder $_addAllFields() {
        $_field("label");
        $_field("name");
        return this;
    }

    /**
     * Human-readable screen reader label for the icon.
     */
    public WorkItemTypeIconDefinitionCgBuilder label() {
        return $_field("label");
    }

    /**
     * Human-readable screen reader label for the icon.
     */
    public WorkItemTypeIconDefinitionCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the icon.
     */
    public WorkItemTypeIconDefinitionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the icon.
     */
    public WorkItemTypeIconDefinitionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
