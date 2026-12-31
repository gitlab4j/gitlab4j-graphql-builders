package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a decision log widget
 */
public class WorkItemWidgetDecisionLogCgBuilder extends CgTypeBuilder<WorkItemWidgetDecisionLogCgBuilder> {

    public WorkItemWidgetDecisionLogCgBuilder() {
        super("WorkItemWidgetDecisionLog");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetDecisionLogCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Decisions recorded on the work item. Can be requested once per query; use `states` to fetch several states in one call. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetDecisionLogCgBuilder decisions(Consumer<WorkItemDecisionConnectionCgBuilder> selection) {
        return $_field("decisions", new WorkItemDecisionConnectionCgBuilder(), selection);
    }

    /**
     * Decisions recorded on the work item. Can be requested once per query; use `states` to fetch several states in one call. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetDecisionLogCgBuilder decisions(WorkItemDecisionConnectionCgBuilder selection) {
        return $_field("decisions", selection);
    }

    /**
     * Decisions recorded on the work item. Can be requested once per query; use `states` to fetch several states in one call. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetDecisionLogCgBuilder decisions(Consumer<WorkItemDecisionConnectionCgBuilder> selection, Consumer<DecisionsArgs> options) {
        return $_field("decisions", new WorkItemDecisionConnectionCgBuilder(), selection, new DecisionsArgs(), options);
    }

    /**
     * Decisions recorded on the work item. Can be requested once per query; use `states` to fetch several states in one call. Introduced in GitLab 19.4: Status: Experiment.
     */
    public WorkItemWidgetDecisionLogCgBuilder decisions(WorkItemDecisionConnectionCgBuilder selection, Consumer<DecisionsArgs> options) {
        return $_field("decisions", selection, new DecisionsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDecisionLogCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetDecisionLogCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>decisions</code>. The required ones are always parameters of the method.
     */
    public static class DecisionsArgs extends CgFieldBuilder<DecisionsArgs> {

        public DecisionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("states");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DecisionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DecisionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DecisionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DecisionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DecisionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DecisionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DecisionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DecisionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * Filter decisions by one or more states. Omit to return all states.
         */
        public DecisionsArgs states() {
            return $_arg("states");
        }

        /**
         * Filter decisions by one or more states. Omit to return all states.
         */
        public DecisionsArgs states(Consumer<CgArgBuilder> options) {
            return $_arg("states", options);
        }
    }
}
