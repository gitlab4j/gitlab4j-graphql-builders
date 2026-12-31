package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance requirement status for a project.
 */
public class ProjectComplianceRequirementStatusCgBuilder extends CgTypeBuilder<ProjectComplianceRequirementStatusCgBuilder> {

    public ProjectComplianceRequirementStatusCgBuilder() {
        super("ProjectComplianceRequirementStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectComplianceRequirementStatusCgBuilder $_addAllFields() {
        $_field("failCount");
        $_field("id");
        $_field("passCount");
        $_field("pendingCount");
        $_field("updatedAt");
        return this;
    }

    /**
     * Framework of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceFramework(Consumer<ComplianceFrameworkCgBuilder> selection) {
        return $_field("complianceFramework", new ComplianceFrameworkCgBuilder(), selection);
    }

    /**
     * Framework of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceFramework(ComplianceFrameworkCgBuilder selection) {
        return $_field("complianceFramework", selection);
    }

    /**
     * Framework of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceFramework(Consumer<ComplianceFrameworkCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceFramework", new ComplianceFrameworkCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Framework of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceFramework(ComplianceFrameworkCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceFramework", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirement of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceRequirement(Consumer<ComplianceRequirementCgBuilder> selection) {
        return $_field("complianceRequirement", new ComplianceRequirementCgBuilder(), selection);
    }

    /**
     * Requirement of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceRequirement(ComplianceRequirementCgBuilder selection) {
        return $_field("complianceRequirement", selection);
    }

    /**
     * Requirement of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceRequirement(Consumer<ComplianceRequirementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirement", new ComplianceRequirementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirement of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder complianceRequirement(ComplianceRequirementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("complianceRequirement", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total no. of failed compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder failCount() {
        return $_field("failCount");
    }

    /**
     * Total no. of failed compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder failCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance requirement status ID.
     */
    public ProjectComplianceRequirementStatusCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance requirement status ID.
     */
    public ProjectComplianceRequirementStatusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total no. of passed compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder passCount() {
        return $_field("passCount");
    }

    /**
     * Total no. of passed compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder passCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("passCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total no. of pending compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder pendingCount() {
        return $_field("pendingCount");
    }

    /**
     * Total no. of pending compliance controls for the requirement.
     */
    public ProjectComplianceRequirementStatusCgBuilder pendingCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pendingCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the compliance status.
     */
    public ProjectComplianceRequirementStatusCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the requirement status was last updated.
     */
    public ProjectComplianceRequirementStatusCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the requirement status was last updated.
     */
    public ProjectComplianceRequirementStatusCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
