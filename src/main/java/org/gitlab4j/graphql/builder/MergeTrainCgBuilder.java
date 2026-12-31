package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a set of cars/merge_requests queued for merging
 */
public class MergeTrainCgBuilder extends CgTypeBuilder<MergeTrainCgBuilder> {

    public MergeTrainCgBuilder() {
        super("MergeTrain");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeTrainCgBuilder $_addAllFields() {
        $_field("targetBranch");
        return this;
    }

    /**
     * Cars queued in the train. Introduced in GitLab 17.1: Status: Experiment.
     */
    public MergeTrainCgBuilder cars(Consumer<MergeTrainCarConnectionCgBuilder> selection) {
        return $_field("cars", new MergeTrainCarConnectionCgBuilder(), selection);
    }

    /**
     * Cars queued in the train. Introduced in GitLab 17.1: Status: Experiment.
     */
    public MergeTrainCgBuilder cars(MergeTrainCarConnectionCgBuilder selection) {
        return $_field("cars", selection);
    }

    /**
     * Cars queued in the train. Introduced in GitLab 17.1: Status: Experiment.
     */
    public MergeTrainCgBuilder cars(Consumer<MergeTrainCarConnectionCgBuilder> selection, Consumer<CarsArgs> options) {
        return $_field("cars", new MergeTrainCarConnectionCgBuilder(), selection, new CarsArgs(), options);
    }

    /**
     * Cars queued in the train. Introduced in GitLab 17.1: Status: Experiment.
     */
    public MergeTrainCgBuilder cars(MergeTrainCarConnectionCgBuilder selection, Consumer<CarsArgs> options) {
        return $_field("cars", selection, new CarsArgs(), options);
    }

    /**
     * Target branch of the car's merge request.
     */
    public MergeTrainCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch of the car's merge request.
     */
    public MergeTrainCgBuilder targetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>cars</code>. The required ones are always parameters of the method.
     */
    public static class CarsArgs extends CgFieldBuilder<CarsArgs> {

        public CarsArgs $_addAllArgs() {
            $_arg("activityStatus");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by the high-level status of the cars. Defaults to ACTIVE.
         */
        public CarsArgs activityStatus() {
            return $_arg("activityStatus");
        }

        /**
         * Filter by the high-level status of the cars. Defaults to ACTIVE.
         */
        public CarsArgs activityStatus(Consumer<CgArgBuilder> options) {
            return $_arg("activityStatus", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CarsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CarsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CarsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CarsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CarsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CarsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CarsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CarsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
