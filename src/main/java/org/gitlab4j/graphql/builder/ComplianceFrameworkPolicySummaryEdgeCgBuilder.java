package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class ComplianceFrameworkPolicySummaryEdgeCgBuilder extends CgTypeBuilder<ComplianceFrameworkPolicySummaryEdgeCgBuilder> {

    public ComplianceFrameworkPolicySummaryEdgeCgBuilder() {
        super("ComplianceFrameworkPolicySummaryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder node(Consumer<ComplianceFrameworkPolicySummaryCgBuilder> selection) {
        return $_field("node", new ComplianceFrameworkPolicySummaryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder node(ComplianceFrameworkPolicySummaryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder node(Consumer<ComplianceFrameworkPolicySummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new ComplianceFrameworkPolicySummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public ComplianceFrameworkPolicySummaryEdgeCgBuilder node(ComplianceFrameworkPolicySummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
