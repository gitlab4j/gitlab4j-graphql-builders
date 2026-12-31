package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class IssueCgBuilder extends CgTypeBuilder<IssueCgBuilder> {

    public IssueCgBuilder() {
        super("Issue");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public IssueCgBuilder $_addAllFields() {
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
    public IssueCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public IssueCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_field("alertManagementAlert", selection);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public IssueCgBuilder alertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertManagementAlert", new AlertManagementAlertCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert associated to the issue. Deprecated in GitLab 15.6: Use `alert_management_alerts`.
     *
     * @deprecated Use `alert_management_alerts`. Deprecated in GitLab 15.6.
     */
    @Deprecated
    public IssueCgBuilder alertManagementAlert(AlertManagementAlertCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertManagementAlert", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public IssueCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public IssueCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection) {
        return $_field("alertManagementAlerts", selection);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public IssueCgBuilder alertManagementAlerts(Consumer<AlertManagementAlertConnectionCgBuilder> selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", new AlertManagementAlertConnectionCgBuilder(), selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * Alert Management alerts associated to this issue.
     */
    public IssueCgBuilder alertManagementAlerts(AlertManagementAlertConnectionCgBuilder selection, Consumer<AlertManagementAlertsArgs> options) {
        return $_field("alertManagementAlerts", selection, new AlertManagementAlertsArgs(), options);
    }

    /**
     * Assignees of the issue.
     */
    public IssueCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Assignees of the issue.
     */
    public IssueCgBuilder assignees(UserCoreConnectionCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees of the issue.
     */
    public IssueCgBuilder assignees(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", new UserCoreConnectionCgBuilder(), selection, new AssigneesArgs(), options);
    }

    /**
     * Assignees of the issue.
     */
    public IssueCgBuilder assignees(UserCoreConnectionCgBuilder selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", selection, new AssigneesArgs(), options);
    }

    /**
     * User that created the issue.
     */
    public IssueCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the issue.
     */
    public IssueCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the issue.
     */
    public IssueCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the issue.
     */
    public IssueCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public IssueCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public IssueCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection) {
        return $_field("availableQuickActions", selection);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public IssueCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the issue.
     */
    public IssueCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the issue is blocked.
     */
    public IssueCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Indicates the issue is blocked.
     */
    public IssueCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Count of issues blocking the issue.
     */
    public IssueCgBuilder blockedByCount() {
        return $_field("blockedByCount");
    }

    /**
     * Count of issues blocking the issue.
     */
    public IssueCgBuilder blockedByCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockedByCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issues blocking the issue.
     */
    public IssueCgBuilder blockedByIssues(Consumer<IssueConnectionCgBuilder> selection) {
        return $_field("blockedByIssues", new IssueConnectionCgBuilder(), selection);
    }

    /**
     * Issues blocking the issue.
     */
    public IssueCgBuilder blockedByIssues(IssueConnectionCgBuilder selection) {
        return $_field("blockedByIssues", selection);
    }

    /**
     * Issues blocking the issue.
     */
    public IssueCgBuilder blockedByIssues(Consumer<IssueConnectionCgBuilder> selection, Consumer<BlockedByIssuesArgs> options) {
        return $_field("blockedByIssues", new IssueConnectionCgBuilder(), selection, new BlockedByIssuesArgs(), options);
    }

    /**
     * Issues blocking the issue.
     */
    public IssueCgBuilder blockedByIssues(IssueConnectionCgBuilder selection, Consumer<BlockedByIssuesArgs> options) {
        return $_field("blockedByIssues", selection, new BlockedByIssuesArgs(), options);
    }

    /**
     * Count of issues the issue is blocking.
     */
    public IssueCgBuilder blockingCount() {
        return $_field("blockingCount");
    }

    /**
     * Count of issues the issue is blocking.
     */
    public IssueCgBuilder blockingCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public IssueCgBuilder closedAsDuplicateOf(Consumer<IssueCgBuilder> selection) {
        return $_field("closedAsDuplicateOf", new IssueCgBuilder(), selection);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public IssueCgBuilder closedAsDuplicateOf(IssueCgBuilder selection) {
        return $_field("closedAsDuplicateOf", selection);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public IssueCgBuilder closedAsDuplicateOf(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAsDuplicateOf", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issue the issue was closed as a duplicate of.
     */
    public IssueCgBuilder closedAsDuplicateOf(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAsDuplicateOf", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was closed.
     */
    public IssueCgBuilder closedAt() {
        return $_field("closedAt");
    }

    /**
     * Timestamp of when the issue was closed.
     */
    public IssueCgBuilder closedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public IssueCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public IssueCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public IssueCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public IssueCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Indicates the issue is confidential.
     */
    public IssueCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Indicates the issue is confidential.
     */
    public IssueCgBuilder confidential(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidential", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User specific email address for the issue.
     */
    public IssueCgBuilder createNoteEmail() {
        return $_field("createNoteEmail");
    }

    /**
     * User specific email address for the issue.
     */
    public IssueCgBuilder createNoteEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNoteEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was created.
     */
    public IssueCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the issue was created.
     */
    public IssueCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public IssueCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public IssueCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public IssueCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public IssueCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public IssueCgBuilder customerRelationsContacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection) {
        return $_field("customerRelationsContacts", new CustomerRelationsContactConnectionCgBuilder(), selection);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public IssueCgBuilder customerRelationsContacts(CustomerRelationsContactConnectionCgBuilder selection) {
        return $_field("customerRelationsContacts", selection);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public IssueCgBuilder customerRelationsContacts(Consumer<CustomerRelationsContactConnectionCgBuilder> selection, Consumer<CustomerRelationsContactsArgs> options) {
        return $_field("customerRelationsContacts", new CustomerRelationsContactConnectionCgBuilder(), selection, new CustomerRelationsContactsArgs(), options);
    }

    /**
     * Customer relations contacts of the issue.
     */
    public IssueCgBuilder customerRelationsContacts(CustomerRelationsContactConnectionCgBuilder selection, Consumer<CustomerRelationsContactsArgs> options) {
        return $_field("customerRelationsContacts", selection, new CustomerRelationsContactsArgs(), options);
    }

    /**
     * Description of the issue.
     */
    public IssueCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the issue.
     */
    public IssueCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public IssueCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public IssueCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public IssueCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public IssueCgBuilder designCollection(DesignCollectionCgBuilder selection) {
        return $_field("designCollection", selection);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public IssueCgBuilder designCollection(Consumer<DesignCollectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", new DesignCollectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of design images associated with the issue.
     */
    public IssueCgBuilder designCollection(DesignCollectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("designCollection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates discussion is locked on the issue.
     */
    public IssueCgBuilder discussionLocked() {
        return $_field("discussionLocked");
    }

    /**
     * Indicates discussion is locked on the issue.
     */
    public IssueCgBuilder discussionLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public IssueCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public IssueCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public IssueCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public IssueCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Number of downvotes the issue has received.
     */
    public IssueCgBuilder downvotes() {
        return $_field("downvotes");
    }

    /**
     * Number of downvotes the issue has received.
     */
    public IssueCgBuilder downvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Due date of the issue.
     */
    public IssueCgBuilder dueDate() {
        return $_field("dueDate");
    }

    /**
     * Due date of the issue.
     */
    public IssueCgBuilder dueDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dueDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `true` if email notifications are disabled. Deprecated in GitLab 16.3: Use `emails_enabled`.
     *
     * @deprecated Use `emails_enabled`. Deprecated in GitLab 16.3.
     */
    @Deprecated
    public IssueCgBuilder emailsDisabled() {
        return $_field("emailsDisabled");
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `true` if email notifications are disabled. Deprecated in GitLab 16.3: Use `emails_enabled`.
     *
     * @deprecated Use `emails_enabled`. Deprecated in GitLab 16.3.
     */
    @Deprecated
    public IssueCgBuilder emailsDisabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsDisabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `false` if email notifications are disabled.
     */
    public IssueCgBuilder emailsEnabled() {
        return $_field("emailsEnabled");
    }

    /**
     * Indicates if the parent project or group has email notifications disabled: `false` if email notifications are disabled.
     */
    public IssueCgBuilder emailsEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emailsEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public IssueCgBuilder epic(Consumer<EpicCgBuilder> selection) {
        return $_field("epic", new EpicCgBuilder(), selection);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public IssueCgBuilder epic(EpicCgBuilder selection) {
        return $_field("epic", selection);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public IssueCgBuilder epic(Consumer<EpicCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epic", new EpicCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Epic to which the issue belongs. Deprecated in GitLab 17.5: Replaced by WorkItem type.
     *
     * @deprecated Replaced by WorkItem type. Deprecated in GitLab 17.5.
     */
    @Deprecated
    public IssueCgBuilder epic(EpicCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epic", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public IssueCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public IssueCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection) {
        return $_field("escalationPolicy", selection);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public IssueCgBuilder escalationPolicy(Consumer<EscalationPolicyTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", new EscalationPolicyTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation policy associated with the issue. Available for issues which support escalation.
     */
    public IssueCgBuilder escalationPolicy(EscalationPolicyTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationPolicy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Escalation status of the issue.
     */
    public IssueCgBuilder escalationStatus() {
        return $_field("escalationStatus");
    }

    /**
     * Escalation status of the issue.
     */
    public IssueCgBuilder escalationStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("escalationStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated.
     */
    public IssueCgBuilder externalAuthor() {
        return $_field("externalAuthor");
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated.
     */
    public IssueCgBuilder externalAuthor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuthor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the issue belongs to an epic.<br>
     *             Can return true and not show an associated epic when the user has no access to the epic.
     */
    public IssueCgBuilder hasEpic() {
        return $_field("hasEpic");
    }

    /**
     * Indicates if the issue belongs to an epic.<br>
     *             Can return true and not show an associated epic when the user has no access to the epic.
     */
    public IssueCgBuilder hasEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the issue has a parent work item. Introduced in GitLab 16.5: Status: Experiment.
     */
    public IssueCgBuilder hasParent() {
        return $_field("hasParent");
    }

    /**
     * Indicates if the issue has a parent work item. Introduced in GitLab 16.5: Status: Experiment.
     */
    public IssueCgBuilder hasParent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasParent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Current health status.
     */
    public IssueCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Current health status.
     */
    public IssueCgBuilder healthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the issue is hidden because the author has been banned.
     */
    public IssueCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates the issue is hidden because the author has been banned.
     */
    public IssueCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable time estimate of the issue.
     */
    public IssueCgBuilder humanTimeEstimate() {
        return $_field("humanTimeEstimate");
    }

    /**
     * Human-readable time estimate of the issue.
     */
    public IssueCgBuilder humanTimeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTimeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable total time reported as spent on the issue.
     */
    public IssueCgBuilder humanTotalTimeSpent() {
        return $_field("humanTotalTimeSpent");
    }

    /**
     * Human-readable total time reported as spent on the issue.
     */
    public IssueCgBuilder humanTotalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTotalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the issue.
     */
    public IssueCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the issue.
     */
    public IssueCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the issue.
     */
    public IssueCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the issue.
     */
    public IssueCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public IssueCgBuilder issuableResourceLinks(Consumer<IssuableResourceLinkConnectionCgBuilder> selection) {
        return $_field("issuableResourceLinks", new IssuableResourceLinkConnectionCgBuilder(), selection);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public IssueCgBuilder issuableResourceLinks(IssuableResourceLinkConnectionCgBuilder selection) {
        return $_field("issuableResourceLinks", selection);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public IssueCgBuilder issuableResourceLinks(Consumer<IssuableResourceLinkConnectionCgBuilder> selection, Consumer<IssuableResourceLinksArgs> options) {
        return $_field("issuableResourceLinks", new IssuableResourceLinkConnectionCgBuilder(), selection, new IssuableResourceLinksArgs(), options);
    }

    /**
     * Issuable resource links of the incident issue.
     */
    public IssueCgBuilder issuableResourceLinks(IssuableResourceLinkConnectionCgBuilder selection, Consumer<IssuableResourceLinksArgs> options) {
        return $_field("issuableResourceLinks", selection, new IssuableResourceLinksArgs(), options);
    }

    /**
     * Iteration of the issue.
     */
    public IssueCgBuilder iteration(Consumer<IterationCgBuilder> selection) {
        return $_field("iteration", new IterationCgBuilder(), selection);
    }

    /**
     * Iteration of the issue.
     */
    public IssueCgBuilder iteration(IterationCgBuilder selection) {
        return $_field("iteration", selection);
    }

    /**
     * Iteration of the issue.
     */
    public IssueCgBuilder iteration(Consumer<IterationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", new IterationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Iteration of the issue.
     */
    public IssueCgBuilder iteration(IterationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iteration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels of the issue.
     */
    public IssueCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels of the issue.
     */
    public IssueCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels of the issue.
     */
    public IssueCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels of the issue.
     */
    public IssueCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public IssueCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public IssueCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection) {
        return $_field("linkedWorkItems", selection);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public IssueCgBuilder linkedWorkItems(Consumer<LinkedWorkItemTypeConnectionCgBuilder> selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", new LinkedWorkItemTypeConnectionCgBuilder(), selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Work items linked to the issue. Introduced in GitLab 17.8: Status: Experiment.
     */
    public IssueCgBuilder linkedWorkItems(LinkedWorkItemTypeConnectionCgBuilder selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Number of merge requests that close the issue on merge.
     */
    public IssueCgBuilder mergeRequestsCount() {
        return $_field("mergeRequestsCount");
    }

    /**
     * Number of merge requests that close the issue on merge.
     */
    public IssueCgBuilder mergeRequestsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metric images associated to the issue.
     */
    public IssueCgBuilder metricImages(Consumer<MetricImageCgBuilder> selection) {
        return $_field("metricImages", new MetricImageCgBuilder(), selection);
    }

    /**
     * Metric images associated to the issue.
     */
    public IssueCgBuilder metricImages(MetricImageCgBuilder selection) {
        return $_field("metricImages", selection);
    }

    /**
     * Metric images associated to the issue.
     */
    public IssueCgBuilder metricImages(Consumer<MetricImageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricImages", new MetricImageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Metric images associated to the issue.
     */
    public IssueCgBuilder metricImages(MetricImageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metricImages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the issue.
     */
    public IssueCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Milestone of the issue.
     */
    public IssueCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone of the issue.
     */
    public IssueCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the issue.
     */
    public IssueCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if issue got moved from other project.
     */
    public IssueCgBuilder moved() {
        return $_field("moved");
    }

    /**
     * Indicates if issue got moved from other project.
     */
    public IssueCgBuilder moved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("moved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public IssueCgBuilder movedTo(Consumer<IssueCgBuilder> selection) {
        return $_field("movedTo", new IssueCgBuilder(), selection);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public IssueCgBuilder movedTo(IssueCgBuilder selection) {
        return $_field("movedTo", selection);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public IssueCgBuilder movedTo(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("movedTo", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Updated Issue after it got moved to another project.
     */
    public IssueCgBuilder movedTo(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("movedTo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public IssueCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public IssueCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public IssueCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public IssueCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public IssueCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public IssueCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * List of participants in the issue.
     */
    public IssueCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * List of participants in the issue.
     */
    public IssueCgBuilder participants(UserCoreConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * List of participants in the issue.
     */
    public IssueCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * List of participants in the issue.
     */
    public IssueCgBuilder participants(UserCoreConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * ID of the issue project.
     */
    public IssueCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the issue project.
     */
    public IssueCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal reference of the issue. Returned in shortened format by default.
     */
    public IssueCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Internal reference of the issue. Returned in shortened format by default.
     */
    public IssueCgBuilder reference(Consumer<ReferenceArgs> options) {
        return $_field("reference", new ReferenceArgs(), options);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public IssueCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public IssueCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("relatedMergeRequests", selection);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public IssueCgBuilder relatedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests related to the issue. This field can only be resolved for one issue in any single request.
     */
    public IssueCgBuilder relatedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<RelatedMergeRequestsArgs> options) {
        return $_field("relatedMergeRequests", selection, new RelatedMergeRequestsArgs(), options);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public IssueCgBuilder relatedVulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection) {
        return $_field("relatedVulnerabilities", new VulnerabilityConnectionCgBuilder(), selection);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public IssueCgBuilder relatedVulnerabilities(VulnerabilityConnectionCgBuilder selection) {
        return $_field("relatedVulnerabilities", selection);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public IssueCgBuilder relatedVulnerabilities(Consumer<VulnerabilityConnectionCgBuilder> selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", new VulnerabilityConnectionCgBuilder(), selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * Related vulnerabilities of the issue.
     */
    public IssueCgBuilder relatedVulnerabilities(VulnerabilityConnectionCgBuilder selection, Consumer<RelatedVulnerabilitiesArgs> options) {
        return $_field("relatedVulnerabilities", selection, new RelatedVulnerabilitiesArgs(), options);
    }

    /**
     * Relative position of the issue (used for positioning in epic tree and issue boards).
     */
    public IssueCgBuilder relativePosition() {
        return $_field("relativePosition");
    }

    /**
     * Relative position of the issue (used for positioning in epic tree and issue boards).
     */
    public IssueCgBuilder relativePosition(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("relativePosition", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity level of the incident.
     */
    public IssueCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity level of the incident.
     */
    public IssueCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue SLA expires.
     */
    public IssueCgBuilder slaDueAt() {
        return $_field("slaDueAt");
    }

    /**
     * Timestamp of when the issue SLA expires.
     */
    public IssueCgBuilder slaDueAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slaDueAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start date of the issue.
     */
    public IssueCgBuilder startDate() {
        return $_field("startDate");
    }

    /**
     * Start date of the issue.
     */
    public IssueCgBuilder startDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the issue.
     */
    public IssueCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the issue.
     */
    public IssueCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public IssueCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public IssueCgBuilder status(WorkItemStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public IssueCgBuilder status(Consumer<WorkItemStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new WorkItemStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the issue. Introduced in GitLab 18.0: Status: Experiment.
     */
    public IssueCgBuilder status(WorkItemStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether an issue is published to the status page.
     */
    public IssueCgBuilder statusPagePublishedIncident() {
        return $_field("statusPagePublishedIncident");
    }

    /**
     * Indicates whether an issue is published to the status page.
     */
    public IssueCgBuilder statusPagePublishedIncident(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("statusPagePublishedIncident", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the currently logged in user is subscribed to the issue.
     */
    public IssueCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Indicates the currently logged in user is subscribed to the issue.
     */
    public IssueCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the issue.
     */
    public IssueCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection);
    }

    /**
     * Task completion status of the issue.
     */
    public IssueCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection) {
        return $_field("taskCompletionStatus", selection);
    }

    /**
     * Task completion status of the issue.
     */
    public IssueCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Task completion status of the issue.
     */
    public IssueCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time estimate of the issue.
     */
    public IssueCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Time estimate of the issue.
     */
    public IssueCgBuilder timeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelogs on the issue.
     */
    public IssueCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Timelogs on the issue.
     */
    public IssueCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Timelogs on the issue.
     */
    public IssueCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Timelogs on the issue.
     */
    public IssueCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Title of the issue.
     */
    public IssueCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the issue.
     */
    public IssueCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public IssueCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public IssueCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total time (in seconds) reported as spent on the issue.
     */
    public IssueCgBuilder totalTimeSpent() {
        return $_field("totalTimeSpent");
    }

    /**
     * Total time (in seconds) reported as spent on the issue.
     */
    public IssueCgBuilder totalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the issue.
     */
    public IssueCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the issue.
     */
    public IssueCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the issue was last updated.
     */
    public IssueCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the issue was last updated.
     */
    public IssueCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the issue.
     */
    public IssueCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that last updated the issue.
     */
    public IssueCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User that last updated the issue.
     */
    public IssueCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that last updated the issue.
     */
    public IssueCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of upvotes the issue has received.
     */
    public IssueCgBuilder upvotes() {
        return $_field("upvotes");
    }

    /**
     * Number of upvotes the issue has received.
     */
    public IssueCgBuilder upvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions in the issue.
     */
    public IssueCgBuilder userDiscussionsCount() {
        return $_field("userDiscussionsCount");
    }

    /**
     * Number of user discussions in the issue.
     */
    public IssueCgBuilder userDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user notes of the issue.
     */
    public IssueCgBuilder userNotesCount() {
        return $_field("userNotesCount");
    }

    /**
     * Number of user notes of the issue.
     */
    public IssueCgBuilder userNotesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userNotesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public IssueCgBuilder userPermissions(Consumer<IssuePermissionsCgBuilder> selection) {
        return $_field("userPermissions", new IssuePermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public IssueCgBuilder userPermissions(IssuePermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public IssueCgBuilder userPermissions(Consumer<IssuePermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new IssuePermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public IssueCgBuilder userPermissions(IssuePermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the issue.
     */
    public IssueCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the issue.
     */
    public IssueCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the issue.
     */
    public IssueCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the issue.
     */
    public IssueCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Weight of the issue.
     */
    public IssueCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight of the issue.
     */
    public IssueCgBuilder weight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("weight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the issue.
     */
    public IssueCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Type assigned to the issue.
     */
    public IssueCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Type assigned to the issue.
     */
    public IssueCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the issue.
     */
    public IssueCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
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
