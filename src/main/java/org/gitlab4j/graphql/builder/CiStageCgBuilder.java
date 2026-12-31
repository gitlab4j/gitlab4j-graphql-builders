package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiStageCgBuilder extends CgTypeBuilder<CiStageCgBuilder> {

    public CiStageCgBuilder() {
        super("CiStage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiStageCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("status");
        return this;
    }

    /**
     * Detailed status of the stage.
     */
    public CiStageCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection);
    }

    /**
     * Detailed status of the stage.
     */
    public CiStageCgBuilder detailedStatus(DetailedStatusCgBuilder selection) {
        return $_field("detailedStatus", selection);
    }

    /**
     * Detailed status of the stage.
     */
    public CiStageCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed status of the stage.
     */
    public CiStageCgBuilder detailedStatus(DetailedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of jobs for the stage.
     */
    public CiStageCgBuilder groups(Consumer<CiGroupConnectionCgBuilder> selection) {
        return $_field("groups", new CiGroupConnectionCgBuilder(), selection);
    }

    /**
     * Group of jobs for the stage.
     */
    public CiStageCgBuilder groups(CiGroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Group of jobs for the stage.
     */
    public CiStageCgBuilder groups(Consumer<CiGroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new CiGroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Group of jobs for the stage.
     */
    public CiStageCgBuilder groups(CiGroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * ID of the stage.
     */
    public CiStageCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the stage.
     */
    public CiStageCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs for the stage.
     */
    public CiStageCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection);
    }

    /**
     * Jobs for the stage.
     */
    public CiStageCgBuilder jobs(CiJobConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs for the stage.
     */
    public CiStageCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs for the stage.
     */
    public CiStageCgBuilder jobs(CiJobConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Name of the stage.
     */
    public CiStageCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the stage.
     */
    public CiStageCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the pipeline stage.
     */
    public CiStageCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the pipeline stage.
     */
    public CiStageCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>jobs</code>. The required ones are always parameters of the method.
     */
    public static class JobsArgs extends CgFieldBuilder<JobsArgs> {

        public JobsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public JobsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public JobsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public JobsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public JobsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
