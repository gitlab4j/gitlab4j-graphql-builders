package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an AI flow trigger
 */
public class AiFlowTriggerTypeCgBuilder extends CgTypeBuilder<AiFlowTriggerTypeCgBuilder> {

    public AiFlowTriggerTypeCgBuilder() {
        super("AiFlowTriggerType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiFlowTriggerTypeCgBuilder $_addAllFields() {
        $_field("configPath");
        $_field("configUrl");
        $_field("createdAt");
        $_field("description");
        $_field("eventTypes");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates whether the flow trigger is active. Inactive triggers do not run automatically. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates whether the flow trigger is active. Inactive triggers do not run automatically. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI catalog item consumer associated with the trigger.
     */
    public AiFlowTriggerTypeCgBuilder aiCatalogItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection) {
        return $_field("aiCatalogItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection);
    }

    /**
     * AI catalog item consumer associated with the trigger.
     */
    public AiFlowTriggerTypeCgBuilder aiCatalogItemConsumer(AiCatalogItemConsumerCgBuilder selection) {
        return $_field("aiCatalogItemConsumer", selection);
    }

    /**
     * AI catalog item consumer associated with the trigger.
     */
    public AiFlowTriggerTypeCgBuilder aiCatalogItemConsumer(Consumer<AiCatalogItemConsumerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogItemConsumer", new AiCatalogItemConsumerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * AI catalog item consumer associated with the trigger.
     */
    public AiFlowTriggerTypeCgBuilder aiCatalogItemConsumer(AiCatalogItemConsumerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiCatalogItemConsumer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the configuration file for the trigger.
     */
    public AiFlowTriggerTypeCgBuilder configPath() {
        return $_field("configPath");
    }

    /**
     * Path to the configuration file for the trigger.
     */
    public AiFlowTriggerTypeCgBuilder configPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL to the configuration file for the trigger.
     */
    public AiFlowTriggerTypeCgBuilder configUrl() {
        return $_field("configUrl");
    }

    /**
     * Web URL to the configuration file for the trigger.
     */
    public AiFlowTriggerTypeCgBuilder configUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the flow trigger was created.
     */
    public AiFlowTriggerTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the flow trigger was created.
     */
    public AiFlowTriggerTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of events that triggers the flow.
     */
    public AiFlowTriggerTypeCgBuilder eventTypes() {
        return $_field("eventTypes");
    }

    /**
     * List of events that triggers the flow.
     */
    public AiFlowTriggerTypeCgBuilder eventTypes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("eventTypes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filter conditions for the AI flow trigger. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder filter() {
        return $_field("filter");
    }

    /**
     * Filter conditions for the AI flow trigger. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder filter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Cron-based schedules associated with the flow trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder flowSchedules(Consumer<AiFlowScheduleTypeConnectionCgBuilder> selection) {
        return $_field("flowSchedules", new AiFlowScheduleTypeConnectionCgBuilder(), selection);
    }

    /**
     * Cron-based schedules associated with the flow trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder flowSchedules(AiFlowScheduleTypeConnectionCgBuilder selection) {
        return $_field("flowSchedules", selection);
    }

    /**
     * Cron-based schedules associated with the flow trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder flowSchedules(Consumer<AiFlowScheduleTypeConnectionCgBuilder> selection, Consumer<FlowSchedulesArgs> options) {
        return $_field("flowSchedules", new AiFlowScheduleTypeConnectionCgBuilder(), selection, new FlowSchedulesArgs(), options);
    }

    /**
     * Cron-based schedules associated with the flow trigger. Introduced in GitLab 19.4: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder flowSchedules(AiFlowScheduleTypeConnectionCgBuilder selection, Consumer<FlowSchedulesArgs> options) {
        return $_field("flowSchedules", selection, new FlowSchedulesArgs(), options);
    }

    /**
     * Goals for the AI flow trigger, keyed by event type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder goals() {
        return $_field("goals");
    }

    /**
     * Goals for the AI flow trigger, keyed by event type. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder goals(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("goals", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Enforced filter conditions from the foundational flow definition. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder precondition() {
        return $_field("precondition");
    }

    /**
     * Enforced filter conditions from the foundational flow definition. Introduced in GitLab 18.11: Status: Experiment.
     */
    public AiFlowTriggerTypeCgBuilder precondition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("precondition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the flow trigger was last updated.
     */
    public AiFlowTriggerTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the flow trigger was last updated.
     */
    public AiFlowTriggerTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service account of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * Service account of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * Service account of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service account of the flow trigger.
     */
    public AiFlowTriggerTypeCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>flowSchedules</code>. The required ones are always parameters of the method.
     */
    public static class FlowSchedulesArgs extends CgFieldBuilder<FlowSchedulesArgs> {

        public FlowSchedulesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FlowSchedulesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public FlowSchedulesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FlowSchedulesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public FlowSchedulesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FlowSchedulesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public FlowSchedulesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FlowSchedulesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public FlowSchedulesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
