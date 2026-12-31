package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemFeaturesCgBuilder extends CgTypeBuilder<WorkItemFeaturesCgBuilder> {

    public WorkItemFeaturesCgBuilder() {
        super("WorkItemFeatures");
    }

    /**
     * Agent plan widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder agentPlan(Consumer<WorkItemWidgetAgentPlanCgBuilder> selection) {
        return $_field("agentPlan", new WorkItemWidgetAgentPlanCgBuilder(), selection);
    }

    /**
     * Agent plan widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder agentPlan(WorkItemWidgetAgentPlanCgBuilder selection) {
        return $_field("agentPlan", selection);
    }

    /**
     * Agent plan widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder agentPlan(Consumer<WorkItemWidgetAgentPlanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlan", new WorkItemWidgetAgentPlanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent plan widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder agentPlan(WorkItemWidgetAgentPlanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agentPlan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ai session widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder aiSession(Consumer<WorkItemWidgetAiSessionCgBuilder> selection) {
        return $_field("aiSession", new WorkItemWidgetAiSessionCgBuilder(), selection);
    }

    /**
     * Ai session widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder aiSession(WorkItemWidgetAiSessionCgBuilder selection) {
        return $_field("aiSession", selection);
    }

    /**
     * Ai session widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder aiSession(Consumer<WorkItemWidgetAiSessionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSession", new WorkItemWidgetAiSessionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Ai session widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder aiSession(WorkItemWidgetAiSessionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("aiSession", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assignees widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder assignees(Consumer<WorkItemWidgetAssigneesCgBuilder> selection) {
        return $_field("assignees", new WorkItemWidgetAssigneesCgBuilder(), selection);
    }

    /**
     * Assignees widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder assignees(WorkItemWidgetAssigneesCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder assignees(Consumer<WorkItemWidgetAssigneesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignees", new WorkItemWidgetAssigneesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Assignees widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder assignees(WorkItemWidgetAssigneesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("assignees", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Award emoji widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder awardEmoji(Consumer<WorkItemWidgetAwardEmojiCgBuilder> selection) {
        return $_field("awardEmoji", new WorkItemWidgetAwardEmojiCgBuilder(), selection);
    }

    /**
     * Award emoji widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder awardEmoji(WorkItemWidgetAwardEmojiCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * Award emoji widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder awardEmoji(Consumer<WorkItemWidgetAwardEmojiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", new WorkItemWidgetAwardEmojiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Award emoji widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder awardEmoji(WorkItemWidgetAwardEmojiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("awardEmoji", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder color(Consumer<WorkItemWidgetColorCgBuilder> selection) {
        return $_field("color", new WorkItemWidgetColorCgBuilder(), selection);
    }

    /**
     * Color widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder color(WorkItemWidgetColorCgBuilder selection) {
        return $_field("color", selection);
    }

    /**
     * Color widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder color(Consumer<WorkItemWidgetColorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new WorkItemWidgetColorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Color widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder color(WorkItemWidgetColorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Crm contacts widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder crmContacts(Consumer<WorkItemWidgetCrmContactsCgBuilder> selection) {
        return $_field("crmContacts", new WorkItemWidgetCrmContactsCgBuilder(), selection);
    }

    /**
     * Crm contacts widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder crmContacts(WorkItemWidgetCrmContactsCgBuilder selection) {
        return $_field("crmContacts", selection);
    }

    /**
     * Crm contacts widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder crmContacts(Consumer<WorkItemWidgetCrmContactsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crmContacts", new WorkItemWidgetCrmContactsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Crm contacts widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder crmContacts(WorkItemWidgetCrmContactsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("crmContacts", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current user todos widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder currentUserTodos(Consumer<WorkItemWidgetCurrentUserTodosCgBuilder> selection) {
        return $_field("currentUserTodos", new WorkItemWidgetCurrentUserTodosCgBuilder(), selection);
    }

    /**
     * Current user todos widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder currentUserTodos(WorkItemWidgetCurrentUserTodosCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * Current user todos widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder currentUserTodos(Consumer<WorkItemWidgetCurrentUserTodosCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentUserTodos", new WorkItemWidgetCurrentUserTodosCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current user todos widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder currentUserTodos(WorkItemWidgetCurrentUserTodosCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("currentUserTodos", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom fields widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder customFields(Consumer<WorkItemWidgetCustomFieldsCgBuilder> selection) {
        return $_field("customFields", new WorkItemWidgetCustomFieldsCgBuilder(), selection);
    }

    /**
     * Custom fields widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder customFields(WorkItemWidgetCustomFieldsCgBuilder selection) {
        return $_field("customFields", selection);
    }

    /**
     * Custom fields widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder customFields(Consumer<WorkItemWidgetCustomFieldsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customFields", new WorkItemWidgetCustomFieldsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom fields widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder customFields(WorkItemWidgetCustomFieldsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customFields", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Decision log widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder decisionLog(Consumer<WorkItemWidgetDecisionLogCgBuilder> selection) {
        return $_field("decisionLog", new WorkItemWidgetDecisionLogCgBuilder(), selection);
    }

    /**
     * Decision log widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder decisionLog(WorkItemWidgetDecisionLogCgBuilder selection) {
        return $_field("decisionLog", selection);
    }

    /**
     * Decision log widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder decisionLog(Consumer<WorkItemWidgetDecisionLogCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("decisionLog", new WorkItemWidgetDecisionLogCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Decision log widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder decisionLog(WorkItemWidgetDecisionLogCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("decisionLog", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder description(Consumer<WorkItemWidgetDescriptionCgBuilder> selection) {
        return $_field("description", new WorkItemWidgetDescriptionCgBuilder(), selection);
    }

    /**
     * Description widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder description(WorkItemWidgetDescriptionCgBuilder selection) {
        return $_field("description", selection);
    }

    /**
     * Description widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder description(Consumer<WorkItemWidgetDescriptionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new WorkItemWidgetDescriptionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder description(WorkItemWidgetDescriptionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Designs widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder designs(Consumer<WorkItemWidgetDesignsCgBuilder> selection) {
        return $_field("designs", new WorkItemWidgetDesignsCgBuilder(), selection);
    }

    /**
     * Designs widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder designs(WorkItemWidgetDesignsCgBuilder selection) {
        return $_field("designs", selection);
    }

    /**
     * Designs widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder designs(Consumer<WorkItemWidgetDesignsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designs", new WorkItemWidgetDesignsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Designs widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder designs(WorkItemWidgetDesignsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Development widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder development(Consumer<WorkItemWidgetDevelopmentCgBuilder> selection) {
        return $_field("development", new WorkItemWidgetDevelopmentCgBuilder(), selection);
    }

    /**
     * Development widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder development(WorkItemWidgetDevelopmentCgBuilder selection) {
        return $_field("development", selection);
    }

    /**
     * Development widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder development(Consumer<WorkItemWidgetDevelopmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("development", new WorkItemWidgetDevelopmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Development widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder development(WorkItemWidgetDevelopmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("development", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder emailParticipants(Consumer<WorkItemWidgetEmailParticipantsCgBuilder> selection) {
        return $_field("emailParticipants", new WorkItemWidgetEmailParticipantsCgBuilder(), selection);
    }

    /**
     * Email participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder emailParticipants(WorkItemWidgetEmailParticipantsCgBuilder selection) {
        return $_field("emailParticipants", selection);
    }

    /**
     * Email participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder emailParticipants(Consumer<WorkItemWidgetEmailParticipantsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailParticipants", new WorkItemWidgetEmailParticipantsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder emailParticipants(WorkItemWidgetEmailParticipantsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailParticipants", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder errorTracking(Consumer<WorkItemWidgetErrorTrackingCgBuilder> selection) {
        return $_field("errorTracking", new WorkItemWidgetErrorTrackingCgBuilder(), selection);
    }

    /**
     * Error tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder errorTracking(WorkItemWidgetErrorTrackingCgBuilder selection) {
        return $_field("errorTracking", selection);
    }

    /**
     * Error tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder errorTracking(Consumer<WorkItemWidgetErrorTrackingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorTracking", new WorkItemWidgetErrorTrackingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder errorTracking(WorkItemWidgetErrorTrackingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errorTracking", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationPolicy(Consumer<WorkItemWidgetEscalationPolicyCgBuilder> selection) {
        return $_field("escalationPolicy", new WorkItemWidgetEscalationPolicyCgBuilder(), selection);
    }

    /**
     * Escalation policy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationPolicy(WorkItemWidgetEscalationPolicyCgBuilder selection) {
        return $_field("escalationPolicy", selection);
    }

    /**
     * Escalation policy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationPolicy(Consumer<WorkItemWidgetEscalationPolicyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", new WorkItemWidgetEscalationPolicyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationPolicy(WorkItemWidgetEscalationPolicyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationStatus(Consumer<WorkItemWidgetEscalationStatusCgBuilder> selection) {
        return $_field("escalationStatus", new WorkItemWidgetEscalationStatusCgBuilder(), selection);
    }

    /**
     * Escalation status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationStatus(WorkItemWidgetEscalationStatusCgBuilder selection) {
        return $_field("escalationStatus", selection);
    }

    /**
     * Escalation status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationStatus(Consumer<WorkItemWidgetEscalationStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationStatus", new WorkItemWidgetEscalationStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder escalationStatus(WorkItemWidgetEscalationStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder healthStatus(Consumer<WorkItemWidgetHealthStatusCgBuilder> selection) {
        return $_field("healthStatus", new WorkItemWidgetHealthStatusCgBuilder(), selection);
    }

    /**
     * Health status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder healthStatus(WorkItemWidgetHealthStatusCgBuilder selection) {
        return $_field("healthStatus", selection);
    }

    /**
     * Health status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder healthStatus(Consumer<WorkItemWidgetHealthStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new WorkItemWidgetHealthStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Health status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder healthStatus(WorkItemWidgetHealthStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Hierarchy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder hierarchy(Consumer<WorkItemWidgetHierarchyCgBuilder> selection) {
        return $_field("hierarchy", new WorkItemWidgetHierarchyCgBuilder(), selection);
    }

    /**
     * Hierarchy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder hierarchy(WorkItemWidgetHierarchyCgBuilder selection) {
        return $_field("hierarchy", selection);
    }

    /**
     * Hierarchy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder hierarchy(Consumer<WorkItemWidgetHierarchyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hierarchy", new WorkItemWidgetHierarchyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Hierarchy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder hierarchy(WorkItemWidgetHierarchyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hierarchy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder iteration(Consumer<WorkItemWidgetIterationCgBuilder> selection) {
        return $_field("iteration", new WorkItemWidgetIterationCgBuilder(), selection);
    }

    /**
     * Iteration widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder iteration(WorkItemWidgetIterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Iteration widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder iteration(Consumer<WorkItemWidgetIterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new WorkItemWidgetIterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder iteration(WorkItemWidgetIterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder labels(Consumer<WorkItemWidgetLabelsCgBuilder> selection) {
        return $_field("labels", new WorkItemWidgetLabelsCgBuilder(), selection);
    }

    /**
     * Labels widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder labels(WorkItemWidgetLabelsCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder labels(Consumer<WorkItemWidgetLabelsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labels", new WorkItemWidgetLabelsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder labels(WorkItemWidgetLabelsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("labels", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked items widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedItems(Consumer<WorkItemWidgetLinkedItemsCgBuilder> selection) {
        return $_field("linkedItems", new WorkItemWidgetLinkedItemsCgBuilder(), selection);
    }

    /**
     * Linked items widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedItems(WorkItemWidgetLinkedItemsCgBuilder selection) {
        return $_field("linkedItems", selection);
    }

    /**
     * Linked items widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedItems(Consumer<WorkItemWidgetLinkedItemsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedItems", new WorkItemWidgetLinkedItemsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked items widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedItems(WorkItemWidgetLinkedItemsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedItems", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked resources widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedResources(Consumer<WorkItemWidgetLinkedResourcesCgBuilder> selection) {
        return $_field("linkedResources", new WorkItemWidgetLinkedResourcesCgBuilder(), selection);
    }

    /**
     * Linked resources widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedResources(WorkItemWidgetLinkedResourcesCgBuilder selection) {
        return $_field("linkedResources", selection);
    }

    /**
     * Linked resources widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedResources(Consumer<WorkItemWidgetLinkedResourcesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedResources", new WorkItemWidgetLinkedResourcesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked resources widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder linkedResources(WorkItemWidgetLinkedResourcesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedResources", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder milestone(Consumer<WorkItemWidgetMilestoneCgBuilder> selection) {
        return $_field("milestone", new WorkItemWidgetMilestoneCgBuilder(), selection);
    }

    /**
     * Milestone widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder milestone(WorkItemWidgetMilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder milestone(Consumer<WorkItemWidgetMilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new WorkItemWidgetMilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder milestone(WorkItemWidgetMilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Notes widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notes(Consumer<WorkItemWidgetNotesCgBuilder> selection) {
        return $_field("notes", new WorkItemWidgetNotesCgBuilder(), selection);
    }

    /**
     * Notes widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notes(WorkItemWidgetNotesCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * Notes widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notes(Consumer<WorkItemWidgetNotesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notes", new WorkItemWidgetNotesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Notes widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notes(WorkItemWidgetNotesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Notifications widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notifications(Consumer<WorkItemWidgetNotificationsCgBuilder> selection) {
        return $_field("notifications", new WorkItemWidgetNotificationsCgBuilder(), selection);
    }

    /**
     * Notifications widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notifications(WorkItemWidgetNotificationsCgBuilder selection) {
        return $_field("notifications", selection);
    }

    /**
     * Notifications widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notifications(Consumer<WorkItemWidgetNotificationsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notifications", new WorkItemWidgetNotificationsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Notifications widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder notifications(WorkItemWidgetNotificationsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("notifications", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder participants(Consumer<WorkItemWidgetParticipantsCgBuilder> selection) {
        return $_field("participants", new WorkItemWidgetParticipantsCgBuilder(), selection);
    }

    /**
     * Participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder participants(WorkItemWidgetParticipantsCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * Participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder participants(Consumer<WorkItemWidgetParticipantsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("participants", new WorkItemWidgetParticipantsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Participants widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder participants(WorkItemWidgetParticipantsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("participants", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Progress widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder progress(Consumer<WorkItemWidgetProgressCgBuilder> selection) {
        return $_field("progress", new WorkItemWidgetProgressCgBuilder(), selection);
    }

    /**
     * Progress widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder progress(WorkItemWidgetProgressCgBuilder selection) {
        return $_field("progress", selection);
    }

    /**
     * Progress widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder progress(Consumer<WorkItemWidgetProgressCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("progress", new WorkItemWidgetProgressCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Progress widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder progress(WorkItemWidgetProgressCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("progress", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirement legacy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder requirementLegacy(Consumer<WorkItemWidgetRequirementLegacyCgBuilder> selection) {
        return $_field("requirementLegacy", new WorkItemWidgetRequirementLegacyCgBuilder(), selection);
    }

    /**
     * Requirement legacy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder requirementLegacy(WorkItemWidgetRequirementLegacyCgBuilder selection) {
        return $_field("requirementLegacy", selection);
    }

    /**
     * Requirement legacy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder requirementLegacy(Consumer<WorkItemWidgetRequirementLegacyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementLegacy", new WorkItemWidgetRequirementLegacyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirement legacy widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder requirementLegacy(WorkItemWidgetRequirementLegacyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirementLegacy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder severity(Consumer<WorkItemWidgetSeverityCgBuilder> selection) {
        return $_field("severity", new WorkItemWidgetSeverityCgBuilder(), selection);
    }

    /**
     * Severity widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder severity(WorkItemWidgetSeverityCgBuilder selection) {
        return $_field("severity", selection);
    }

    /**
     * Severity widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder severity(Consumer<WorkItemWidgetSeverityCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new WorkItemWidgetSeverityCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder severity(WorkItemWidgetSeverityCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start and due date widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder startAndDueDate(Consumer<WorkItemWidgetStartAndDueDateCgBuilder> selection) {
        return $_field("startAndDueDate", new WorkItemWidgetStartAndDueDateCgBuilder(), selection);
    }

    /**
     * Start and due date widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder startAndDueDate(WorkItemWidgetStartAndDueDateCgBuilder selection) {
        return $_field("startAndDueDate", selection);
    }

    /**
     * Start and due date widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder startAndDueDate(Consumer<WorkItemWidgetStartAndDueDateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startAndDueDate", new WorkItemWidgetStartAndDueDateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start and due date widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder startAndDueDate(WorkItemWidgetStartAndDueDateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startAndDueDate", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder status(Consumer<WorkItemWidgetStatusCgBuilder> selection) {
        return $_field("status", new WorkItemWidgetStatusCgBuilder(), selection);
    }

    /**
     * Status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder status(WorkItemWidgetStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder status(Consumer<WorkItemWidgetStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemWidgetStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder status(WorkItemWidgetStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test reports widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder testReports(Consumer<WorkItemWidgetTestReportsCgBuilder> selection) {
        return $_field("testReports", new WorkItemWidgetTestReportsCgBuilder(), selection);
    }

    /**
     * Test reports widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder testReports(WorkItemWidgetTestReportsCgBuilder selection) {
        return $_field("testReports", selection);
    }

    /**
     * Test reports widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder testReports(Consumer<WorkItemWidgetTestReportsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("testReports", new WorkItemWidgetTestReportsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Test reports widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder testReports(WorkItemWidgetTestReportsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("testReports", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder timeTracking(Consumer<WorkItemWidgetTimeTrackingCgBuilder> selection) {
        return $_field("timeTracking", new WorkItemWidgetTimeTrackingCgBuilder(), selection);
    }

    /**
     * Time tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder timeTracking(WorkItemWidgetTimeTrackingCgBuilder selection) {
        return $_field("timeTracking", selection);
    }

    /**
     * Time tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder timeTracking(Consumer<WorkItemWidgetTimeTrackingCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeTracking", new WorkItemWidgetTimeTrackingCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time tracking widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder timeTracking(WorkItemWidgetTimeTrackingCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeTracking", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder verificationStatus(Consumer<WorkItemWidgetVerificationStatusCgBuilder> selection) {
        return $_field("verificationStatus", new WorkItemWidgetVerificationStatusCgBuilder(), selection);
    }

    /**
     * Verification status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder verificationStatus(WorkItemWidgetVerificationStatusCgBuilder selection) {
        return $_field("verificationStatus", selection);
    }

    /**
     * Verification status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder verificationStatus(Consumer<WorkItemWidgetVerificationStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", new WorkItemWidgetVerificationStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Verification status widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder verificationStatus(WorkItemWidgetVerificationStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verificationStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerabilities widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder vulnerabilities(Consumer<WorkItemWidgetVulnerabilitiesCgBuilder> selection) {
        return $_field("vulnerabilities", new WorkItemWidgetVulnerabilitiesCgBuilder(), selection);
    }

    /**
     * Vulnerabilities widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder vulnerabilities(WorkItemWidgetVulnerabilitiesCgBuilder selection) {
        return $_field("vulnerabilities", selection);
    }

    /**
     * Vulnerabilities widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder vulnerabilities(Consumer<WorkItemWidgetVulnerabilitiesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilities", new WorkItemWidgetVulnerabilitiesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerabilities widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder vulnerabilities(WorkItemWidgetVulnerabilitiesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilities", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder weight(Consumer<WorkItemWidgetWeightCgBuilder> selection) {
        return $_field("weight", new WorkItemWidgetWeightCgBuilder(), selection);
    }

    /**
     * Weight widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder weight(WorkItemWidgetWeightCgBuilder selection) {
        return $_field("weight", selection);
    }

    /**
     * Weight widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder weight(Consumer<WorkItemWidgetWeightCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new WorkItemWidgetWeightCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight widget of the work item. Returns `null` if the widget is not available for the work item.
     */
    public WorkItemFeaturesCgBuilder weight(WorkItemWidgetWeightCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
