package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class ComplianceViolationProjectInputCgBuilder extends CgInputBuilder<ComplianceViolationProjectInputCgBuilder> {

    public ComplianceViolationProjectInputCgBuilder() {
        super("ComplianceViolationProjectInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ComplianceViolationProjectInputCgBuilder $_addAllFields() {
        $_field("mergedBefore");
        $_field("mergedAfter");
        $_field("targetBranch");
        return this;
    }

    /**
     * Merge requests merged before the date (inclusive).
     */
    public ComplianceViolationProjectInputCgBuilder mergedBefore() {
        return $_field("mergedBefore");
    }

    /**
     * Merge requests merged before the date (inclusive).
     */
    public ComplianceViolationProjectInputCgBuilder mergedBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedBefore", options);
    }

    /**
     * Merge requests merged after the date (inclusive).
     */
    public ComplianceViolationProjectInputCgBuilder mergedAfter() {
        return $_field("mergedAfter");
    }

    /**
     * Merge requests merged after the date (inclusive).
     */
    public ComplianceViolationProjectInputCgBuilder mergedAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("mergedAfter", options);
    }

    /**
     * Filter compliance violations by target branch.
     */
    public ComplianceViolationProjectInputCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Filter compliance violations by target branch.
     */
    public ComplianceViolationProjectInputCgBuilder targetBranch(Consumer<CgInputFieldBuilder> options) {
        return $_field("targetBranch", options);
    }
}
