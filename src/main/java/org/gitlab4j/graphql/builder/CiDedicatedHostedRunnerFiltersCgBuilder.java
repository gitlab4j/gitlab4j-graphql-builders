package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Filter options available for GitLab Dedicated runner usage data.
 */
public class CiDedicatedHostedRunnerFiltersCgBuilder extends CgTypeBuilder<CiDedicatedHostedRunnerFiltersCgBuilder> {

    public CiDedicatedHostedRunnerFiltersCgBuilder() {
        super("CiDedicatedHostedRunnerFilters");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder $_addAllFields() {
        $_field("years");
        return this;
    }

    /**
     * List of runner IDs from usage data without associated runner records.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder deletedRunners(Consumer<CiDeletedRunnerConnectionCgBuilder> selection) {
        return $_field("deletedRunners", new CiDeletedRunnerConnectionCgBuilder(), selection);
    }

    /**
     * List of runner IDs from usage data without associated runner records.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder deletedRunners(CiDeletedRunnerConnectionCgBuilder selection) {
        return $_field("deletedRunners", selection);
    }

    /**
     * List of runner IDs from usage data without associated runner records.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder deletedRunners(Consumer<CiDeletedRunnerConnectionCgBuilder> selection, Consumer<DeletedRunnersArgs> options) {
        return $_field("deletedRunners", new CiDeletedRunnerConnectionCgBuilder(), selection, new DeletedRunnersArgs(), options);
    }

    /**
     * List of runner IDs from usage data without associated runner records.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder deletedRunners(CiDeletedRunnerConnectionCgBuilder selection, Consumer<DeletedRunnersArgs> options) {
        return $_field("deletedRunners", selection, new DeletedRunnersArgs(), options);
    }

    /**
     * List of unique runners with usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection);
    }

    /**
     * List of unique runners with usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder runners(CiRunnerConnectionCgBuilder selection) {
        return $_field("runners", selection);
    }

    /**
     * List of unique runners with usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection, Consumer<RunnersArgs> options) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection, new RunnersArgs(), options);
    }

    /**
     * List of unique runners with usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder runners(CiRunnerConnectionCgBuilder selection, Consumer<RunnersArgs> options) {
        return $_field("runners", selection, new RunnersArgs(), options);
    }

    /**
     * List of years with available usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder years() {
        return $_field("years");
    }

    /**
     * List of years with available usage data.
     */
    public CiDedicatedHostedRunnerFiltersCgBuilder years(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("years", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deletedRunners</code>. The required ones are always parameters of the method.
     */
    public static class DeletedRunnersArgs extends CgFieldBuilder<DeletedRunnersArgs> {

        public DeletedRunnersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeletedRunnersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeletedRunnersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeletedRunnersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeletedRunnersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeletedRunnersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeletedRunnersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeletedRunnersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeletedRunnersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>runners</code>. The required ones are always parameters of the method.
     */
    public static class RunnersArgs extends CgFieldBuilder<RunnersArgs> {

        public RunnersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RunnersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RunnersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RunnersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RunnersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
