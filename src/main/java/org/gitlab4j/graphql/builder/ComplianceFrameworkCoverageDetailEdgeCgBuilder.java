package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceFrameworkCoverageDetailEdgeCgBuilder extends CgTypeBuilder<ComplianceFrameworkCoverageDetailEdgeCgBuilder> {

    public ComplianceFrameworkCoverageDetailEdgeCgBuilder() {
        super("ComplianceFrameworkCoverageDetailEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder node(Consumer<ComplianceFrameworkCoverageDetailCgBuilder> selection) {
        return $_field("node", new ComplianceFrameworkCoverageDetailCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder node(ComplianceFrameworkCoverageDetailCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder node(Consumer<ComplianceFrameworkCoverageDetailCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceFrameworkCoverageDetailCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkCoverageDetailEdgeCgBuilder node(ComplianceFrameworkCoverageDetailCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
