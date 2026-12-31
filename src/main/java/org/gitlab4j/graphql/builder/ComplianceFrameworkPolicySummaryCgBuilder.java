package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A security policy scoped to a compliance framework
 */
public class ComplianceFrameworkPolicySummaryCgBuilder extends CgTypeBuilder<ComplianceFrameworkPolicySummaryCgBuilder> {

    public ComplianceFrameworkPolicySummaryCgBuilder() {
        super("ComplianceFrameworkPolicySummary");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder $_addAllFields() {
        $_field("hasActiveProjects");
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Whether the policy has at least one non-archived assigned project.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder hasActiveProjects() {
        return $_field("hasActiveProjects");
    }

    /**
     * Whether the policy has at least one non-archived assigned project.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder hasActiveProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasActiveProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection);
    }

    /**
     * Source of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder source(SecurityPolicySourceCgBuilder selection) {
        return $_field("source", selection);
    }

    /**
     * Source of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder source(Consumer<SecurityPolicySourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new SecurityPolicySourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder source(SecurityPolicySourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the security policy.
     */
    public ComplianceFrameworkPolicySummaryCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
