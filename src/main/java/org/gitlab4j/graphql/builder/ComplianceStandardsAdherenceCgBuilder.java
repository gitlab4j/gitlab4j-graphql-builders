package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compliance standards adherence for a project.
 */
public class ComplianceStandardsAdherenceCgBuilder extends CgTypeBuilder<ComplianceStandardsAdherenceCgBuilder> {

    public ComplianceStandardsAdherenceCgBuilder() {
        super("ComplianceStandardsAdherence");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComplianceStandardsAdherenceCgBuilder $_addAllFields() {
        $_field("checkName");
        $_field("id");
        $_field("standard");
        $_field("status");
        $_field("updatedAt");
        return this;
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder checkName() {
        return $_field("checkName");
    }

    /**
     * Name of the check for the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder checkName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("checkName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Compliance standards adherence ID.
     */
    public ComplianceStandardsAdherenceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Compliance standards adherence ID.
     */
    public ComplianceStandardsAdherenceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project adhering to the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project adhering to the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project adhering to the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project adhering to the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder standard() {
        return $_field("standard");
    }

    /**
     * Name of the compliance standard.
     */
    public ComplianceStandardsAdherenceCgBuilder standard(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("standard", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the compliance standards adherence.
     */
    public ComplianceStandardsAdherenceCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the compliance standards adherence.
     */
    public ComplianceStandardsAdherenceCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the adherence was updated.
     */
    public ComplianceStandardsAdherenceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the adherence was updated.
     */
    public ComplianceStandardsAdherenceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
