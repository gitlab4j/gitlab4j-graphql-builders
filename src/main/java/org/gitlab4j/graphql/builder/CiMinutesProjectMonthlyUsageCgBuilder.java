package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiMinutesProjectMonthlyUsageCgBuilder extends CgTypeBuilder<CiMinutesProjectMonthlyUsageCgBuilder> {

    public CiMinutesProjectMonthlyUsageCgBuilder() {
        super("CiMinutesProjectMonthlyUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder $_addAllFields() {
        $_field("minutes");
        $_field("sharedRunnersDuration");
        return this;
    }

    /**
     * Number of compute minutes used by the project in the month.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder minutes() {
        return $_field("minutes");
    }

    /**
     * Number of compute minutes used by the project in the month.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder minutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("minutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project having the recorded usage.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project having the recorded usage.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project having the recorded usage.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project having the recorded usage.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration (in seconds) of shared runners use by the project for the month.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder sharedRunnersDuration() {
        return $_field("sharedRunnersDuration");
    }

    /**
     * Total duration (in seconds) of shared runners use by the project for the month.
     */
    public CiMinutesProjectMonthlyUsageCgBuilder sharedRunnersDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sharedRunnersDuration", new CgFieldBuilder.WithoutArgs(), options);
    }
}
