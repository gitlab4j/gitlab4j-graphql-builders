package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an AI session widget
 */
public class WorkItemWidgetAiSessionCgBuilder extends CgTypeBuilder<WorkItemWidgetAiSessionCgBuilder> {

    public WorkItemWidgetAiSessionCgBuilder() {
        super("WorkItemWidgetAiSession");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetAiSessionCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Duo Workflow sessions associated with the work item.
     */
    public WorkItemWidgetAiSessionCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection);
    }

    /**
     * Duo Workflow sessions associated with the work item.
     */
    public WorkItemWidgetAiSessionCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection) {
        return $_field("duoWorkflows", selection);
    }

    /**
     * Duo Workflow sessions associated with the work item.
     */
    public WorkItemWidgetAiSessionCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Duo Workflow sessions associated with the work item.
     */
    public WorkItemWidgetAiSessionCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAiSessionCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetAiSessionCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>duoWorkflows</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowsArgs extends CgFieldBuilder<DuoWorkflowsArgs> {

        public DuoWorkflowsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
