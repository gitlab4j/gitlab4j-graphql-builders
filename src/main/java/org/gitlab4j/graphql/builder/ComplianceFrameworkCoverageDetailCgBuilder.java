package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Framework coverage details for a specific compliance framework.
 */
public class ComplianceFrameworkCoverageDetailCgBuilder extends CgTypeBuilder<ComplianceFrameworkCoverageDetailCgBuilder> {

    public ComplianceFrameworkCoverageDetailCgBuilder() {
        super("ComplianceFrameworkCoverageDetail");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder $_addAllFields() {
        $_field("coveredCount");
        $_field("id");
        return this;
    }

    /**
     * Number of projects covered by the framework.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder coveredCount() {
        return $_field("coveredCount");
    }

    /**
     * Number of projects covered by the framework.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder coveredCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coveredCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework associated with the coverage detail.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection);
    }

    /**
     * Compliance framework associated with the coverage detail.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder framework(ComplianceFrameworkCgBuilder selection) {
        return $_field("framework", selection);
    }

    /**
     * Compliance framework associated with the coverage detail.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework associated with the coverage detail.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder framework(ComplianceFrameworkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the framework.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the framework.
     */
    public ComplianceFrameworkCoverageDetailCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
