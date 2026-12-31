package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemWidgetCgBuilder extends CgTypeBuilder<WorkItemWidgetCgBuilder> {

    public WorkItemWidgetCgBuilder() {
        super("WorkItemWidget");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAgentPlan(Consumer<WorkItemWidgetAgentPlanCgBuilder> selection) {
        return $_on(new WorkItemWidgetAgentPlanCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAgentPlan(WorkItemWidgetAgentPlanCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAiSession(Consumer<WorkItemWidgetAiSessionCgBuilder> selection) {
        return $_on(new WorkItemWidgetAiSessionCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAiSession(WorkItemWidgetAiSessionCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAssignees(Consumer<WorkItemWidgetAssigneesCgBuilder> selection) {
        return $_on(new WorkItemWidgetAssigneesCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAssignees(WorkItemWidgetAssigneesCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAwardEmoji(Consumer<WorkItemWidgetAwardEmojiCgBuilder> selection) {
        return $_on(new WorkItemWidgetAwardEmojiCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetAwardEmoji(WorkItemWidgetAwardEmojiCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetColor(Consumer<WorkItemWidgetColorCgBuilder> selection) {
        return $_on(new WorkItemWidgetColorCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetColor(WorkItemWidgetColorCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCrmContacts(Consumer<WorkItemWidgetCrmContactsCgBuilder> selection) {
        return $_on(new WorkItemWidgetCrmContactsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCrmContacts(WorkItemWidgetCrmContactsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCurrentUserTodos(Consumer<WorkItemWidgetCurrentUserTodosCgBuilder> selection) {
        return $_on(new WorkItemWidgetCurrentUserTodosCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCurrentUserTodos(WorkItemWidgetCurrentUserTodosCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCustomFields(Consumer<WorkItemWidgetCustomFieldsCgBuilder> selection) {
        return $_on(new WorkItemWidgetCustomFieldsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetCustomFields(WorkItemWidgetCustomFieldsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDecisionLog(Consumer<WorkItemWidgetDecisionLogCgBuilder> selection) {
        return $_on(new WorkItemWidgetDecisionLogCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDecisionLog(WorkItemWidgetDecisionLogCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDescription(Consumer<WorkItemWidgetDescriptionCgBuilder> selection) {
        return $_on(new WorkItemWidgetDescriptionCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDescription(WorkItemWidgetDescriptionCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDesigns(Consumer<WorkItemWidgetDesignsCgBuilder> selection) {
        return $_on(new WorkItemWidgetDesignsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDesigns(WorkItemWidgetDesignsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDevelopment(Consumer<WorkItemWidgetDevelopmentCgBuilder> selection) {
        return $_on(new WorkItemWidgetDevelopmentCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetDevelopment(WorkItemWidgetDevelopmentCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEmailParticipants(Consumer<WorkItemWidgetEmailParticipantsCgBuilder> selection) {
        return $_on(new WorkItemWidgetEmailParticipantsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEmailParticipants(WorkItemWidgetEmailParticipantsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetErrorTracking(Consumer<WorkItemWidgetErrorTrackingCgBuilder> selection) {
        return $_on(new WorkItemWidgetErrorTrackingCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetErrorTracking(WorkItemWidgetErrorTrackingCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEscalationPolicy(Consumer<WorkItemWidgetEscalationPolicyCgBuilder> selection) {
        return $_on(new WorkItemWidgetEscalationPolicyCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEscalationPolicy(WorkItemWidgetEscalationPolicyCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEscalationStatus(Consumer<WorkItemWidgetEscalationStatusCgBuilder> selection) {
        return $_on(new WorkItemWidgetEscalationStatusCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetEscalationStatus(WorkItemWidgetEscalationStatusCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetHealthStatus(Consumer<WorkItemWidgetHealthStatusCgBuilder> selection) {
        return $_on(new WorkItemWidgetHealthStatusCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetHealthStatus(WorkItemWidgetHealthStatusCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetHierarchy(Consumer<WorkItemWidgetHierarchyCgBuilder> selection) {
        return $_on(new WorkItemWidgetHierarchyCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetHierarchy(WorkItemWidgetHierarchyCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetIteration(Consumer<WorkItemWidgetIterationCgBuilder> selection) {
        return $_on(new WorkItemWidgetIterationCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetIteration(WorkItemWidgetIterationCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLabels(Consumer<WorkItemWidgetLabelsCgBuilder> selection) {
        return $_on(new WorkItemWidgetLabelsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLabels(WorkItemWidgetLabelsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLinkedItems(Consumer<WorkItemWidgetLinkedItemsCgBuilder> selection) {
        return $_on(new WorkItemWidgetLinkedItemsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLinkedItems(WorkItemWidgetLinkedItemsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLinkedResources(Consumer<WorkItemWidgetLinkedResourcesCgBuilder> selection) {
        return $_on(new WorkItemWidgetLinkedResourcesCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetLinkedResources(WorkItemWidgetLinkedResourcesCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetMilestone(Consumer<WorkItemWidgetMilestoneCgBuilder> selection) {
        return $_on(new WorkItemWidgetMilestoneCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetMilestone(WorkItemWidgetMilestoneCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetNotes(Consumer<WorkItemWidgetNotesCgBuilder> selection) {
        return $_on(new WorkItemWidgetNotesCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetNotes(WorkItemWidgetNotesCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetNotifications(Consumer<WorkItemWidgetNotificationsCgBuilder> selection) {
        return $_on(new WorkItemWidgetNotificationsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetNotifications(WorkItemWidgetNotificationsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetParticipants(Consumer<WorkItemWidgetParticipantsCgBuilder> selection) {
        return $_on(new WorkItemWidgetParticipantsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetParticipants(WorkItemWidgetParticipantsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetProgress(Consumer<WorkItemWidgetProgressCgBuilder> selection) {
        return $_on(new WorkItemWidgetProgressCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetProgress(WorkItemWidgetProgressCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetRequirementLegacy(Consumer<WorkItemWidgetRequirementLegacyCgBuilder> selection) {
        return $_on(new WorkItemWidgetRequirementLegacyCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetRequirementLegacy(WorkItemWidgetRequirementLegacyCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetSeverity(Consumer<WorkItemWidgetSeverityCgBuilder> selection) {
        return $_on(new WorkItemWidgetSeverityCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetSeverity(WorkItemWidgetSeverityCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetStartAndDueDate(Consumer<WorkItemWidgetStartAndDueDateCgBuilder> selection) {
        return $_on(new WorkItemWidgetStartAndDueDateCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetStartAndDueDate(WorkItemWidgetStartAndDueDateCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetStatus(Consumer<WorkItemWidgetStatusCgBuilder> selection) {
        return $_on(new WorkItemWidgetStatusCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetStatus(WorkItemWidgetStatusCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetTestReports(Consumer<WorkItemWidgetTestReportsCgBuilder> selection) {
        return $_on(new WorkItemWidgetTestReportsCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetTestReports(WorkItemWidgetTestReportsCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetTimeTracking(Consumer<WorkItemWidgetTimeTrackingCgBuilder> selection) {
        return $_on(new WorkItemWidgetTimeTrackingCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetTimeTracking(WorkItemWidgetTimeTrackingCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetVerificationStatus(Consumer<WorkItemWidgetVerificationStatusCgBuilder> selection) {
        return $_on(new WorkItemWidgetVerificationStatusCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetVerificationStatus(WorkItemWidgetVerificationStatusCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetVulnerabilities(Consumer<WorkItemWidgetVulnerabilitiesCgBuilder> selection) {
        return $_on(new WorkItemWidgetVulnerabilitiesCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetVulnerabilities(WorkItemWidgetVulnerabilitiesCgBuilder selection) {
        return $_on(selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetWeight(Consumer<WorkItemWidgetWeightCgBuilder> selection) {
        return $_on(new WorkItemWidgetWeightCgBuilder(), selection);
    }

    public WorkItemWidgetCgBuilder $_onWorkItemWidgetWeight(WorkItemWidgetWeightCgBuilder selection) {
        return $_on(selection);
    }
}
