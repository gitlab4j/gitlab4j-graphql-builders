package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectComplianceRequirementStatusEdgeCgBuilder extends CgTypeBuilder<ProjectComplianceRequirementStatusEdgeCgBuilder> {

    public ProjectComplianceRequirementStatusEdgeCgBuilder() {
        super("ProjectComplianceRequirementStatusEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder node(Consumer<ProjectComplianceRequirementStatusCgBuilder> selection) {
        return $_field("node", new ProjectComplianceRequirementStatusCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder node(ProjectComplianceRequirementStatusCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder node(Consumer<ProjectComplianceRequirementStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectComplianceRequirementStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceRequirementStatusEdgeCgBuilder node(ProjectComplianceRequirementStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
