package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance violation associated with a merged merge request.
 */
public class ComplianceViolationCgBuilder extends CgTypeBuilder<ComplianceViolationCgBuilder> {

    public ComplianceViolationCgBuilder() {
        super("ComplianceViolation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceViolationCgBuilder $_addAllFields() {
        $_field("id");
        $_field("reason");
        $_field("severityLevel");
        return this;
    }

    /**
     * Compliance violation ID.
     */
    public ComplianceViolationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance violation ID.
     */
    public ComplianceViolationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request the compliance violation occurred in.
     */
    public ComplianceViolationCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Merge request the compliance violation occurred in.
     */
    public ComplianceViolationCgBuilder mergeRequest(MergeRequestCgBuilder selection) {
        return $_field("mergeRequest", selection);
    }

    /**
     * Merge request the compliance violation occurred in.
     */
    public ComplianceViolationCgBuilder mergeRequest(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request the compliance violation occurred in.
     */
    public ComplianceViolationCgBuilder mergeRequest(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequest", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reason the compliance violation occurred.
     */
    public ComplianceViolationCgBuilder reason() {
        return $_field("reason");
    }

    /**
     * Reason the compliance violation occurred.
     */
    public ComplianceViolationCgBuilder reason(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reason", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the compliance violation.
     */
    public ComplianceViolationCgBuilder severityLevel() {
        return $_field("severityLevel");
    }

    /**
     * Severity of the compliance violation.
     */
    public ComplianceViolationCgBuilder severityLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severityLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User suspected of causing the compliance violation.
     */
    public ComplianceViolationCgBuilder violatingUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("violatingUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User suspected of causing the compliance violation.
     */
    public ComplianceViolationCgBuilder violatingUser(UserCoreCgBuilder selection) {
        return $_field("violatingUser", selection);
    }

    /**
     * User suspected of causing the compliance violation.
     */
    public ComplianceViolationCgBuilder violatingUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("violatingUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User suspected of causing the compliance violation.
     */
    public ComplianceViolationCgBuilder violatingUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("violatingUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
