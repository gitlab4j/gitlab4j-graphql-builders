package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Runner usage in minutes by project.
 */
public class CiRunnerUsageByProjectCgBuilder extends CgTypeBuilder<CiRunnerUsageByProjectCgBuilder> {

    public CiRunnerUsageByProjectCgBuilder() {
        super("CiRunnerUsageByProject");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerUsageByProjectCgBuilder $_addAllFields() {
        $_field("ciBuildCount");
        $_field("ciDuration");
        return this;
    }

    /**
     * Amount of builds executed during the selected period. Encoded as a string.
     */
    public CiRunnerUsageByProjectCgBuilder ciBuildCount() {
        return $_field("ciBuildCount");
    }

    /**
     * Amount of builds executed during the selected period. Encoded as a string.
     */
    public CiRunnerUsageByProjectCgBuilder ciBuildCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciBuildCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of minutes spent to process jobs during the selected period. Encoded as a string.
     */
    public CiRunnerUsageByProjectCgBuilder ciDuration() {
        return $_field("ciDuration");
    }

    /**
     * Number of minutes spent to process jobs during the selected period. Encoded as a string.
     */
    public CiRunnerUsageByProjectCgBuilder ciDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Amount of minutes used during the selected period. Encoded as a string. Deprecated in GitLab 17.5: Use `ciDuration`.
     *
     * @deprecated Use `ciDuration`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public CiRunnerUsageByProjectCgBuilder ciMinutesUsed() {
        return $_field("ciMinutesUsed");
    }

    /**
     * Amount of minutes used during the selected period. Encoded as a string. Deprecated in GitLab 17.5: Use `ciDuration`.
     *
     * @deprecated Use `ciDuration`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public CiRunnerUsageByProjectCgBuilder ciMinutesUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciMinutesUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that the usage refers to. Null means "Other projects".
     */
    public CiRunnerUsageByProjectCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project that the usage refers to. Null means "Other projects".
     */
    public CiRunnerUsageByProjectCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project that the usage refers to. Null means "Other projects".
     */
    public CiRunnerUsageByProjectCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project that the usage refers to. Null means "Other projects".
     */
    public CiRunnerUsageByProjectCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
