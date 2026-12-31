package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Relationship between an epic and an issue
 */
public class EpicIssueCgBuilder extends CgTypeBuilder<EpicIssueCgBuilder> {

    public EpicIssueCgBuilder() {
        super("EpicIssue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EpicIssueCgBuilder $_addAllFields() {
        $_field("blocked");
        $_field("blockedByCount");
        $_field("blockingCount");
        $_field("closedAt");
        $_field("confidential");
        $_field("createNoteEmail");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("discussionLocked");
        $_field("downvotes");
        $_field("dueDate");
        $_field("emailsEnabled");
        $_field("epicIssueId");
        $_field("escalationStatus");
        $_field("externalAuthor");
        $_field("hasEpic");
        $_field("healthStatus");
        $_field("hidden");
        $_field("humanTimeEstimate");
        $_field("humanTotalTimeSpent");
        $_field("id");
        $_field("iid");
        $_field("mergeRequestsCount");
        $_field("moved");
        $_field("name");
        $_field("projectId");
        $_field("reference");
        $_field("relationPath");
        $_field("relativePosition");
        $_field("severity");
        $_field("slaDueAt");
        $_field("startDate");
        $_field("state");
        $_field("statusPagePublishedIncident");
        $_field("subscribed");
        $_field("timeEstimate");
        $_field("title");
        $_field("titleHtml");
        $_field("totalTimeSpent");
        $_field("type");
        $_field("updatedAt");
        $_field("upvotes");
        $_field("userDiscussionsCount");
        $_field("userNotesCount");
        $_field("webPath");
        $_field("webUrl");
        $_field("weight");
        return this;
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public EpicIssueCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public EpicIssueCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_field("alertManagementAlert", selection);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public EpicIssueCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public EpicIssueCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertManagementAlert", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public EpicIssueCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public EpicIssueCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection) {
        return $_field("alertManagementAlerts", selection);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public EpicIssueCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public EpicIssueCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * Assignees of the issue.
     */
    public EpicIssueCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Assignees of the issue.
     */
    public EpicIssueCgBuilder assignees(UserCoreConnectionCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees of the issue.
     */
    public EpicIssueCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection, new AssigneesArgs(), options);
    }

    /**
     * Assignees of the issue.
     */
    public EpicIssueCgBuilder assignees(UserCoreConnectionCgBuilder selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", selection, new AssigneesArgs(), options);
    }

    /**
     * User that created the issue.
     */
    public EpicIssueCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the issue.
     */
    public EpicIssueCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the issue.
     */
    public EpicIssueCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the issue.
     */
    public EpicIssueCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public EpicIssueCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public EpicIssueCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection) {
        return $_field("availableQuickActions", selection);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public EpicIssueCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public EpicIssueCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the issue is blocked.
     */
    public EpicIssueCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Indicates the issue is blocked.
     */
    public EpicIssueCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByCount() {
        return $_field("blockedByCount");
    }

    /**
     * Count of issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedByCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByIssues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("blockedByIssues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByIssues(IssueConnectionCgBuilder selection) {
        return $_field("blockedByIssues", selection);
    }

    /**
     * Issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByIssues(Consumer<IssueConnectionCgBuilder> selection, Consumer<BlockedByIssuesArgs> options) {
        return $_field("blockedByIssues", new IssueConnectionCgBuilder(), selection, new BlockedByIssuesArgs(), options);
    }

    /**
     * Issues blocking the issue.
     */
    public EpicIssueCgBuilder blockedByIssues(IssueConnectionCgBuilder selection, Consumer<BlockedByIssuesArgs> options) {
        return $_field("blockedByIssues", selection, new BlockedByIssuesArgs(), options);
    }

    /**
     * Count of issues the issue is blocking.
     */
    public EpicIssueCgBuilder blockingCount() {
        return $_field("blockingCount");
    }

    /**
     * Count of issues the issue is blocking.
     */
    public EpicIssueCgBuilder blockingCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public EpicIssueCgBuilder closedAsDuplicateOf(Consumer<IssueCgBuilder> selection) {
        return $_field("closedAsDuplicateOf", new IssueCgBuilder(), selection);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public EpicIssueCgBuilder closedAsDuplicateOf(IssueCgBuilder selection) {
        return $_field("closedAsDuplicateOf", selection);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public EpicIssueCgBuilder closedAsDuplicateOf(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAsDuplicateOf", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public EpicIssueCgBuilder closedAsDuplicateOf(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAsDuplicateOf", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was closed.
     */
    public EpicIssueCgBuilder closedAt() {
        return $_field("closedAt");
    }

    /**
     * Timestamp of when the issue was closed.
     */
    public EpicIssueCgBuilder closedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public EpicIssueCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public EpicIssueCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public EpicIssueCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public EpicIssueCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Indicates the issue is confidential.
     */
    public EpicIssueCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Indicates the issue is confidential.
     */
    public EpicIssueCgBuilder confidential(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidential", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User specific email address for the issue.
     */
    public EpicIssueCgBuilder createNoteEmail() {
        return $_field("createNoteEmail");
    }

    /**
     * User specific email address for the issue.
     */
    public EpicIssueCgBuilder createNoteEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNoteEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was created.
     */
    public EpicIssueCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the issue was created.
     */
    public EpicIssueCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public EpicIssueCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public EpicIssueCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public EpicIssueCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public EpicIssueCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public EpicIssueCgBuilder customerRelationsContacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection) {
        return $_field("customerRelationsContacts", new CustomerRelationsContactConnectionCgBuilder(), selection);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public EpicIssueCgBuilder customerRelationsContacts(CustomerRelationsContactConnectionCgBuilder selection) {
        return $_field("customerRelationsContacts", selection);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public EpicIssueCgBuilder customerRelationsContacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection, Consumer<CustomerRelationsContactsArgs> options) {
        return $_field("customerRelationsContacts", new CustomerRelationsContactConnectionCgBuilder(), selection, new CustomerRelationsContactsArgs(), options);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public EpicIssueCgBuilder customerRelationsContacts(CustomerRelationsContactConnectionCgBuilder selection, Consumer<CustomerRelationsContactsArgs> options) {
        return $_field("customerRelationsContacts", selection, new CustomerRelationsContactsArgs(), options);
    }

    /**
     * Description of the issue.
     */
    public EpicIssueCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the issue.
     */
    public EpicIssueCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public EpicIssueCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public EpicIssueCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public EpicIssueCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public EpicIssueCgBuilder designCollection(DesignCollectionCgBuilder selection) {
        return $_field("designCollection", selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public EpicIssueCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public EpicIssueCgBuilder designCollection(DesignCollectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates discussion is locked on the issue.
     */
    public EpicIssueCgBuilder discussionLocked() {
        return $_field("discussionLocked");
    }

    /**
     * Indicates discussion is locked on the issue.
     */
    public EpicIssueCgBuilder discussionLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public EpicIssueCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public EpicIssueCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public EpicIssueCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public EpicIssueCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Number of downvotes the issue has received.
     */
    public EpicIssueCgBuilder downvotes() {
        return $_field("downvotes");
    }

    /**
     * Number of downvotes the issue has received.
     */
    public EpicIssueCgBuilder downvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Due date of the issue.
     */
    public EpicIssueCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date of the issue.
     */
    public EpicIssueCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `true` if email notifications are disabled. Deprecated in GitLab 16.3: Use `emails_enabled`.
     *
     * @deprecated Use `emails_enabled`. Deprecated in GitLab 16.3.
     */
    @Deprecated
    public EpicIssueCgBuilder emailsDisabled() {
        return $_field("emailsDisabled");
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `true` if email notifications are disabled. Deprecated in GitLab 16.3: Use `emails_enabled`.
     *
     * @deprecated Use `emails_enabled`. Deprecated in GitLab 16.3.
     */
    @Deprecated
    public EpicIssueCgBuilder emailsDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `false` if email notifications are disabled.
     */
    public EpicIssueCgBuilder emailsEnabled() {
        return $_field("emailsEnabled");
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `false` if email notifications are disabled.
     */
    public EpicIssueCgBuilder emailsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public EpicIssueCgBuilder epic(Consumer<EpicCgBuilder> selection) {
        return $_field("epic", new EpicCgBuilder(), selection);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public EpicIssueCgBuilder epic(EpicCgBuilder selection) {
        return $_field("epic", selection);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public EpicIssueCgBuilder epic(Consumer<EpicCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epic", new EpicCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public EpicIssueCgBuilder epic(EpicCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epic", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the epic-issue relation.
     */
    public EpicIssueCgBuilder epicIssueId() {
        return $_field("epicIssueId");
    }

    /**
     * ID of the epic-issue relation.
     */
    public EpicIssueCgBuilder epicIssueId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epicIssueId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public EpicIssueCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public EpicIssueCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection) {
        return $_field("escalationPolicy", selection);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public EpicIssueCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public EpicIssueCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation status of the issue.
     */
    public EpicIssueCgBuilder escalationStatus() {
        return $_field("escalationStatus");
    }

    /**
     * Escalation status of the issue.
     */
    public EpicIssueCgBuilder escalationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated.
     */
    public EpicIssueCgBuilder externalAuthor() {
        return $_field("externalAuthor");
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated.
     */
    public EpicIssueCgBuilder externalAuthor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuthor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the issue belongs to an epic.<br>
     *             Can return true and not show an associated epic when the user has no access to the epic.
     */
    public EpicIssueCgBuilder hasEpic() {
        return $_field("hasEpic");
    }

    /**
     * Indicates if the issue belongs to an epic.<br>
     *             Can return true and not show an associated epic when the user has no access to the epic.
     */
    public EpicIssueCgBuilder hasEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the issue has a parent work item. Introduced in GitLab 16.5: Status: Experiment.
     */
    public EpicIssueCgBuilder hasParent() {
        return $_field("hasParent");
    }

    /**
     * Indicates if the issue has a parent work item. Introduced in GitLab 16.5: Status: Experiment.
     */
    public EpicIssueCgBuilder hasParent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasParent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current health status.
     */
    public EpicIssueCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Current health status.
     */
    public EpicIssueCgBuilder healthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the issue is hidden because the author has been banned.
     */
    public EpicIssueCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates the issue is hidden because the author has been banned.
     */
    public EpicIssueCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable time estimate of the issue.
     */
    public EpicIssueCgBuilder humanTimeEstimate() {
        return $_field("humanTimeEstimate");
    }

    /**
     * Human-readable time estimate of the issue.
     */
    public EpicIssueCgBuilder humanTimeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTimeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable total time reported as spent on the issue.
     */
    public EpicIssueCgBuilder humanTotalTimeSpent() {
        return $_field("humanTotalTimeSpent");
    }

    /**
     * Human-readable total time reported as spent on the issue.
     */
    public EpicIssueCgBuilder humanTotalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTotalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the epic-issue relation.
     */
    public EpicIssueCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the epic-issue relation.
     */
    public EpicIssueCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the issue.
     */
    public EpicIssueCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the issue.
     */
    public EpicIssueCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public EpicIssueCgBuilder issuableResourceLinks(Consumer<IssuableResourceLinkConnectionCgBuilder> selection) {
        return $_field("issuableResourceLinks", new IssuableResourceLinkConnectionCgBuilder(), selection);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public EpicIssueCgBuilder issuableResourceLinks(IssuableResourceLinkConnectionCgBuilder selection) {
        return $_field("issuableResourceLinks", selection);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public EpicIssueCgBuilder issuableResourceLinks(Consumer<IssuableResourceLinkConnectionCgBuilder> selection, Consumer<IssuableResourceLinksArgs> options) {
        return $_field("issuableResourceLinks", new IssuableResourceLinkConnectionCgBuilder(), selection, new IssuableResourceLinksArgs(), options);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public EpicIssueCgBuilder issuableResourceLinks(IssuableResourceLinkConnectionCgBuilder selection, Consumer<IssuableResourceLinksArgs> options) {
        return $_field("issuableResourceLinks", selection, new IssuableResourceLinksArgs(), options);
    }

    /**
     * Iteration of the issue.
     */
    public EpicIssueCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Iteration of the issue.
     */
    public EpicIssueCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Iteration of the issue.
     */
    public EpicIssueCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration of the issue.
     */
    public EpicIssueCgBuilder iteration(IterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels of the issue.
     */
    public EpicIssueCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels of the issue.
     */
    public EpicIssueCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels of the issue.
     */
    public EpicIssueCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels of the issue.
     */
    public EpicIssueCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public EpicIssueCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public EpicIssueCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection) {
        return $_field("linkedWorkItems", selection);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public EpicIssueCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public EpicIssueCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Number of merge requests that close the issue on merge.
     */
    public EpicIssueCgBuilder mergeRequestsCount() {
        return $_field("mergeRequestsCount");
    }

    /**
     * Number of merge requests that close the issue on merge.
     */
    public EpicIssueCgBuilder mergeRequestsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metric images associated to the issue.
     */
    public EpicIssueCgBuilder metricImages(Consumer<MetricImageCgBuilder> selection) {
        return $_field("metricImages", new MetricImageCgBuilder(), selection);
    }

    /**
     * Metric images associated to the issue.
     */
    public EpicIssueCgBuilder metricImages(MetricImageCgBuilder selection) {
        return $_field("metricImages", selection);
    }

    /**
     * Metric images associated to the issue.
     */
    public EpicIssueCgBuilder metricImages(Consumer<MetricImageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricImages", new MetricImageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metric images associated to the issue.
     */
    public EpicIssueCgBuilder metricImages(MetricImageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricImages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the issue.
     */
    public EpicIssueCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Milestone of the issue.
     */
    public EpicIssueCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone of the issue.
     */
    public EpicIssueCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the issue.
     */
    public EpicIssueCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if issue got moved from other project.
     */
    public EpicIssueCgBuilder moved() {
        return $_field("moved");
    }

    /**
     * Indicates if issue got moved from other project.
     */
    public EpicIssueCgBuilder moved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public EpicIssueCgBuilder movedTo(Consumer<IssueCgBuilder> selection) {
        return $_field("movedTo", new IssueCgBuilder(), selection);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public EpicIssueCgBuilder movedTo(IssueCgBuilder selection) {
        return $_field("movedTo", selection);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public EpicIssueCgBuilder movedTo(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("movedTo", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public EpicIssueCgBuilder movedTo(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("movedTo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public EpicIssueCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public EpicIssueCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public EpicIssueCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public EpicIssueCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public EpicIssueCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public EpicIssueCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * List of participants in the issue.
     */
    public EpicIssueCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of participants in the issue.
     */
    public EpicIssueCgBuilder participants(UserCoreConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * List of participants in the issue.
     */
    public EpicIssueCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * List of participants in the issue.
     */
    public EpicIssueCgBuilder participants(UserCoreConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * ID of the issue project.
     */
    public EpicIssueCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the issue project.
     */
    public EpicIssueCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal reference of the issue. Returned in shortened format by default.
     */
    public EpicIssueCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Internal reference of the issue. Returned in shortened format by default.
     */
    public EpicIssueCgBuilder reference(Consumer<ReferenceArgs> options) {
        return $_field("reference", new ReferenceArgs(), options);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public EpicIssueCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public EpicIssueCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("relatedMergeRequests", selection);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public EpicIssueCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public EpicIssueCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public EpicIssueCgBuilder relatedVulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("relatedVulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public EpicIssueCgBuilder relatedVulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("relatedVulnerabilities", selection);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public EpicIssueCgBuilder relatedVulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public EpicIssueCgBuilder relatedVulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * URI path of the epic-issue relation.
     */
    public EpicIssueCgBuilder relationPath() {
        return $_field("relationPath");
    }

    /**
     * URI path of the epic-issue relation.
     */
    public EpicIssueCgBuilder relationPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relationPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative position of the issue (used for positioning in epic tree and issue boards).
     */
    public EpicIssueCgBuilder relativePosition() {
        return $_field("relativePosition");
    }

    /**
     * Relative position of the issue (used for positioning in epic tree and issue boards).
     */
    public EpicIssueCgBuilder relativePosition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relativePosition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity level of the incident.
     */
    public EpicIssueCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity level of the incident.
     */
    public EpicIssueCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue SLA expires.
     */
    public EpicIssueCgBuilder slaDueAt() {
        return $_field("slaDueAt");
    }

    /**
     * Timestamp of when the issue SLA expires.
     */
    public EpicIssueCgBuilder slaDueAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slaDueAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the issue.
     */
    public EpicIssueCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the issue.
     */
    public EpicIssueCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the issue.
     */
    public EpicIssueCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the issue.
     */
    public EpicIssueCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public EpicIssueCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public EpicIssueCgBuilder status(WorkItemStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public EpicIssueCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public EpicIssueCgBuilder status(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether an issue is published to the status page.
     */
    public EpicIssueCgBuilder statusPagePublishedIncident() {
        return $_field("statusPagePublishedIncident");
    }

    /**
     * Indicates whether an issue is published to the status page.
     */
    public EpicIssueCgBuilder statusPagePublishedIncident(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusPagePublishedIncident", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the currently logged in user is subscribed to the issue.
     */
    public EpicIssueCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Indicates the currently logged in user is subscribed to the issue.
     */
    public EpicIssueCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the issue.
     */
    public EpicIssueCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection);
    }

    /**
     * Task completion status of the issue.
     */
    public EpicIssueCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection) {
        return $_field("taskCompletionStatus", selection);
    }

    /**
     * Task completion status of the issue.
     */
    public EpicIssueCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the issue.
     */
    public EpicIssueCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time estimate of the issue.
     */
    public EpicIssueCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Time estimate of the issue.
     */
    public EpicIssueCgBuilder timeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelogs on the issue.
     */
    public EpicIssueCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Timelogs on the issue.
     */
    public EpicIssueCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Timelogs on the issue.
     */
    public EpicIssueCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Timelogs on the issue.
     */
    public EpicIssueCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Title of the issue.
     */
    public EpicIssueCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the issue.
     */
    public EpicIssueCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public EpicIssueCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public EpicIssueCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total time (in seconds) reported as spent on the issue.
     */
    public EpicIssueCgBuilder totalTimeSpent() {
        return $_field("totalTimeSpent");
    }

    /**
     * Total time (in seconds) reported as spent on the issue.
     */
    public EpicIssueCgBuilder totalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the issue.
     */
    public EpicIssueCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the issue.
     */
    public EpicIssueCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was last updated.
     */
    public EpicIssueCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the issue was last updated.
     */
    public EpicIssueCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the issue.
     */
    public EpicIssueCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that last updated the issue.
     */
    public EpicIssueCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User that last updated the issue.
     */
    public EpicIssueCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the issue.
     */
    public EpicIssueCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of upvotes the issue has received.
     */
    public EpicIssueCgBuilder upvotes() {
        return $_field("upvotes");
    }

    /**
     * Number of upvotes the issue has received.
     */
    public EpicIssueCgBuilder upvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions in the issue.
     */
    public EpicIssueCgBuilder userDiscussionsCount() {
        return $_field("userDiscussionsCount");
    }

    /**
     * Number of user discussions in the issue.
     */
    public EpicIssueCgBuilder userDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user notes of the issue.
     */
    public EpicIssueCgBuilder userNotesCount() {
        return $_field("userNotesCount");
    }

    /**
     * Number of user notes of the issue.
     */
    public EpicIssueCgBuilder userNotesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userNotesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public EpicIssueCgBuilder userPermissions(Consumer<IssuePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new IssuePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public EpicIssueCgBuilder userPermissions(IssuePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public EpicIssueCgBuilder userPermissions(Consumer<IssuePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new IssuePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public EpicIssueCgBuilder userPermissions(IssuePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the issue.
     */
    public EpicIssueCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the issue.
     */
    public EpicIssueCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the issue.
     */
    public EpicIssueCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the issue.
     */
    public EpicIssueCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight of the issue.
     */
    public EpicIssueCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight of the issue.
     */
    public EpicIssueCgBuilder weight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the issue.
     */
    public EpicIssueCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Type assigned to the issue.
     */
    public EpicIssueCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Type assigned to the issue.
     */
    public EpicIssueCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the issue.
     */
    public EpicIssueCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>alertManagementAlerts</code>. The required ones are always parameters of the method.
     */
    public static class AlertManagementAlertsArgs extends CgFieldBuilder<AlertManagementAlertsArgs> {

        public AlertManagementAlertsArgs $_addAllArgs() {
            $_arg("iid");
            $_arg("statuses");
            $_arg("sort");
            $_arg("domain");
            $_arg("search");
            $_arg("assigneeUsername");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertsArgs iid() {
            return $_arg("iid");
        }

        /**
         * IID of the alert. For example, "1".
         */
        public AlertManagementAlertsArgs iid(Consumer<CgArgBuilder> options) {
            return $_arg("iid", options);
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Alerts with the specified statues. For example, `[TRIGGERED]`.
         */
        public AlertManagementAlertsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort alerts by the criteria.
         */
        public AlertManagementAlertsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertsArgs domain() {
            return $_arg("domain");
        }

        /**
         * Filter query for given domain.
         */
        public AlertManagementAlertsArgs domain(Consumer<CgArgBuilder> options) {
            return $_arg("domain", options);
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title, description, service, or monitoring_tool.
         */
        public AlertManagementAlertsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of a user assigned to the issue.
         */
        public AlertManagementAlertsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementAlertsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AlertManagementAlertsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementAlertsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AlertManagementAlertsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementAlertsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AlertManagementAlertsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementAlertsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AlertManagementAlertsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>assignees</code>. The required ones are always parameters of the method.
     */
    public static class AssigneesArgs extends CgFieldBuilder<AssigneesArgs> {

        public AssigneesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>blockedByIssues</code>. The required ones are always parameters of the method.
     */
    public static class BlockedByIssuesArgs extends CgFieldBuilder<BlockedByIssuesArgs> {

        public BlockedByIssuesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlockedByIssuesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public BlockedByIssuesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlockedByIssuesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public BlockedByIssuesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlockedByIssuesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public BlockedByIssuesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlockedByIssuesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public BlockedByIssuesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commenters</code>. The required ones are always parameters of the method.
     */
    public static class CommentersArgs extends CgFieldBuilder<CommentersArgs> {

        public CommentersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommentersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommentersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommentersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommentersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>currentUserTodos</code>. The required ones are always parameters of the method.
     */
    public static class CurrentUserTodosArgs extends CgFieldBuilder<CurrentUserTodosArgs> {

        public CurrentUserTodosArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            $_arg("state");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CurrentUserTodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CurrentUserTodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CurrentUserTodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CurrentUserTodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the to-do items.
         */
        public CurrentUserTodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }
    }

    /**
     * Arguments of <code>customerRelationsContacts</code>. The required ones are always parameters of the method.
     */
    public static class CustomerRelationsContactsArgs extends CgFieldBuilder<CustomerRelationsContactsArgs> {

        public CustomerRelationsContactsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomerRelationsContactsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CustomerRelationsContactsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomerRelationsContactsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CustomerRelationsContactsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomerRelationsContactsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CustomerRelationsContactsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomerRelationsContactsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CustomerRelationsContactsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>discussions</code>. The required ones are always parameters of the method.
     */
    public static class DiscussionsArgs extends CgFieldBuilder<DiscussionsArgs> {

        public DiscussionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DiscussionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DiscussionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>issuableResourceLinks</code>. The required ones are always parameters of the method.
     */
    public static class IssuableResourceLinksArgs extends CgFieldBuilder<IssuableResourceLinksArgs> {

        public IssuableResourceLinksArgs $_addAllArgs() {
            $_arg("incidentId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * ID of the incident.
         */
        public IssuableResourceLinksArgs incidentId() {
            return $_arg("incidentId");
        }

        /**
         * ID of the incident.
         */
        public IssuableResourceLinksArgs incidentId(Consumer<CgArgBuilder> options) {
            return $_arg("incidentId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuableResourceLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public IssuableResourceLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuableResourceLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public IssuableResourceLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuableResourceLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public IssuableResourceLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuableResourceLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public IssuableResourceLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>labels</code>. The required ones are always parameters of the method.
     */
    public static class LabelsArgs extends CgFieldBuilder<LabelsArgs> {

        public LabelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LabelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LabelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LabelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LabelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>linkedWorkItems</code>. The required ones are always parameters of the method.
     */
    public static class LinkedWorkItemsArgs extends CgFieldBuilder<LinkedWorkItemsArgs> {

        public LinkedWorkItemsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedWorkItemsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter by link type. Supported values: RELATED, BLOCKED_BY, and BLOCKS. Returns all types if omitted.
         */
        public LinkedWorkItemsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedWorkItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinkedWorkItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedWorkItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinkedWorkItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedWorkItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinkedWorkItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedWorkItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinkedWorkItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>notes</code>. The required ones are always parameters of the method.
     */
    public static class NotesArgs extends CgFieldBuilder<NotesArgs> {

        public NotesArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter() {
            return $_arg("filter");
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public NotesArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NotesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NotesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NotesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NotesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>participants</code>. The required ones are always parameters of the method.
     */
    public static class ParticipantsArgs extends CgFieldBuilder<ParticipantsArgs> {

        public ParticipantsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>reference</code>. The required ones are always parameters of the method.
     */
    public static class ReferenceArgs extends CgFieldBuilder<ReferenceArgs> {

        public ReferenceArgs $_addAllArgs() {
            $_arg("full");
            return this;
        }

        /**
         * Boolean option specifying whether the reference should be returned in full.
         */
        public ReferenceArgs full() {
            return $_arg("full");
        }

        /**
         * Boolean option specifying whether the reference should be returned in full.
         */
        public ReferenceArgs full(Consumer<CgArgBuilder> options) {
            return $_arg("full", options);
        }
    }

    /**
     * Arguments of <code>relatedMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class RelatedMergeRequestsArgs extends CgFieldBuilder<RelatedMergeRequestsArgs> {

        public RelatedMergeRequestsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>relatedVulnerabilities</code>. The required ones are always parameters of the method.
     */
    public static class RelatedVulnerabilitiesArgs extends CgFieldBuilder<RelatedVulnerabilitiesArgs> {

        public RelatedVulnerabilitiesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedVulnerabilitiesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RelatedVulnerabilitiesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedVulnerabilitiesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RelatedVulnerabilitiesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RelatedVulnerabilitiesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>timelogs</code>. The required ones are always parameters of the method.
     */
    public static class TimelogsArgs extends CgFieldBuilder<TimelogsArgs> {

        public TimelogsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelogsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelogsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelogsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelogsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
