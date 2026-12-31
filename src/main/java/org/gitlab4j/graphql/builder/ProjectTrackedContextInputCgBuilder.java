package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Input for specifying a project tracked context
 */
public class ProjectTrackedContextInputCgBuilder extends CgInputBuilder<ProjectTrackedContextInputCgBuilder> {

    public ProjectTrackedContextInputCgBuilder() {
        super("ProjectTrackedContextInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ProjectTrackedContextInputCgBuilder $_addAllFields() {
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Name of the tracked context.
     */
    public ProjectTrackedContextInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the tracked context.
     */
    public ProjectTrackedContextInputCgBuilder name(Consumer<CgInputFieldBuilder> options) {
        return $_field("name", options);
    }

    /**
     * Type of the tracked context.
     */
    public ProjectTrackedContextInputCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the tracked context.
     */
    public ProjectTrackedContextInputCgBuilder type(Consumer<CgInputFieldBuilder> options) {
        return $_field("type", options);
    }
}
