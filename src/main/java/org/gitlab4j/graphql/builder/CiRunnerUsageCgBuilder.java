package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Runner usage in minutes.
 */
public class CiRunnerUsageCgBuilder extends CgTypeBuilder<CiRunnerUsageCgBuilder> {

    public CiRunnerUsageCgBuilder() {
        super("CiRunnerUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerUsageCgBuilder $_addAllFields() {
        $_field("ciBuildCount");
        $_field("ciDuration");
        return this;
    }

    /**
     * Amount of builds executed during the selected period. Encoded as a string.
     */
    public CiRunnerUsageCgBuilder ciBuildCount() {
        return $_field("ciBuildCount");
    }

    /**
     * Amount of builds executed during the selected period. Encoded as a string.
     */
    public CiRunnerUsageCgBuilder ciBuildCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciBuildCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of minutes spent to process jobs during the selected period. Encoded as a string.
     */
    public CiRunnerUsageCgBuilder ciDuration() {
        return $_field("ciDuration");
    }

    /**
     * Number of minutes spent to process jobs during the selected period. Encoded as a string.
     */
    public CiRunnerUsageCgBuilder ciDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Amount of minutes used during the selected period. Encoded as a string. Deprecated in GitLab 17.5: Use `ciDuration`.
     *
     * @deprecated Use `ciDuration`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public CiRunnerUsageCgBuilder ciMinutesUsed() {
        return $_field("ciMinutesUsed");
    }

    /**
     * Amount of minutes used during the selected period. Encoded as a string. Deprecated in GitLab 17.5: Use `ciDuration`.
     *
     * @deprecated Use `ciDuration`. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public CiRunnerUsageCgBuilder ciMinutesUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ciMinutesUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner that the usage refers to. Null means "Other runners".
     */
    public CiRunnerUsageCgBuilder runner(Consumer<CiRunnerCgBuilder> selection) {
        return $_field("runner", new CiRunnerCgBuilder(), selection);
    }

    /**
     * Runner that the usage refers to. Null means "Other runners".
     */
    public CiRunnerUsageCgBuilder runner(CiRunnerCgBuilder selection) {
        return $_field("runner", selection);
    }

    /**
     * Runner that the usage refers to. Null means "Other runners".
     */
    public CiRunnerUsageCgBuilder runner(Consumer<CiRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runner", new CiRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner that the usage refers to. Null means "Other runners".
     */
    public CiRunnerUsageCgBuilder runner(CiRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
