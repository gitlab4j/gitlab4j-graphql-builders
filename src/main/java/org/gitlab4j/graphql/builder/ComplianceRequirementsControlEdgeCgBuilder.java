package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceRequirementsControlEdgeCgBuilder extends CgTypeBuilder<ComplianceRequirementsControlEdgeCgBuilder> {

    public ComplianceRequirementsControlEdgeCgBuilder() {
        super("ComplianceRequirementsControlEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceRequirementsControlEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceRequirementsControlEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceRequirementsControlEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementsControlEdgeCgBuilder node(Consumer<ComplianceRequirementsControlCgBuilder> selection) {
        return $_field("node", new ComplianceRequirementsControlCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementsControlEdgeCgBuilder node(ComplianceRequirementsControlCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementsControlEdgeCgBuilder node(Consumer<ComplianceRequirementsControlCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceRequirementsControlCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementsControlEdgeCgBuilder node(ComplianceRequirementsControlCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
