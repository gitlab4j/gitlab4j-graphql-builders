package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance control status for a project.
 */
public class ProjectComplianceControlStatusTypeCgBuilder extends CgTypeBuilder<ProjectComplianceControlStatusTypeCgBuilder> {

    public ProjectComplianceControlStatusTypeCgBuilder() {
        super("ProjectComplianceControlStatusType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectComplianceControlStatusTypeCgBuilder $_addAllFields() {
        $_field("id");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Control of the compliance status.
     */
    public ProjectComplianceControlStatusTypeCgBuilder complianceRequirementsControl(Consumer<ComplianceRequirementsControlCgBuilder> selection) {
        return $_field("complianceRequirementsControl", new ComplianceRequirementsControlCgBuilder(), selection);
    }

    /**
     * Control of the compliance status.
     */
    public ProjectComplianceControlStatusTypeCgBuilder complianceRequirementsControl(ComplianceRequirementsControlCgBuilder selection) {
        return $_field("complianceRequirementsControl", selection);
    }

    /**
     * Control of the compliance status.
     */
    public ProjectComplianceControlStatusTypeCgBuilder complianceRequirementsControl(Consumer<ComplianceRequirementsControlCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementsControl", new ComplianceRequirementsControlCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Control of the compliance status.
     */
    public ProjectComplianceControlStatusTypeCgBuilder complianceRequirementsControl(ComplianceRequirementsControlCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirementsControl", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance control status ID.
     */
    public ProjectComplianceControlStatusTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance control status ID.
     */
    public ProjectComplianceControlStatusTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance status of the project for the control.
     */
    public ProjectComplianceControlStatusTypeCgBuilder status() {
        return $_field("status");
    }

    /**
     * Compliance status of the project for the control.
     */
    public ProjectComplianceControlStatusTypeCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the control status was last updated.
     */
    public ProjectComplianceControlStatusTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the control status was last updated.
     */
    public ProjectComplianceControlStatusTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
