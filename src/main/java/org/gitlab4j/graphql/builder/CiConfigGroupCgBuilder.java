package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigGroupCgBuilder extends CgTypeBuilder<CiConfigGroupCgBuilder> {

    public CiConfigGroupCgBuilder() {
        super("CiConfigGroup");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigGroupCgBuilder $_addAllFields() {
        $_field("name");
        $_field("size");
        return this;
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupCgBuilder jobs(Consumer<CiConfigJobConnectionCgBuilder> selection) {
        return $_field("jobs", new CiConfigJobConnectionCgBuilder(), selection);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupCgBuilder jobs(CiConfigJobConnectionCgBuilder selection) {
        return $_field("jobs", selection);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupCgBuilder jobs(Consumer<CiConfigJobConnectionCgBuilder> selection, Consumer<JobsArgs> options) {
        return $_field("jobs", new CiConfigJobConnectionCgBuilder(), selection, new JobsArgs(), options);
    }

    /**
     * Jobs in group.
     */
    public CiConfigGroupCgBuilder jobs(CiConfigJobConnectionCgBuilder selection, Consumer<JobsArgs> options) {
        return $_field("jobs", selection, new JobsArgs(), options);
    }

    /**
     * Name of the job group.
     */
    public CiConfigGroupCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the job group.
     */
    public CiConfigGroupCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Size of the job group.
     */
    public CiConfigGroupCgBuilder size() {
        return $_field("size");
    }

    /**
     * Size of the job group.
     */
    public CiConfigGroupCgBuilder size(Consumer<CgFieldBuilder.WithoutArgs> options) {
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
