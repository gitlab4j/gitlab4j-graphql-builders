package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigJobV2CgBuilder extends CgTypeBuilder<CiConfigJobV2CgBuilder> {

    public CiConfigJobV2CgBuilder() {
        super("CiConfigJobV2");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigJobV2CgBuilder $_addAllFields() {
        $_field("afterScript");
        $_field("allowFailure");
        $_field("beforeScript");
        $_field("environment");
        $_field("groupName");
        $_field("name");
        $_field("script");
        $_field("stage");
        $_field("tags");
        $_field("when");
        return this;
    }

    /**
     * Override a set of commands that are executed after the job.
     */
    public CiConfigJobV2CgBuilder afterScript() {
        return $_field("afterScript");
    }

    /**
     * Override a set of commands that are executed after the job.
     */
    public CiConfigJobV2CgBuilder afterScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("afterScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allow job to fail.
     */
    public CiConfigJobV2CgBuilder allowFailure() {
        return $_field("allowFailure");
    }

    /**
     * Allow job to fail.
     */
    public CiConfigJobV2CgBuilder allowFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Override a set of commands that are executed before the job.
     */
    public CiConfigJobV2CgBuilder beforeScript() {
        return $_field("beforeScript");
    }

    /**
     * Override a set of commands that are executed before the job.
     */
    public CiConfigJobV2CgBuilder beforeScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("beforeScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of an environment to which the job deploys.
     */
    public CiConfigJobV2CgBuilder environment() {
        return $_field("environment");
    }

    /**
     * Name of an environment to which the job deploys.
     */
    public CiConfigJobV2CgBuilder environment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobV2CgBuilder except(Consumer<CiConfigJobRestrictionCgBuilder> selection) {
        return $_field("except", new CiConfigJobRestrictionCgBuilder(), selection);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobV2CgBuilder except(CiConfigJobRestrictionCgBuilder selection) {
        return $_field("except", selection);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobV2CgBuilder except(Consumer<CiConfigJobRestrictionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("except", new CiConfigJobRestrictionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobV2CgBuilder except(CiConfigJobRestrictionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("except", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job group.
     */
    public CiConfigJobV2CgBuilder groupName() {
        return $_field("groupName");
    }

    /**
     * Name of the job group.
     */
    public CiConfigJobV2CgBuilder groupName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job.
     */
    public CiConfigJobV2CgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job.
     */
    public CiConfigJobV2CgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobV2CgBuilder needs(Consumer<CiConfigNeedCgBuilder> selection) {
        return $_field("needs", new CiConfigNeedCgBuilder(), selection);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobV2CgBuilder needs(CiConfigNeedCgBuilder selection) {
        return $_field("needs", selection);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobV2CgBuilder needs(Consumer<CiConfigNeedCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("needs", new CiConfigNeedCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobV2CgBuilder needs(CiConfigNeedCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("needs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobV2CgBuilder only(Consumer<CiConfigJobRestrictionCgBuilder> selection) {
        return $_field("only", new CiConfigJobRestrictionCgBuilder(), selection);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobV2CgBuilder only(CiConfigJobRestrictionCgBuilder selection) {
        return $_field("only", selection);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobV2CgBuilder only(Consumer<CiConfigJobRestrictionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("only", new CiConfigJobRestrictionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobV2CgBuilder only(CiConfigJobRestrictionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("only", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shell script that is executed by a runner.
     */
    public CiConfigJobV2CgBuilder script() {
        return $_field("script");
    }

    /**
     * Shell script that is executed by a runner.
     */
    public CiConfigJobV2CgBuilder script(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("script", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job stage.
     */
    public CiConfigJobV2CgBuilder stage() {
        return $_field("stage");
    }

    /**
     * Name of the job stage.
     */
    public CiConfigJobV2CgBuilder stage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of tags that are used to select a runner.
     */
    public CiConfigJobV2CgBuilder tags() {
        return $_field("tags");
    }

    /**
     * List of tags that are used to select a runner.
     */
    public CiConfigJobV2CgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When to run the job.
     */
    public CiConfigJobV2CgBuilder when() {
        return $_field("when");
    }

    /**
     * When to run the job.
     */
    public CiConfigJobV2CgBuilder when(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("when", new CgFieldBuilder.WithoutArgs(), options);
    }
}
