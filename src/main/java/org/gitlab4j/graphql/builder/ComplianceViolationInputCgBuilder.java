package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceViolationInputCgBuilder extends CgInputBuilder<ComplianceViolationInputCgBuilder> {

    public ComplianceViolationInputCgBuilder() {
        super("ComplianceViolationInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceViolationInputCgBuilder $_addAllFields() {
        $_field("mergedBefore");
        $_field("mergedAfter");
        $_field("targetBranch");
        $_field("projectIds");
        return this;
    }

    /**
     * Merge requests merged before the date (inclusive).
     */
    public ComplianceViolationInputCgBuilder mergedBefore() {
        return $_field("mergedBefore");
    }

    /**
     * Merge requests merged before the date (inclusive).
     */
    public ComplianceViolationInputCgBuilder mergedBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedBefore", options);
    }

    /**
     * Merge requests merged after the date (inclusive).
     */
    public ComplianceViolationInputCgBuilder mergedAfter() {
        return $_field("mergedAfter");
    }

    /**
     * Merge requests merged after the date (inclusive).
     */
    public ComplianceViolationInputCgBuilder mergedAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedAfter", options);
    }

    /**
     * Filter compliance violations by target branch.
     */
    public ComplianceViolationInputCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Filter compliance violations by target branch.
     */
    public ComplianceViolationInputCgBuilder targetBranch(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranch", options);
    }

    /**
     * Filter compliance violations by project.
     */
    public ComplianceViolationInputCgBuilder projectIds() {
        return $_field("projectIds");
    }

    /**
     * Filter compliance violations by project.
     */
    public ComplianceViolationInputCgBuilder projectIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectIds", options);
    }
}
