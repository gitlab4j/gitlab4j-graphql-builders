package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceViolationEdgeCgBuilder extends CgTypeBuilder<ComplianceViolationEdgeCgBuilder> {

    public ComplianceViolationEdgeCgBuilder() {
        super("ComplianceViolationEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceViolationEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceViolationEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceViolationEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceViolationEdgeCgBuilder node(Consumer<ComplianceViolationCgBuilder> selection) {
        return $_field("node", new ComplianceViolationCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceViolationEdgeCgBuilder node(ComplianceViolationCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceViolationEdgeCgBuilder node(Consumer<ComplianceViolationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceViolationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceViolationEdgeCgBuilder node(ComplianceViolationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
