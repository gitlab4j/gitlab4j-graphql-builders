package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceFrameworkProjectInputCgBuilder extends CgInputBuilder<ComplianceFrameworkProjectInputCgBuilder> {

    public ComplianceFrameworkProjectInputCgBuilder() {
        super("ComplianceFrameworkProjectInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceFrameworkProjectInputCgBuilder $_addAllFields() {
        $_field("addProjects");
        $_field("removeProjects");
        return this;
    }

    /**
     * IDs of the projects to add to the compliance framework.
     */
    public ComplianceFrameworkProjectInputCgBuilder addProjects() {
        return $_field("addProjects");
    }

    /**
     * IDs of the projects to add to the compliance framework.
     */
    public ComplianceFrameworkProjectInputCgBuilder addProjects(Consumer<CgInputFieldBuilder> options) {
        return $_field("addProjects", options);
    }

    /**
     * IDs of the projects to remove from the compliance framework.
     */
    public ComplianceFrameworkProjectInputCgBuilder removeProjects() {
        return $_field("removeProjects");
    }

    /**
     * IDs of the projects to remove from the compliance framework.
     */
    public ComplianceFrameworkProjectInputCgBuilder removeProjects(Consumer<CgInputFieldBuilder> options) {
        return $_field("removeProjects", options);
    }
}
