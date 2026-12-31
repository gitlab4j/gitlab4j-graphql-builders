package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance framework Coverage summary for a group.
 */
public class ComplianceFrameworkCoverageSummaryCgBuilder extends CgTypeBuilder<ComplianceFrameworkCoverageSummaryCgBuilder> {

    public ComplianceFrameworkCoverageSummaryCgBuilder() {
        super("ComplianceFrameworkCoverageSummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkCoverageSummaryCgBuilder $_addAllFields() {
        $_field("coveredCount");
        $_field("totalProjects");
        return this;
    }

    /**
     * Number of projects covered by at least one framework.
     */
    public ComplianceFrameworkCoverageSummaryCgBuilder coveredCount() {
        return $_field("coveredCount");
    }

    /**
     * Number of projects covered by at least one framework.
     */
    public ComplianceFrameworkCoverageSummaryCgBuilder coveredCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coveredCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of projects in the group.
     */
    public ComplianceFrameworkCoverageSummaryCgBuilder totalProjects() {
        return $_field("totalProjects");
    }

    /**
     * Total number of projects in the group.
     */
    public ComplianceFrameworkCoverageSummaryCgBuilder totalProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalProjects", new CgFieldBuilder.WithoutArgs(), options);
    }
}
