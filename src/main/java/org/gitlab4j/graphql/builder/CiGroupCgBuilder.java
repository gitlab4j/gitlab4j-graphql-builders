package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiGroupCgBuilder extends CgTypeBuilder<CiGroupCgBuilder> {

    public CiGroupCgBuilder() {
        super("CiGroup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        $_field("size");
        return this;
    }

    /**
     * Detailed status of the group.
     */
    public CiGroupCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection);
    }

    /**
     * Detailed status of the group.
     */
    public CiGroupCgBuilder detailedStatus(DetailedStatusCgBuilder selection) {
        return $_field("detailedStatus", selection);
    }

    /**
     * Detailed status of the group.
     */
    public CiGroupCgBuilder detailedStatus(Consumer<DetailedStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", new DetailedStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed status of the group.
     */
    public CiGroupCgBuilder detailedStatus(DetailedStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID for a group.
     */
    public CiGroupCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID for a group.
     */
    public CiGroupCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Jobs in group.
     */
    public CiGroupCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection);
    }

    /**
     * Jobs in group.
     */
    public CiGroupCgBuilder jobs(CiJobConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs in group.
     */
    public CiGroupCgBuilder jobs(Consumer<CiJobConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiJobConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs in group.
     */
    public CiGroupCgBuilder jobs(CiJobConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Name of the job group.
     */
    public CiGroupCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job group.
     */
    public CiGroupCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the group.
     */
    public CiGroupCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the group.
     */
    public CiGroupCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("size", new CgFieldBuilder.WithoutArgs(), options);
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
