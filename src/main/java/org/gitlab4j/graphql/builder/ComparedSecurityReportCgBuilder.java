package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents compared security report.
 */
public class ComparedSecurityReportCgBuilder extends CgTypeBuilder<ComparedSecurityReportCgBuilder> {

    public ComparedSecurityReportCgBuilder() {
        super("ComparedSecurityReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ComparedSecurityReportCgBuilder $_addAllFields() {
        $_field("baseReportCreatedAt");
        $_field("baseReportOutOfDate");
        $_field("headReportCreatedAt");
        return this;
    }

    /**
     * New vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder added(Consumer<ComparedSecurityReportFindingCgBuilder> selection) {
        return $_field("added", new ComparedSecurityReportFindingCgBuilder(), selection);
    }

    /**
     * New vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder added(ComparedSecurityReportFindingCgBuilder selection) {
        return $_field("added", selection);
    }

    /**
     * New vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder added(Consumer<ComparedSecurityReportFindingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("added", new ComparedSecurityReportFindingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * New vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder added(ComparedSecurityReportFindingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("added", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the base report creation.
     */
    public ComparedSecurityReportCgBuilder baseReportCreatedAt() {
        return $_field("baseReportCreatedAt");
    }

    /**
     * Time of the base report creation.
     */
    public ComparedSecurityReportCgBuilder baseReportCreatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseReportCreatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the base report out of date.
     */
    public ComparedSecurityReportCgBuilder baseReportOutOfDate() {
        return $_field("baseReportOutOfDate");
    }

    /**
     * Indicates whether the base report out of date.
     */
    public ComparedSecurityReportCgBuilder baseReportOutOfDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseReportOutOfDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fixed vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder fixed(Consumer<ComparedSecurityReportFindingCgBuilder> selection) {
        return $_field("fixed", new ComparedSecurityReportFindingCgBuilder(), selection);
    }

    /**
     * Fixed vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder fixed(ComparedSecurityReportFindingCgBuilder selection) {
        return $_field("fixed", selection);
    }

    /**
     * Fixed vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder fixed(Consumer<ComparedSecurityReportFindingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixed", new ComparedSecurityReportFindingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Fixed vulnerability findings. Introduced in GitLab 16.1: Status: Experiment.
     */
    public ComparedSecurityReportCgBuilder fixed(ComparedSecurityReportFindingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fixed", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time of the base report creation.
     */
    public ComparedSecurityReportCgBuilder headReportCreatedAt() {
        return $_field("headReportCreatedAt");
    }

    /**
     * Time of the base report creation.
     */
    public ComparedSecurityReportCgBuilder headReportCreatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("headReportCreatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
