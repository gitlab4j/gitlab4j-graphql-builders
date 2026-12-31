package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceRequirementEdgeCgBuilder extends CgTypeBuilder<ComplianceRequirementEdgeCgBuilder> {

    public ComplianceRequirementEdgeCgBuilder() {
        super("ComplianceRequirementEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceRequirementEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceRequirementEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceRequirementEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementEdgeCgBuilder node(Consumer<ComplianceRequirementCgBuilder> selection) {
        return $_field("node", new ComplianceRequirementCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementEdgeCgBuilder node(ComplianceRequirementCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementEdgeCgBuilder node(Consumer<ComplianceRequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceRequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceRequirementEdgeCgBuilder node(ComplianceRequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
