package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance framework requiring attention.
 */
public class ComplianceFrameworksNeedingAttentionCgBuilder extends CgTypeBuilder<ComplianceFrameworksNeedingAttentionCgBuilder> {

    public ComplianceFrameworksNeedingAttentionCgBuilder() {
        super("ComplianceFrameworksNeedingAttention");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder $_addAllFields() {
        $_field("id");
        $_field("projectsCount");
        $_field("requirementsCount");
        return this;
    }

    /**
     * Compliance framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection);
    }

    /**
     * Compliance framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder framework(ComplianceFrameworkCgBuilder selection) {
        return $_field("framework", selection);
    }

    /**
     * Compliance framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder framework(Consumer<ComplianceFrameworkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", new ComplianceFrameworkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder framework(ComplianceFrameworkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("framework", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the framework needing attention.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of projects with the framework applied.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder projectsCount() {
        return $_field("projectsCount");
    }

    /**
     * Number of projects with the framework applied.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder projectsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of requirements in the framework.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsCount() {
        return $_field("requirementsCount");
    }

    /**
     * Number of requirements in the framework.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirements without controls.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsWithoutControls(Consumer<ComplianceRequirementCgBuilder> selection) {
        return $_field("requirementsWithoutControls", new ComplianceRequirementCgBuilder(), selection);
    }

    /**
     * Requirements without controls.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsWithoutControls(ComplianceRequirementCgBuilder selection) {
        return $_field("requirementsWithoutControls", selection);
    }

    /**
     * Requirements without controls.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsWithoutControls(Consumer<ComplianceRequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementsWithoutControls", new ComplianceRequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirements without controls.
     */
    public ComplianceFrameworksNeedingAttentionCgBuilder requirementsWithoutControls(ComplianceRequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementsWithoutControls", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
