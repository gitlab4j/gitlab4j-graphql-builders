package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigJobCgBuilder extends CgTypeBuilder<CiConfigJobCgBuilder> {

    public CiConfigJobCgBuilder() {
        super("CiConfigJob");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigJobCgBuilder $_addAllFields() {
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
    public CiConfigJobCgBuilder afterScript() {
        return $_field("afterScript");
    }

    /**
     * Override a set of commands that are executed after the job.
     */
    public CiConfigJobCgBuilder afterScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("afterScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allow job to fail.
     */
    public CiConfigJobCgBuilder allowFailure() {
        return $_field("allowFailure");
    }

    /**
     * Allow job to fail.
     */
    public CiConfigJobCgBuilder allowFailure(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowFailure", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Override a set of commands that are executed before the job.
     */
    public CiConfigJobCgBuilder beforeScript() {
        return $_field("beforeScript");
    }

    /**
     * Override a set of commands that are executed before the job.
     */
    public CiConfigJobCgBuilder beforeScript(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("beforeScript", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of an environment to which the job deploys.
     */
    public CiConfigJobCgBuilder environment() {
        return $_field("environment");
    }

    /**
     * Name of an environment to which the job deploys.
     */
    public CiConfigJobCgBuilder environment(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobCgBuilder except(Consumer<CiConfigJobRestrictionCgBuilder> selection) {
        return $_field("except", new CiConfigJobRestrictionCgBuilder(), selection);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobCgBuilder except(CiConfigJobRestrictionCgBuilder selection) {
        return $_field("except", selection);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobCgBuilder except(Consumer<CiConfigJobRestrictionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("except", new CiConfigJobRestrictionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Limit when jobs are not created.
     */
    public CiConfigJobCgBuilder except(CiConfigJobRestrictionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("except", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job group.
     */
    public CiConfigJobCgBuilder groupName() {
        return $_field("groupName");
    }

    /**
     * Name of the job group.
     */
    public CiConfigJobCgBuilder groupName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job.
     */
    public CiConfigJobCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job.
     */
    public CiConfigJobCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobCgBuilder needs(Consumer<CiConfigNeedConnectionCgBuilder> selection) {
        return $_field("needs", new CiConfigNeedConnectionCgBuilder(), selection);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobCgBuilder needs(CiConfigNeedConnectionCgBuilder selection) {
        return $_field("needs", selection);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobCgBuilder needs(Consumer<CiConfigNeedConnectionCgBuilder> selection, Consumer<NeedsArgs> options) {
        return $_field("needs", new CiConfigNeedConnectionCgBuilder(), selection, new NeedsArgs(), options);
    }

    /**
     * Builds that must complete before the jobs run.
     */
    public CiConfigJobCgBuilder needs(CiConfigNeedConnectionCgBuilder selection, Consumer<NeedsArgs> options) {
        return $_field("needs", selection, new NeedsArgs(), options);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobCgBuilder only(Consumer<CiConfigJobRestrictionCgBuilder> selection) {
        return $_field("only", new CiConfigJobRestrictionCgBuilder(), selection);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobCgBuilder only(CiConfigJobRestrictionCgBuilder selection) {
        return $_field("only", selection);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobCgBuilder only(Consumer<CiConfigJobRestrictionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("only", new CiConfigJobRestrictionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs are created when these conditions do not apply.
     */
    public CiConfigJobCgBuilder only(CiConfigJobRestrictionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("only", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Shell script that is executed by a runner.
     */
    public CiConfigJobCgBuilder script() {
        return $_field("script");
    }

    /**
     * Shell script that is executed by a runner.
     */
    public CiConfigJobCgBuilder script(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("script", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the job stage.
     */
    public CiConfigJobCgBuilder stage() {
        return $_field("stage");
    }

    /**
     * Name of the job stage.
     */
    public CiConfigJobCgBuilder stage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of tags that are used to select a runner.
     */
    public CiConfigJobCgBuilder tags() {
        return $_field("tags");
    }

    /**
     * List of tags that are used to select a runner.
     */
    public CiConfigJobCgBuilder tags(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tags", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When to run the job.
     */
    public CiConfigJobCgBuilder when() {
        return $_field("when");
    }

    /**
     * When to run the job.
     */
    public CiConfigJobCgBuilder when(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("when", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>needs</code>. The required ones are always parameters of the method.
     */
    public static class NeedsArgs extends CgFieldBuilder<NeedsArgs> {

        public NeedsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NeedsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NeedsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NeedsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NeedsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NeedsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NeedsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NeedsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NeedsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
