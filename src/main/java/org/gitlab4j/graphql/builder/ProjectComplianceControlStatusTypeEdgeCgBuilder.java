package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ProjectComplianceControlStatusTypeEdgeCgBuilder extends CgTypeBuilder<ProjectComplianceControlStatusTypeEdgeCgBuilder> {

    public ProjectComplianceControlStatusTypeEdgeCgBuilder() {
        super("ProjectComplianceControlStatusTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder node(Consumer<ProjectComplianceControlStatusTypeCgBuilder> selection) {
        return $_field("node", new ProjectComplianceControlStatusTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder node(ProjectComplianceControlStatusTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder node(Consumer<ProjectComplianceControlStatusTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ProjectComplianceControlStatusTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ProjectComplianceControlStatusTypeEdgeCgBuilder node(ProjectComplianceControlStatusTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
