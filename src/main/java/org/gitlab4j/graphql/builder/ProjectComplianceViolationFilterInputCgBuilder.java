package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Filters for project compliance violations.
 */
public class ProjectComplianceViolationFilterInputCgBuilder extends CgInputBuilder<ProjectComplianceViolationFilterInputCgBuilder> {

    public ProjectComplianceViolationFilterInputCgBuilder() {
        super("ProjectComplianceViolationFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public ProjectComplianceViolationFilterInputCgBuilder $_addAllFields() {
        $_field("projectId");
        $_field("controlId");
        $_field("status");
        $_field("createdBefore");
        $_field("createdAfter");
        return this;
    }

    /**
     * Project ID for which to filter compliance violations.
     */
    public ProjectComplianceViolationFilterInputCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * Project ID for which to filter compliance violations.
     */
    public ProjectComplianceViolationFilterInputCgBuilder projectId(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectId", options);
    }

    /**
     * Control ID for which to filter compliance violations.
     */
    public ProjectComplianceViolationFilterInputCgBuilder controlId() {
        return $_field("controlId");
    }

    /**
     * Control ID for which to filter compliance violations.
     */
    public ProjectComplianceViolationFilterInputCgBuilder controlId(Consumer<CgInputFieldBuilder> options) {
        return $_field("controlId", options);
    }

    /**
     * Status of the project compliance violation.
     */
    public ProjectComplianceViolationFilterInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the project compliance violation.
     */
    public ProjectComplianceViolationFilterInputCgBuilder status(Consumer<CgInputFieldBuilder> options) {
        return $_field("status", options);
    }

    /**
     * Compliance violations created on or before the date (inclusive).
     */
    public ProjectComplianceViolationFilterInputCgBuilder createdBefore() {
        return $_field("createdBefore");
    }

    /**
     * Compliance violations created on or before the date (inclusive).
     */
    public ProjectComplianceViolationFilterInputCgBuilder createdBefore(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdBefore", options);
    }

    /**
     * Compliance violations created on or after the date (inclusive).
     */
    public ProjectComplianceViolationFilterInputCgBuilder createdAfter() {
        return $_field("createdAfter");
    }

    /**
     * Compliance violations created on or after the date (inclusive).
     */
    public ProjectComplianceViolationFilterInputCgBuilder createdAfter(Consumer<CgInputFieldBuilder> options) {
        return $_field("createdAfter", options);
    }
}
