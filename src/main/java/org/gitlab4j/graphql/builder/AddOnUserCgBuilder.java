package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A user with add-on data
 */
public class AddOnUserCgBuilder extends CgTypeBuilder<AddOnUserCgBuilder> {

    public AddOnUserCgBuilder() {
        super("AddOnUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AddOnUserCgBuilder $_addAllFields() {
        $_field("active");
        $_field("avatarUrl");
        $_field("bio");
        $_field("bot");
        $_field("commitEmail");
        $_field("compositeIdentityEnforced");
        $_field("createdAt");
        $_field("discord");
        $_field("github");
        $_field("gitpodEnabled");
        $_field("groupCount");
        $_field("human");
        $_field("id");
        $_field("jobTitle");
        $_field("lastActivityOn");
        $_field("lastDuoActivityOn");
        $_field("lastLoginAt");
        $_field("linkedin");
        $_field("location");
        $_field("name");
        $_field("organization");
        $_field("preferencesGitpodPath");
        $_field("profileEnableGitpodPath");
        $_field("projectCount");
        $_field("pronouns");
        $_field("publicEmail");
        $_field("state");
        $_field("twitter");
        $_field("type");
        $_field("username");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Indicates if the user is active.
     */
    public AddOnUserCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the user is active.
     */
    public AddOnUserCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Add-on purchase assignments for the user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public AddOnUserCgBuilder addOnAssignments(Consumer<UserAddOnAssignmentConnectionCgBuilder> selection) {
        return $_field("addOnAssignments", new UserAddOnAssignmentConnectionCgBuilder(), selection);
    }

    /**
     * Add-on purchase assignments for the user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public AddOnUserCgBuilder addOnAssignments(UserAddOnAssignmentConnectionCgBuilder selection) {
        return $_field("addOnAssignments", selection);
    }

    /**
     * Add-on purchase assignments for the user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public AddOnUserCgBuilder addOnAssignments(Consumer<UserAddOnAssignmentConnectionCgBuilder> selection, Consumer<AddOnAssignmentsArgs> options) {
        return $_field("addOnAssignments", new UserAddOnAssignmentConnectionCgBuilder(), selection, new AddOnAssignmentsArgs(), options);
    }

    /**
     * Add-on purchase assignments for the user. Introduced in GitLab 16.4: Status: Experiment.
     */
    public AddOnUserCgBuilder addOnAssignments(UserAddOnAssignmentConnectionCgBuilder selection, Consumer<AddOnAssignmentsArgs> options) {
        return $_field("addOnAssignments", selection, new AddOnAssignmentsArgs(), options);
    }

    /**
     * Merge requests assigned to the user.
     */
    public AddOnUserCgBuilder assignedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("assignedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests assigned to the user.
     */
    public AddOnUserCgBuilder assignedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("assignedMergeRequests", selection);
    }

    /**
     * Merge requests assigned to the user.
     */
    public AddOnUserCgBuilder assignedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<AssignedMergeRequestsArgs> options) {
        return $_field("assignedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new AssignedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests assigned to the user.
     */
    public AddOnUserCgBuilder assignedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<AssignedMergeRequestsArgs> options) {
        return $_field("assignedMergeRequests", selection, new AssignedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests authored by the user.
     */
    public AddOnUserCgBuilder authoredMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("authoredMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests authored by the user.
     */
    public AddOnUserCgBuilder authoredMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("authoredMergeRequests", selection);
    }

    /**
     * Merge requests authored by the user.
     */
    public AddOnUserCgBuilder authoredMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<AuthoredMergeRequestsArgs> options) {
        return $_field("authoredMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new AuthoredMergeRequestsArgs(), options);
    }

    /**
     * Merge requests authored by the user.
     */
    public AddOnUserCgBuilder authoredMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<AuthoredMergeRequestsArgs> options) {
        return $_field("authoredMergeRequests", selection, new AuthoredMergeRequestsArgs(), options);
    }

    /**
     * URL of the user's avatar.
     */
    public AddOnUserCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL of the user's avatar.
     */
    public AddOnUserCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Bio of the user.
     */
    public AddOnUserCgBuilder bio() {
        return $_field("bio");
    }

    /**
     * Bio of the user.
     */
    public AddOnUserCgBuilder bio(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bio", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the user is a bot.
     */
    public AddOnUserCgBuilder bot() {
        return $_field("bot");
    }

    /**
     * Indicates if the user is a bot.
     */
    public AddOnUserCgBuilder bot(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bot", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User callouts that belong to the user.
     */
    public AddOnUserCgBuilder callouts(Consumer<UserCalloutConnectionCgBuilder> selection) {
        return $_field("callouts", new UserCalloutConnectionCgBuilder(), selection);
    }

    /**
     * User callouts that belong to the user.
     */
    public AddOnUserCgBuilder callouts(UserCalloutConnectionCgBuilder selection) {
        return $_field("callouts", selection);
    }

    /**
     * User callouts that belong to the user.
     */
    public AddOnUserCgBuilder callouts(Consumer<UserCalloutConnectionCgBuilder> selection, Consumer<CalloutsArgs> options) {
        return $_field("callouts", new UserCalloutConnectionCgBuilder(), selection, new CalloutsArgs(), options);
    }

    /**
     * User callouts that belong to the user.
     */
    public AddOnUserCgBuilder callouts(UserCalloutConnectionCgBuilder selection, Consumer<CalloutsArgs> options) {
        return $_field("callouts", selection, new CalloutsArgs(), options);
    }

    /**
     * User's default commit email.
     */
    public AddOnUserCgBuilder commitEmail() {
        return $_field("commitEmail");
    }

    /**
     * User's default commit email.
     */
    public AddOnUserCgBuilder commitEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if composite identity is enforced for the user.
     */
    public AddOnUserCgBuilder compositeIdentityEnforced() {
        return $_field("compositeIdentityEnforced");
    }

    /**
     * Indicates if composite identity is enforced for the user.
     */
    public AddOnUserCgBuilder compositeIdentityEnforced(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("compositeIdentityEnforced", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects the user has contributed to.
     */
    public AddOnUserCgBuilder contributedProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("contributedProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects the user has contributed to.
     */
    public AddOnUserCgBuilder contributedProjects(ProjectConnectionCgBuilder selection) {
        return $_field("contributedProjects", selection);
    }

    /**
     * Projects the user has contributed to.
     */
    public AddOnUserCgBuilder contributedProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ContributedProjectsArgs> options) {
        return $_field("contributedProjects", new ProjectConnectionCgBuilder(), selection, new ContributedProjectsArgs(), options);
    }

    /**
     * Projects the user has contributed to.
     */
    public AddOnUserCgBuilder contributedProjects(ProjectConnectionCgBuilder selection, Consumer<ContributedProjectsArgs> options) {
        return $_field("contributedProjects", selection, new ContributedProjectsArgs(), options);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AddOnUserCgBuilder contributionCalendar(Consumer<UserContributionCalendarCgBuilder> selection) {
        return $_field("contributionCalendar", new UserContributionCalendarCgBuilder(), selection);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AddOnUserCgBuilder contributionCalendar(UserContributionCalendarCgBuilder selection) {
        return $_field("contributionCalendar", selection);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AddOnUserCgBuilder contributionCalendar(Consumer<UserContributionCalendarCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionCalendar", new UserContributionCalendarCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public AddOnUserCgBuilder contributionCalendar(UserContributionCalendarCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionCalendar", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the user was created.
     */
    public AddOnUserCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the user was created.
     */
    public AddOnUserCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public AddOnUserCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public AddOnUserCgBuilder customAttributes(CustomAttributeCgBuilder selection) {
        return $_field("customAttributes", selection);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public AddOnUserCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public AddOnUserCgBuilder customAttributes(CustomAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Discord ID of the user.
     */
    public AddOnUserCgBuilder discord() {
        return $_field("discord");
    }

    /**
     * Discord ID of the user.
     */
    public AddOnUserCgBuilder discord(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discord", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo status for the user.
     */
    public AddOnUserCgBuilder duoStatus(Consumer<UserDuoStatusCgBuilder> selection) {
        return $_field("duoStatus", new UserDuoStatusCgBuilder(), selection);
    }

    /**
     * Duo status for the user.
     */
    public AddOnUserCgBuilder duoStatus(UserDuoStatusCgBuilder selection) {
        return $_field("duoStatus", selection);
    }

    /**
     * Duo status for the user.
     */
    public AddOnUserCgBuilder duoStatus(Consumer<UserDuoStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoStatus", new UserDuoStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo status for the user.
     */
    public AddOnUserCgBuilder duoStatus(UserDuoStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User email. Deprecated in GitLab 13.7: Renamed.
     *
     * @deprecated Renamed. Use `User.publicEmail` instead. Deprecated in GitLab 13.7.
     */
    @Deprecated
    public AddOnUserCgBuilder email() {
        return $_field("email");
    }

    /**
     * User email. Deprecated in GitLab 13.7: Renamed.
     *
     * @deprecated Renamed. Use `User.publicEmail` instead. Deprecated in GitLab 13.7.
     */
    @Deprecated
    public AddOnUserCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's email addresses.
     */
    public AddOnUserCgBuilder emails(Consumer<EmailConnectionCgBuilder> selection) {
        return $_field("emails", new EmailConnectionCgBuilder(), selection);
    }

    /**
     * User's email addresses.
     */
    public AddOnUserCgBuilder emails(EmailConnectionCgBuilder selection) {
        return $_field("emails", selection);
    }

    /**
     * User's email addresses.
     */
    public AddOnUserCgBuilder emails(Consumer<EmailConnectionCgBuilder> selection, Consumer<EmailsArgs> options) {
        return $_field("emails", new EmailConnectionCgBuilder(), selection, new EmailsArgs(), options);
    }

    /**
     * User's email addresses.
     */
    public AddOnUserCgBuilder emails(EmailConnectionCgBuilder selection, Consumer<EmailsArgs> options) {
        return $_field("emails", selection, new EmailsArgs(), options);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public AddOnUserCgBuilder events(Consumer<EventConnectionCgBuilder> selection) {
        return $_field("events", new EventConnectionCgBuilder(), selection);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public AddOnUserCgBuilder events(EventConnectionCgBuilder selection) {
        return $_field("events", selection);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public AddOnUserCgBuilder events(Consumer<EventConnectionCgBuilder> selection, Consumer<EventsArgs> options) {
        return $_field("events", new EventConnectionCgBuilder(), selection, new EventsArgs(), options);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public AddOnUserCgBuilder events(EventConnectionCgBuilder selection, Consumer<EventsArgs> options) {
        return $_field("events", selection, new EventsArgs(), options);
    }

    /**
     * GitHub profile name of the user.
     */
    public AddOnUserCgBuilder github() {
        return $_field("github");
    }

    /**
     * GitHub profile name of the user.
     */
    public AddOnUserCgBuilder github(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("github", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether Ona is enabled at the user level.
     */
    public AddOnUserCgBuilder gitpodEnabled() {
        return $_field("gitpodEnabled");
    }

    /**
     * Whether Ona is enabled at the user level.
     */
    public AddOnUserCgBuilder gitpodEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitpodEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public AddOnUserCgBuilder groupCallouts(Consumer<UserGroupCalloutConnectionCgBuilder> selection) {
        return $_field("groupCallouts", new UserGroupCalloutConnectionCgBuilder(), selection);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public AddOnUserCgBuilder groupCallouts(UserGroupCalloutConnectionCgBuilder selection) {
        return $_field("groupCallouts", selection);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public AddOnUserCgBuilder groupCallouts(Consumer<UserGroupCalloutConnectionCgBuilder> selection, Consumer<GroupCalloutsArgs> options) {
        return $_field("groupCallouts", new UserGroupCalloutConnectionCgBuilder(), selection, new GroupCalloutsArgs(), options);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public AddOnUserCgBuilder groupCallouts(UserGroupCalloutConnectionCgBuilder selection, Consumer<GroupCalloutsArgs> options) {
        return $_field("groupCallouts", selection, new GroupCalloutsArgs(), options);
    }

    /**
     * Group count for the user.
     */
    public AddOnUserCgBuilder groupCount() {
        return $_field("groupCount");
    }

    /**
     * Group count for the user.
     */
    public AddOnUserCgBuilder groupCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group memberships of the user.
     */
    public AddOnUserCgBuilder groupMemberships(Consumer<GroupMemberConnectionCgBuilder> selection) {
        return $_field("groupMemberships", new GroupMemberConnectionCgBuilder(), selection);
    }

    /**
     * Group memberships of the user.
     */
    public AddOnUserCgBuilder groupMemberships(GroupMemberConnectionCgBuilder selection) {
        return $_field("groupMemberships", selection);
    }

    /**
     * Group memberships of the user.
     */
    public AddOnUserCgBuilder groupMemberships(Consumer<GroupMemberConnectionCgBuilder> selection, Consumer<GroupMembershipsArgs> options) {
        return $_field("groupMemberships", new GroupMemberConnectionCgBuilder(), selection, new GroupMembershipsArgs(), options);
    }

    /**
     * Group memberships of the user.
     */
    public AddOnUserCgBuilder groupMemberships(GroupMemberConnectionCgBuilder selection, Consumer<GroupMembershipsArgs> options) {
        return $_field("groupMemberships", selection, new GroupMembershipsArgs(), options);
    }

    /**
     * Groups where the user has access.
     */
    public AddOnUserCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups where the user has access.
     */
    public AddOnUserCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups where the user has access.
     */
    public AddOnUserCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups where the user has access.
     */
    public AddOnUserCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * Indicates if the user is a regular user.
     */
    public AddOnUserCgBuilder human() {
        return $_field("human");
    }

    /**
     * Indicates if the user is a regular user.
     */
    public AddOnUserCgBuilder human(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("human", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the user.
     */
    public AddOnUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the user.
     */
    public AddOnUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IDE settings.
     */
    public AddOnUserCgBuilder ide(Consumer<IdeCgBuilder> selection) {
        return $_field("ide", new IdeCgBuilder(), selection);
    }

    /**
     * IDE settings.
     */
    public AddOnUserCgBuilder ide(IdeCgBuilder selection) {
        return $_field("ide", selection);
    }

    /**
     * IDE settings.
     */
    public AddOnUserCgBuilder ide(Consumer<IdeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ide", new IdeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IDE settings.
     */
    public AddOnUserCgBuilder ide(IdeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ide", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job title of the user.
     */
    public AddOnUserCgBuilder jobTitle() {
        return $_field("jobTitle");
    }

    /**
     * Job title of the user.
     */
    public AddOnUserCgBuilder jobTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date the user last performed any actions.
     */
    public AddOnUserCgBuilder lastActivityOn() {
        return $_field("lastActivityOn");
    }

    /**
     * Date the user last performed any actions.
     */
    public AddOnUserCgBuilder lastActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last Duo activity of the user. Refreshed on any GitLab Duo activity.
     */
    public AddOnUserCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last Duo activity of the user. Refreshed on any GitLab Duo activity.
     */
    public AddOnUserCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last sign in.
     */
    public AddOnUserCgBuilder lastLoginAt() {
        return $_field("lastLoginAt");
    }

    /**
     * Timestamp of the last sign in.
     */
    public AddOnUserCgBuilder lastLoginAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastLoginAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LinkedIn profile name of the user.
     */
    public AddOnUserCgBuilder linkedin() {
        return $_field("linkedin");
    }

    /**
     * LinkedIn profile name of the user.
     */
    public AddOnUserCgBuilder linkedin(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedin", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location of the user.
     */
    public AddOnUserCgBuilder location() {
        return $_field("location");
    }

    /**
     * Location of the user.
     */
    public AddOnUserCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable name of the user. Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public AddOnUserCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the user. Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public AddOnUserCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Personal namespace of the user.
     */
    public AddOnUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Personal namespace of the user.
     */
    public AddOnUserCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Personal namespace of the user.
     */
    public AddOnUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Personal namespace of the user.
     */
    public AddOnUserCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's custom namespace commit emails.
     */
    public AddOnUserCgBuilder namespaceCommitEmails(Consumer<NamespaceCommitEmailConnectionCgBuilder> selection) {
        return $_field("namespaceCommitEmails", new NamespaceCommitEmailConnectionCgBuilder(), selection);
    }

    /**
     * User's custom namespace commit emails.
     */
    public AddOnUserCgBuilder namespaceCommitEmails(NamespaceCommitEmailConnectionCgBuilder selection) {
        return $_field("namespaceCommitEmails", selection);
    }

    /**
     * User's custom namespace commit emails.
     */
    public AddOnUserCgBuilder namespaceCommitEmails(Consumer<NamespaceCommitEmailConnectionCgBuilder> selection, Consumer<NamespaceCommitEmailsArgs> options) {
        return $_field("namespaceCommitEmails", new NamespaceCommitEmailConnectionCgBuilder(), selection, new NamespaceCommitEmailsArgs(), options);
    }

    /**
     * User's custom namespace commit emails.
     */
    public AddOnUserCgBuilder namespaceCommitEmails(NamespaceCommitEmailConnectionCgBuilder selection, Consumer<NamespaceCommitEmailsArgs> options) {
        return $_field("namespaceCommitEmails", selection, new NamespaceCommitEmailsArgs(), options);
    }

    /**
     * Who the user represents or works for.
     */
    public AddOnUserCgBuilder organization() {
        return $_field("organization");
    }

    /**
     * Who the user represents or works for.
     */
    public AddOnUserCgBuilder organization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public AddOnUserCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public AddOnUserCgBuilder organizations(OrganizationConnectionCgBuilder selection) {
        return $_field("organizations", selection);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public AddOnUserCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection, new OrganizationsArgs(), options);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public AddOnUserCgBuilder organizations(OrganizationConnectionCgBuilder selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", selection, new OrganizationsArgs(), options);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AddOnUserCgBuilder personalAccessTokens(Consumer<PersonalAccessTokenConnectionCgBuilder> selection) {
        return $_field("personalAccessTokens", new PersonalAccessTokenConnectionCgBuilder(), selection);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AddOnUserCgBuilder personalAccessTokens(PersonalAccessTokenConnectionCgBuilder selection) {
        return $_field("personalAccessTokens", selection);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AddOnUserCgBuilder personalAccessTokens(Consumer<PersonalAccessTokenConnectionCgBuilder> selection, Consumer<PersonalAccessTokensArgs> options) {
        return $_field("personalAccessTokens", new PersonalAccessTokenConnectionCgBuilder(), selection, new PersonalAccessTokensArgs(), options);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public AddOnUserCgBuilder personalAccessTokens(PersonalAccessTokenConnectionCgBuilder selection, Consumer<PersonalAccessTokensArgs> options) {
        return $_field("personalAccessTokens", selection, new PersonalAccessTokensArgs(), options);
    }

    /**
     * Web path to the Ona section within user preferences.
     */
    public AddOnUserCgBuilder preferencesGitpodPath() {
        return $_field("preferencesGitpodPath");
    }

    /**
     * Web path to the Ona section within user preferences.
     */
    public AddOnUserCgBuilder preferencesGitpodPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preferencesGitpodPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to enable Ona for the user.
     */
    public AddOnUserCgBuilder profileEnableGitpodPath() {
        return $_field("profileEnableGitpodPath");
    }

    /**
     * Web path to enable Ona for the user.
     */
    public AddOnUserCgBuilder profileEnableGitpodPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("profileEnableGitpodPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project count for the user.
     */
    public AddOnUserCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Project count for the user.
     */
    public AddOnUserCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project memberships of the user.
     */
    public AddOnUserCgBuilder projectMemberships(Consumer<ProjectMemberConnectionCgBuilder> selection) {
        return $_field("projectMemberships", new ProjectMemberConnectionCgBuilder(), selection);
    }

    /**
     * Project memberships of the user.
     */
    public AddOnUserCgBuilder projectMemberships(ProjectMemberConnectionCgBuilder selection) {
        return $_field("projectMemberships", selection);
    }

    /**
     * Project memberships of the user.
     */
    public AddOnUserCgBuilder projectMemberships(Consumer<ProjectMemberConnectionCgBuilder> selection, Consumer<ProjectMembershipsArgs> options) {
        return $_field("projectMemberships", new ProjectMemberConnectionCgBuilder(), selection, new ProjectMembershipsArgs(), options);
    }

    /**
     * Project memberships of the user.
     */
    public AddOnUserCgBuilder projectMemberships(ProjectMemberConnectionCgBuilder selection, Consumer<ProjectMembershipsArgs> options) {
        return $_field("projectMemberships", selection, new ProjectMembershipsArgs(), options);
    }

    /**
     * Pronouns of the user.
     */
    public AddOnUserCgBuilder pronouns() {
        return $_field("pronouns");
    }

    /**
     * Pronouns of the user.
     */
    public AddOnUserCgBuilder pronouns(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pronouns", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's public email.
     */
    public AddOnUserCgBuilder publicEmail() {
        return $_field("publicEmail");
    }

    /**
     * User's public email.
     */
    public AddOnUserCgBuilder publicEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public AddOnUserCgBuilder reviewRequestedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("reviewRequestedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public AddOnUserCgBuilder reviewRequestedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("reviewRequestedMergeRequests", selection);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public AddOnUserCgBuilder reviewRequestedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<ReviewRequestedMergeRequestsArgs> options) {
        return $_field("reviewRequestedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new ReviewRequestedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public AddOnUserCgBuilder reviewRequestedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<ReviewRequestedMergeRequestsArgs> options) {
        return $_field("reviewRequestedMergeRequests", selection, new ReviewRequestedMergeRequestsArgs(), options);
    }

    /**
     * Saved replies authored by the user.
     */
    public AddOnUserCgBuilder savedReplies(Consumer<SavedReplyConnectionCgBuilder> selection) {
        return $_field("savedReplies", new SavedReplyConnectionCgBuilder(), selection);
    }

    /**
     * Saved replies authored by the user.
     */
    public AddOnUserCgBuilder savedReplies(SavedReplyConnectionCgBuilder selection) {
        return $_field("savedReplies", selection);
    }

    /**
     * Saved replies authored by the user.
     */
    public AddOnUserCgBuilder savedReplies(Consumer<SavedReplyConnectionCgBuilder> selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", new SavedReplyConnectionCgBuilder(), selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved replies authored by the user.
     */
    public AddOnUserCgBuilder savedReplies(SavedReplyConnectionCgBuilder selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved reply authored by the user.
     */
    public AddOnUserCgBuilder savedReply(Consumer<SavedReplyCgBuilder> selection) {
        return $_field("savedReply", new SavedReplyCgBuilder(), selection);
    }

    /**
     * Saved reply authored by the user.
     */
    public AddOnUserCgBuilder savedReply(SavedReplyCgBuilder selection) {
        return $_field("savedReply", selection);
    }

    /**
     * Saved reply authored by the user.
     */
    public AddOnUserCgBuilder savedReply(Consumer<SavedReplyCgBuilder> selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", new SavedReplyCgBuilder(), selection, new SavedReplyArgs(), options);
    }

    /**
     * Saved reply authored by the user.
     */
    public AddOnUserCgBuilder savedReply(SavedReplyCgBuilder selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", selection, new SavedReplyArgs(), options);
    }

    /**
     * Snippets authored by the user.
     */
    public AddOnUserCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection);
    }

    /**
     * Snippets authored by the user.
     */
    public AddOnUserCgBuilder snippets(SnippetConnectionCgBuilder selection) {
        return $_field("snippets", selection);
    }

    /**
     * Snippets authored by the user.
     */
    public AddOnUserCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection, new SnippetsArgs(), options);
    }

    /**
     * Snippets authored by the user.
     */
    public AddOnUserCgBuilder snippets(SnippetConnectionCgBuilder selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", selection, new SnippetsArgs(), options);
    }

    /**
     * Projects starred by the user.
     */
    public AddOnUserCgBuilder starredProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("starredProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects starred by the user.
     */
    public AddOnUserCgBuilder starredProjects(ProjectConnectionCgBuilder selection) {
        return $_field("starredProjects", selection);
    }

    /**
     * Projects starred by the user.
     */
    public AddOnUserCgBuilder starredProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<StarredProjectsArgs> options) {
        return $_field("starredProjects", new ProjectConnectionCgBuilder(), selection, new StarredProjectsArgs(), options);
    }

    /**
     * Projects starred by the user.
     */
    public AddOnUserCgBuilder starredProjects(ProjectConnectionCgBuilder selection, Consumer<StarredProjectsArgs> options) {
        return $_field("starredProjects", selection, new StarredProjectsArgs(), options);
    }

    /**
     * State of the user.
     */
    public AddOnUserCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the user.
     */
    public AddOnUserCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User status.
     */
    public AddOnUserCgBuilder status(Consumer<UserStatusCgBuilder> selection) {
        return $_field("status", new UserStatusCgBuilder(), selection);
    }

    /**
     * User status.
     */
    public AddOnUserCgBuilder status(UserStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * User status.
     */
    public AddOnUserCgBuilder status(Consumer<UserStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new UserStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User status.
     */
    public AddOnUserCgBuilder status(UserStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time logged by the user.
     */
    public AddOnUserCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Time logged by the user.
     */
    public AddOnUserCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Time logged by the user.
     */
    public AddOnUserCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Time logged by the user.
     */
    public AddOnUserCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * To-do items of the user.
     */
    public AddOnUserCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items of the user.
     */
    public AddOnUserCgBuilder todos(TodoConnectionCgBuilder selection) {
        return $_field("todos", selection);
    }

    /**
     * To-do items of the user.
     */
    public AddOnUserCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection, Consumer<TodosArgs> options) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection, new TodosArgs(), options);
    }

    /**
     * To-do items of the user.
     */
    public AddOnUserCgBuilder todos(TodoConnectionCgBuilder selection, Consumer<TodosArgs> options) {
        return $_field("todos", selection, new TodosArgs(), options);
    }

    /**
     * X (formerly Twitter) username of the user.
     */
    public AddOnUserCgBuilder twitter() {
        return $_field("twitter");
    }

    /**
     * X (formerly Twitter) username of the user.
     */
    public AddOnUserCgBuilder twitter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("twitter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the user.
     */
    public AddOnUserCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the user.
     */
    public AddOnUserCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Achievements for the user.
     */
    public AddOnUserCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection);
    }

    /**
     * Achievements for the user.
     */
    public AddOnUserCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection) {
        return $_field("userAchievements", selection);
    }

    /**
     * Achievements for the user.
     */
    public AddOnUserCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection, new UserAchievementsArgs(), options);
    }

    /**
     * Achievements for the user.
     */
    public AddOnUserCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", selection, new UserAchievementsArgs(), options);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public AddOnUserCgBuilder userPermissions(Consumer<UserPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new UserPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public AddOnUserCgBuilder userPermissions(UserPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public AddOnUserCgBuilder userPermissions(Consumer<UserPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new UserPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public AddOnUserCgBuilder userPermissions(UserPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preferences for the user.
     */
    public AddOnUserCgBuilder userPreferences(Consumer<UserPreferencesCgBuilder> selection) {
        return $_field("userPreferences", new UserPreferencesCgBuilder(), selection);
    }

    /**
     * Preferences for the user.
     */
    public AddOnUserCgBuilder userPreferences(UserPreferencesCgBuilder selection) {
        return $_field("userPreferences", selection);
    }

    /**
     * Preferences for the user.
     */
    public AddOnUserCgBuilder userPreferences(Consumer<UserPreferencesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", new UserPreferencesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preferences for the user.
     */
    public AddOnUserCgBuilder userPreferences(UserPreferencesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public AddOnUserCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public AddOnUserCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the user.
     */
    public AddOnUserCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the user.
     */
    public AddOnUserCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the user.
     */
    public AddOnUserCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the user.
     */
    public AddOnUserCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Workspaces owned by the current user.
     */
    public AddOnUserCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection);
    }

    /**
     * Workspaces owned by the current user.
     */
    public AddOnUserCgBuilder workspaces(WorkspaceConnectionCgBuilder selection) {
        return $_field("workspaces", selection);
    }

    /**
     * Workspaces owned by the current user.
     */
    public AddOnUserCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection, new WorkspacesArgs(), options);
    }

    /**
     * Workspaces owned by the current user.
     */
    public AddOnUserCgBuilder workspaces(WorkspaceConnectionCgBuilder selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", selection, new WorkspacesArgs(), options);
    }

    /**
     * Arguments of <code>addOnAssignments</code>. The required ones are always parameters of the method.
     */
    public static class AddOnAssignmentsArgs extends CgFieldBuilder<AddOnAssignmentsArgs> {

        public AddOnAssignmentsArgs $_addAllArgs() {
            $_arg("addOnPurchaseIds");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public AddOnAssignmentsArgs addOnPurchaseIds() {
            return $_arg("addOnPurchaseIds");
        }

        /**
         * Global IDs of the add on purchases to find assignments for.
         */
        public AddOnAssignmentsArgs addOnPurchaseIds(Consumer<CgArgBuilder> options) {
            return $_arg("addOnPurchaseIds", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AddOnAssignmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AddOnAssignmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AddOnAssignmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AddOnAssignmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AddOnAssignmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AddOnAssignmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AddOnAssignmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AddOnAssignmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>assignedMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class AssignedMergeRequestsArgs extends CgFieldBuilder<AssignedMergeRequestsArgs> {

        public AssignedMergeRequestsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("approvedBy");
            $_arg("releaseTag");
            $_arg("iids");
            $_arg("mergedBy");
            $_arg("myReactionEmoji");
            $_arg("or");
            $_arg("sourceBranches");
            $_arg("targetBranches");
            $_arg("state");
            $_arg("draft");
            $_arg("blobPath");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("deployedAfter");
            $_arg("deployedBefore");
            $_arg("deploymentId");
            $_arg("environmentName");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("ignoredReviewerUsername");
            $_arg("labelName");
            $_arg("labels");
            $_arg("mergedAfter");
            $_arg("mergedBefore");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("reviewState");
            $_arg("reviewStates");
            $_arg("sort");
            $_arg("subscribed");
            $_arg("not");
            $_arg("approver");
            $_arg("groupId");
            $_arg("projectPath");
            $_arg("projectId");
            $_arg("includeArchived");
            $_arg("authorUsername");
            $_arg("reviewerUsername");
            $_arg("reviewerWildcardId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public AssignedMergeRequestsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public AssignedMergeRequestsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AssignedMergeRequestsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AssignedMergeRequestsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Usernames of the approvers.
         */
        public AssignedMergeRequestsArgs approvedBy() {
            return $_arg("approvedBy");
        }

        /**
         * Usernames of the approvers.
         */
        public AssignedMergeRequestsArgs approvedBy(Consumer<CgArgBuilder> options) {
            return $_arg("approvedBy", options);
        }

        /**
         * Filter by release tag.
         */
        public AssignedMergeRequestsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Filter by release tag.
         */
        public AssignedMergeRequestsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AssignedMergeRequestsArgs iids() {
            return $_arg("iids");
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AssignedMergeRequestsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Username of the merger.
         */
        public AssignedMergeRequestsArgs mergedBy() {
            return $_arg("mergedBy");
        }

        /**
         * Username of the merger.
         */
        public AssignedMergeRequestsArgs mergedBy(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBy", options);
        }

        /**
         * Filter by your reaction emoji.
         */
        public AssignedMergeRequestsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by your reaction emoji.
         */
        public AssignedMergeRequestsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssignedMergeRequestsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssignedMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssignedMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection, options);
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AssignedMergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AssignedMergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AssignedMergeRequestsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AssignedMergeRequestsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AssignedMergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AssignedMergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Limit result to draft merge requests.
         */
        public AssignedMergeRequestsArgs draft() {
            return $_arg("draft");
        }

        /**
         * Limit result to draft merge requests.
         */
        public AssignedMergeRequestsArgs draft(Consumer<CgArgBuilder> options) {
            return $_arg("draft", options);
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AssignedMergeRequestsArgs blobPath() {
            return $_arg("blobPath");
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AssignedMergeRequestsArgs blobPath(Consumer<CgArgBuilder> options) {
            return $_arg("blobPath", options);
        }

        /**
         * Merge requests closed after the date.
         */
        public AssignedMergeRequestsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Merge requests closed after the date.
         */
        public AssignedMergeRequestsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Merge requests closed before the date.
         */
        public AssignedMergeRequestsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Merge requests closed before the date.
         */
        public AssignedMergeRequestsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AssignedMergeRequestsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AssignedMergeRequestsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AssignedMergeRequestsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AssignedMergeRequestsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AssignedMergeRequestsArgs deployedAfter() {
            return $_arg("deployedAfter");
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AssignedMergeRequestsArgs deployedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("deployedAfter", options);
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AssignedMergeRequestsArgs deployedBefore() {
            return $_arg("deployedBefore");
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AssignedMergeRequestsArgs deployedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("deployedBefore", options);
        }

        /**
         * ID of the deployment.
         */
        public AssignedMergeRequestsArgs deploymentId() {
            return $_arg("deploymentId");
        }

        /**
         * ID of the deployment.
         */
        public AssignedMergeRequestsArgs deploymentId(Consumer<CgArgBuilder> options) {
            return $_arg("deploymentId", options);
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AssignedMergeRequestsArgs environmentName() {
            return $_arg("environmentName");
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AssignedMergeRequestsArgs environmentName(Consumer<CgArgBuilder> options) {
            return $_arg("environmentName", options);
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AssignedMergeRequestsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AssignedMergeRequestsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AssignedMergeRequestsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AssignedMergeRequestsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AssignedMergeRequestsArgs ignoredReviewerUsername() {
            return $_arg("ignoredReviewerUsername");
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AssignedMergeRequestsArgs ignoredReviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("ignoredReviewerUsername", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public AssignedMergeRequestsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the merge request.
         */
        public AssignedMergeRequestsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AssignedMergeRequestsArgs labels() {
            return $_arg("labels");
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AssignedMergeRequestsArgs labels(Consumer<CgArgBuilder> options) {
            return $_arg("labels", options);
        }

        /**
         * Merge requests merged after the date.
         */
        public AssignedMergeRequestsArgs mergedAfter() {
            return $_arg("mergedAfter");
        }

        /**
         * Merge requests merged after the date.
         */
        public AssignedMergeRequestsArgs mergedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("mergedAfter", options);
        }

        /**
         * Merge requests merged before the date.
         */
        public AssignedMergeRequestsArgs mergedBefore() {
            return $_arg("mergedBefore");
        }

        /**
         * Merge requests merged before the date.
         */
        public AssignedMergeRequestsArgs mergedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBefore", options);
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AssignedMergeRequestsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AssignedMergeRequestsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AssignedMergeRequestsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AssignedMergeRequestsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Reviewer state of the merge request.
         */
        public AssignedMergeRequestsArgs reviewState() {
            return $_arg("reviewState");
        }

        /**
         * Reviewer state of the merge request.
         */
        public AssignedMergeRequestsArgs reviewState(Consumer<CgArgBuilder> options) {
            return $_arg("reviewState", options);
        }

        /**
         * Reviewer states of the merge request.
         */
        public AssignedMergeRequestsArgs reviewStates() {
            return $_arg("reviewStates");
        }

        /**
         * Reviewer states of the merge request.
         */
        public AssignedMergeRequestsArgs reviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewStates", options);
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AssignedMergeRequestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AssignedMergeRequestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AssignedMergeRequestsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AssignedMergeRequestsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssignedMergeRequestsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssignedMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssignedMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Usernames of possible approvers.
         */
        public AssignedMergeRequestsArgs approver() {
            return $_arg("approver");
        }

        /**
         * Usernames of possible approvers.
         */
        public AssignedMergeRequestsArgs approver(Consumer<CgArgBuilder> options) {
            return $_arg("approver", options);
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AssignedMergeRequestsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AssignedMergeRequestsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AssignedMergeRequestsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AssignedMergeRequestsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AssignedMergeRequestsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AssignedMergeRequestsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Merge requests from archived projects.
         */
        public AssignedMergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Merge requests from archived projects.
         */
        public AssignedMergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Username of the author.
         */
        public AssignedMergeRequestsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author.
         */
        public AssignedMergeRequestsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Username of the reviewer.
         */
        public AssignedMergeRequestsArgs reviewerUsername() {
            return $_arg("reviewerUsername");
        }

        /**
         * Username of the reviewer.
         */
        public AssignedMergeRequestsArgs reviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerUsername", options);
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public AssignedMergeRequestsArgs reviewerWildcardId() {
            return $_arg("reviewerWildcardId");
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public AssignedMergeRequestsArgs reviewerWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerWildcardId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssignedMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssignedMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssignedMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssignedMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssignedMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssignedMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssignedMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssignedMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>authoredMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class AuthoredMergeRequestsArgs extends CgFieldBuilder<AuthoredMergeRequestsArgs> {

        public AuthoredMergeRequestsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("approvedBy");
            $_arg("releaseTag");
            $_arg("iids");
            $_arg("mergedBy");
            $_arg("myReactionEmoji");
            $_arg("or");
            $_arg("sourceBranches");
            $_arg("targetBranches");
            $_arg("state");
            $_arg("draft");
            $_arg("blobPath");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("deployedAfter");
            $_arg("deployedBefore");
            $_arg("deploymentId");
            $_arg("environmentName");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("ignoredReviewerUsername");
            $_arg("labelName");
            $_arg("labels");
            $_arg("mergedAfter");
            $_arg("mergedBefore");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("reviewState");
            $_arg("reviewStates");
            $_arg("sort");
            $_arg("subscribed");
            $_arg("not");
            $_arg("approver");
            $_arg("groupId");
            $_arg("projectPath");
            $_arg("projectId");
            $_arg("includeArchived");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("reviewerUsername");
            $_arg("reviewerWildcardId");
            $_arg("includeAssigned");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public AuthoredMergeRequestsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public AuthoredMergeRequestsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AuthoredMergeRequestsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AuthoredMergeRequestsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Usernames of the approvers.
         */
        public AuthoredMergeRequestsArgs approvedBy() {
            return $_arg("approvedBy");
        }

        /**
         * Usernames of the approvers.
         */
        public AuthoredMergeRequestsArgs approvedBy(Consumer<CgArgBuilder> options) {
            return $_arg("approvedBy", options);
        }

        /**
         * Filter by release tag.
         */
        public AuthoredMergeRequestsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Filter by release tag.
         */
        public AuthoredMergeRequestsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AuthoredMergeRequestsArgs iids() {
            return $_arg("iids");
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AuthoredMergeRequestsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Username of the merger.
         */
        public AuthoredMergeRequestsArgs mergedBy() {
            return $_arg("mergedBy");
        }

        /**
         * Username of the merger.
         */
        public AuthoredMergeRequestsArgs mergedBy(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBy", options);
        }

        /**
         * Filter by your reaction emoji.
         */
        public AuthoredMergeRequestsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by your reaction emoji.
         */
        public AuthoredMergeRequestsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AuthoredMergeRequestsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AuthoredMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AuthoredMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection, options);
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AuthoredMergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AuthoredMergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AuthoredMergeRequestsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AuthoredMergeRequestsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AuthoredMergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AuthoredMergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Limit result to draft merge requests.
         */
        public AuthoredMergeRequestsArgs draft() {
            return $_arg("draft");
        }

        /**
         * Limit result to draft merge requests.
         */
        public AuthoredMergeRequestsArgs draft(Consumer<CgArgBuilder> options) {
            return $_arg("draft", options);
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AuthoredMergeRequestsArgs blobPath() {
            return $_arg("blobPath");
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AuthoredMergeRequestsArgs blobPath(Consumer<CgArgBuilder> options) {
            return $_arg("blobPath", options);
        }

        /**
         * Merge requests closed after the date.
         */
        public AuthoredMergeRequestsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Merge requests closed after the date.
         */
        public AuthoredMergeRequestsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Merge requests closed before the date.
         */
        public AuthoredMergeRequestsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Merge requests closed before the date.
         */
        public AuthoredMergeRequestsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AuthoredMergeRequestsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AuthoredMergeRequestsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AuthoredMergeRequestsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AuthoredMergeRequestsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AuthoredMergeRequestsArgs deployedAfter() {
            return $_arg("deployedAfter");
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AuthoredMergeRequestsArgs deployedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("deployedAfter", options);
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AuthoredMergeRequestsArgs deployedBefore() {
            return $_arg("deployedBefore");
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AuthoredMergeRequestsArgs deployedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("deployedBefore", options);
        }

        /**
         * ID of the deployment.
         */
        public AuthoredMergeRequestsArgs deploymentId() {
            return $_arg("deploymentId");
        }

        /**
         * ID of the deployment.
         */
        public AuthoredMergeRequestsArgs deploymentId(Consumer<CgArgBuilder> options) {
            return $_arg("deploymentId", options);
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AuthoredMergeRequestsArgs environmentName() {
            return $_arg("environmentName");
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AuthoredMergeRequestsArgs environmentName(Consumer<CgArgBuilder> options) {
            return $_arg("environmentName", options);
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AuthoredMergeRequestsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AuthoredMergeRequestsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AuthoredMergeRequestsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AuthoredMergeRequestsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AuthoredMergeRequestsArgs ignoredReviewerUsername() {
            return $_arg("ignoredReviewerUsername");
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AuthoredMergeRequestsArgs ignoredReviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("ignoredReviewerUsername", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public AuthoredMergeRequestsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the merge request.
         */
        public AuthoredMergeRequestsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AuthoredMergeRequestsArgs labels() {
            return $_arg("labels");
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AuthoredMergeRequestsArgs labels(Consumer<CgArgBuilder> options) {
            return $_arg("labels", options);
        }

        /**
         * Merge requests merged after the date.
         */
        public AuthoredMergeRequestsArgs mergedAfter() {
            return $_arg("mergedAfter");
        }

        /**
         * Merge requests merged after the date.
         */
        public AuthoredMergeRequestsArgs mergedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("mergedAfter", options);
        }

        /**
         * Merge requests merged before the date.
         */
        public AuthoredMergeRequestsArgs mergedBefore() {
            return $_arg("mergedBefore");
        }

        /**
         * Merge requests merged before the date.
         */
        public AuthoredMergeRequestsArgs mergedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBefore", options);
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AuthoredMergeRequestsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AuthoredMergeRequestsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AuthoredMergeRequestsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AuthoredMergeRequestsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Reviewer state of the merge request.
         */
        public AuthoredMergeRequestsArgs reviewState() {
            return $_arg("reviewState");
        }

        /**
         * Reviewer state of the merge request.
         */
        public AuthoredMergeRequestsArgs reviewState(Consumer<CgArgBuilder> options) {
            return $_arg("reviewState", options);
        }

        /**
         * Reviewer states of the merge request.
         */
        public AuthoredMergeRequestsArgs reviewStates() {
            return $_arg("reviewStates");
        }

        /**
         * Reviewer states of the merge request.
         */
        public AuthoredMergeRequestsArgs reviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewStates", options);
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AuthoredMergeRequestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AuthoredMergeRequestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AuthoredMergeRequestsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AuthoredMergeRequestsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AuthoredMergeRequestsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AuthoredMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AuthoredMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Usernames of possible approvers.
         */
        public AuthoredMergeRequestsArgs approver() {
            return $_arg("approver");
        }

        /**
         * Usernames of possible approvers.
         */
        public AuthoredMergeRequestsArgs approver(Consumer<CgArgBuilder> options) {
            return $_arg("approver", options);
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AuthoredMergeRequestsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AuthoredMergeRequestsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AuthoredMergeRequestsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AuthoredMergeRequestsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AuthoredMergeRequestsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AuthoredMergeRequestsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Merge requests from archived projects.
         */
        public AuthoredMergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Merge requests from archived projects.
         */
        public AuthoredMergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Username of the assignee.
         */
        public AuthoredMergeRequestsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of the assignee.
         */
        public AuthoredMergeRequestsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public AuthoredMergeRequestsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public AuthoredMergeRequestsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public AuthoredMergeRequestsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public AuthoredMergeRequestsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Username of the reviewer.
         */
        public AuthoredMergeRequestsArgs reviewerUsername() {
            return $_arg("reviewerUsername");
        }

        /**
         * Username of the reviewer.
         */
        public AuthoredMergeRequestsArgs reviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerUsername", options);
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public AuthoredMergeRequestsArgs reviewerWildcardId() {
            return $_arg("reviewerWildcardId");
        }

        /**
         * Filter by reviewer presence. Incompatible with reviewerUsername.
         */
        public AuthoredMergeRequestsArgs reviewerWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerWildcardId", options);
        }

        /**
         * Include merge requests the user is assigned to.
         */
        public AuthoredMergeRequestsArgs includeAssigned() {
            return $_arg("includeAssigned");
        }

        /**
         * Include merge requests the user is assigned to.
         */
        public AuthoredMergeRequestsArgs includeAssigned(Consumer<CgArgBuilder> options) {
            return $_arg("includeAssigned", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuthoredMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AuthoredMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuthoredMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AuthoredMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuthoredMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AuthoredMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuthoredMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AuthoredMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>callouts</code>. The required ones are always parameters of the method.
     */
    public static class CalloutsArgs extends CgFieldBuilder<CalloutsArgs> {

        public CalloutsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CalloutsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CalloutsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CalloutsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CalloutsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CalloutsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CalloutsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CalloutsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CalloutsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>contributedProjects</code>. The required ones are always parameters of the method.
     */
    public static class ContributedProjectsArgs extends CgFieldBuilder<ContributedProjectsArgs> {

        public ContributedProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("sort");
            $_arg("minAccessLevel");
            $_arg("includePersonal");
            $_arg("programmingLanguageName");
            $_arg("active");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query.
         */
        public ContributedProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query.
         */
        public ContributedProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort contributed projects.
         */
        public ContributedProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort contributed projects.
         */
        public ContributedProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public ContributedProjectsArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public ContributedProjectsArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Include personal projects.
         */
        public ContributedProjectsArgs includePersonal() {
            return $_arg("includePersonal");
        }

        /**
         * Include personal projects.
         */
        public ContributedProjectsArgs includePersonal(Consumer<CgArgBuilder> options) {
            return $_arg("includePersonal", options);
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public ContributedProjectsArgs programmingLanguageName() {
            return $_arg("programmingLanguageName");
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public ContributedProjectsArgs programmingLanguageName(Consumer<CgArgBuilder> options) {
            return $_arg("programmingLanguageName", options);
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public ContributedProjectsArgs active() {
            return $_arg("active");
        }

        /**
         * Filters by projects that are not archived and not marked for deletion.
         */
        public ContributedProjectsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContributedProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ContributedProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContributedProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ContributedProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContributedProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ContributedProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContributedProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ContributedProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>emails</code>. The required ones are always parameters of the method.
     */
    public static class EmailsArgs extends CgFieldBuilder<EmailsArgs> {

        public EmailsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EmailsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EmailsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EmailsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EmailsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EmailsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EmailsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EmailsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EmailsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>events</code>. The required ones are always parameters of the method.
     */
    public static class EventsArgs extends CgFieldBuilder<EventsArgs> {

        public EventsArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter events by type. Defaults to all events.
         */
        public EventsArgs filter() {
            return $_arg("filter");
        }

        /**
         * Filter events by type. Defaults to all events.
         */
        public EventsArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupCallouts</code>. The required ones are always parameters of the method.
     */
    public static class GroupCalloutsArgs extends CgFieldBuilder<GroupCalloutsArgs> {

        public GroupCalloutsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupCalloutsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupCalloutsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupCalloutsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupCalloutsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupCalloutsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupCalloutsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupCalloutsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupCalloutsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groupMemberships</code>. The required ones are always parameters of the method.
     */
    public static class GroupMembershipsArgs extends CgFieldBuilder<GroupMembershipsArgs> {

        public GroupMembershipsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupMembershipsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupMembershipsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupMembershipsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupMembershipsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupMembershipsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupMembershipsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupMembershipsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupMembershipsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>groups</code>. The required ones are always parameters of the method.
     */
    public static class GroupsArgs extends CgFieldBuilder<GroupsArgs> {

        public GroupsArgs $_addAllArgs() {
            $_arg("permissionScope");
            $_arg("search");
            $_arg("soloOwned");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by permissions the user has on groups.
         */
        public GroupsArgs permissionScope() {
            return $_arg("permissionScope");
        }

        /**
         * Filter by permissions the user has on groups.
         */
        public GroupsArgs permissionScope(Consumer<CgArgBuilder> options) {
            return $_arg("permissionScope", options);
        }

        /**
         * Search by group name or path.
         */
        public GroupsArgs search() {
            return $_arg("search");
        }

        /**
         * Search by group name or path.
         */
        public GroupsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * When true, returns only groups in the current organization where the user is the sole owner.
         */
        public GroupsArgs soloOwned() {
            return $_arg("soloOwned");
        }

        /**
         * When true, returns only groups in the current organization where the user is the sole owner.
         */
        public GroupsArgs soloOwned(Consumer<CgArgBuilder> options) {
            return $_arg("soloOwned", options);
        }

        /**
         * Sort groups by given criteria.
         */
        public GroupsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort groups by given criteria.
         */
        public GroupsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GroupsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GroupsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GroupsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GroupsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>namespaceCommitEmails</code>. The required ones are always parameters of the method.
     */
    public static class NamespaceCommitEmailsArgs extends CgFieldBuilder<NamespaceCommitEmailsArgs> {

        public NamespaceCommitEmailsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NamespaceCommitEmailsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public NamespaceCommitEmailsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NamespaceCommitEmailsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public NamespaceCommitEmailsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NamespaceCommitEmailsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public NamespaceCommitEmailsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NamespaceCommitEmailsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public NamespaceCommitEmailsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>organizations</code>. The required ones are always parameters of the method.
     */
    public static class OrganizationsArgs extends CgFieldBuilder<OrganizationsArgs> {

        public OrganizationsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("excludeDefault");
            $_arg("state");
            $_arg("soloOwned");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query, which can be for the organization name or a path.
         */
        public OrganizationsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query, which can be for the organization name or a path.
         */
        public OrganizationsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Excludes the Default organization from results. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs excludeDefault() {
            return $_arg("excludeDefault");
        }

        /**
         * Excludes the Default organization from results. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs excludeDefault(Consumer<CgArgBuilder> options) {
            return $_arg("excludeDefault", options);
        }

        /**
         * Filter organizations by state. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs state() {
            return $_arg("state");
        }

        /**
         * Filter organizations by state. Introduced in GitLab 19.1: Status: Experiment.
         */
        public OrganizationsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * When true, returns only organizations solely owned by the user.
         */
        public OrganizationsArgs soloOwned() {
            return $_arg("soloOwned");
        }

        /**
         * When true, returns only organizations solely owned by the user.
         */
        public OrganizationsArgs soloOwned(Consumer<CgArgBuilder> options) {
            return $_arg("soloOwned", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public OrganizationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public OrganizationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public OrganizationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public OrganizationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>personalAccessTokens</code>. The required ones are always parameters of the method.
     */
    public static class PersonalAccessTokensArgs extends CgFieldBuilder<PersonalAccessTokensArgs> {

        public PersonalAccessTokensArgs $_addAllArgs() {
            $_arg("id");
            $_arg("search");
            $_arg("sort");
            $_arg("state");
            $_arg("revoked");
            $_arg("expiresBefore");
            $_arg("expiresAfter");
            $_arg("createdBefore");
            $_arg("createdAfter");
            $_arg("lastUsedBefore");
            $_arg("lastUsedAfter");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter personal access tokens by ID.
         */
        public PersonalAccessTokensArgs id() {
            return $_arg("id");
        }

        /**
         * Filter personal access tokens by ID.
         */
        public PersonalAccessTokensArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }

        /**
         * Query to search personal access tokens by name.
         */
        public PersonalAccessTokensArgs search() {
            return $_arg("search");
        }

        /**
         * Query to search personal access tokens by name.
         */
        public PersonalAccessTokensArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort personal access tokens by the given criteria. Default is `expires_at_asc`.
         */
        public PersonalAccessTokensArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort personal access tokens by the given criteria. Default is `expires_at_asc`.
         */
        public PersonalAccessTokensArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter personal access tokens by state.
         */
        public PersonalAccessTokensArgs state() {
            return $_arg("state");
        }

        /**
         * Filter personal access tokens by state.
         */
        public PersonalAccessTokensArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter personal access tokens by their revoked status.
         */
        public PersonalAccessTokensArgs revoked() {
            return $_arg("revoked");
        }

        /**
         * Filter personal access tokens by their revoked status.
         */
        public PersonalAccessTokensArgs revoked(Consumer<CgArgBuilder> options) {
            return $_arg("revoked", options);
        }

        /**
         * Filter personal access tokens that expire before the specified date.
         */
        public PersonalAccessTokensArgs expiresBefore() {
            return $_arg("expiresBefore");
        }

        /**
         * Filter personal access tokens that expire before the specified date.
         */
        public PersonalAccessTokensArgs expiresBefore(Consumer<CgArgBuilder> options) {
            return $_arg("expiresBefore", options);
        }

        /**
         * Filter personal access tokens that expire after the specified date.
         */
        public PersonalAccessTokensArgs expiresAfter() {
            return $_arg("expiresAfter");
        }

        /**
         * Filter personal access tokens that expire after the specified date.
         */
        public PersonalAccessTokensArgs expiresAfter(Consumer<CgArgBuilder> options) {
            return $_arg("expiresAfter", options);
        }

        /**
         * Filter personal access tokens created before the timestamp.
         */
        public PersonalAccessTokensArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Filter personal access tokens created before the timestamp.
         */
        public PersonalAccessTokensArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Filter personal access tokens created after the timestamp.
         */
        public PersonalAccessTokensArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Filter personal access tokens created after the timestamp.
         */
        public PersonalAccessTokensArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Filter personal access tokens last used before the timestamp.
         */
        public PersonalAccessTokensArgs lastUsedBefore() {
            return $_arg("lastUsedBefore");
        }

        /**
         * Filter personal access tokens last used before the timestamp.
         */
        public PersonalAccessTokensArgs lastUsedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("lastUsedBefore", options);
        }

        /**
         * Filter personal access tokens last used after the timestamp.
         */
        public PersonalAccessTokensArgs lastUsedAfter() {
            return $_arg("lastUsedAfter");
        }

        /**
         * Filter personal access tokens last used after the timestamp.
         */
        public PersonalAccessTokensArgs lastUsedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("lastUsedAfter", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PersonalAccessTokensArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PersonalAccessTokensArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PersonalAccessTokensArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PersonalAccessTokensArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PersonalAccessTokensArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PersonalAccessTokensArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PersonalAccessTokensArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PersonalAccessTokensArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>projectMemberships</code>. The required ones are always parameters of the method.
     */
    public static class ProjectMembershipsArgs extends CgFieldBuilder<ProjectMembershipsArgs> {

        public ProjectMembershipsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectMembershipsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ProjectMembershipsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectMembershipsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ProjectMembershipsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectMembershipsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ProjectMembershipsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectMembershipsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ProjectMembershipsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>reviewRequestedMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class ReviewRequestedMergeRequestsArgs extends CgFieldBuilder<ReviewRequestedMergeRequestsArgs> {

        public ReviewRequestedMergeRequestsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("approvedBy");
            $_arg("releaseTag");
            $_arg("iids");
            $_arg("mergedBy");
            $_arg("myReactionEmoji");
            $_arg("or");
            $_arg("sourceBranches");
            $_arg("targetBranches");
            $_arg("state");
            $_arg("draft");
            $_arg("blobPath");
            $_arg("closedAfter");
            $_arg("closedBefore");
            $_arg("createdAfter");
            $_arg("createdBefore");
            $_arg("deployedAfter");
            $_arg("deployedBefore");
            $_arg("deploymentId");
            $_arg("environmentName");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("ignoredReviewerUsername");
            $_arg("labelName");
            $_arg("labels");
            $_arg("mergedAfter");
            $_arg("mergedBefore");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("reviewState");
            $_arg("reviewStates");
            $_arg("sort");
            $_arg("subscribed");
            $_arg("not");
            $_arg("approver");
            $_arg("groupId");
            $_arg("projectPath");
            $_arg("projectId");
            $_arg("includeArchived");
            $_arg("authorUsername");
            $_arg("assigneeUsername");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public ReviewRequestedMergeRequestsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public ReviewRequestedMergeRequestsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public ReviewRequestedMergeRequestsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public ReviewRequestedMergeRequestsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Usernames of the approvers.
         */
        public ReviewRequestedMergeRequestsArgs approvedBy() {
            return $_arg("approvedBy");
        }

        /**
         * Usernames of the approvers.
         */
        public ReviewRequestedMergeRequestsArgs approvedBy(Consumer<CgArgBuilder> options) {
            return $_arg("approvedBy", options);
        }

        /**
         * Filter by release tag.
         */
        public ReviewRequestedMergeRequestsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Filter by release tag.
         */
        public ReviewRequestedMergeRequestsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public ReviewRequestedMergeRequestsArgs iids() {
            return $_arg("iids");
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public ReviewRequestedMergeRequestsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Username of the merger.
         */
        public ReviewRequestedMergeRequestsArgs mergedBy() {
            return $_arg("mergedBy");
        }

        /**
         * Username of the merger.
         */
        public ReviewRequestedMergeRequestsArgs mergedBy(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBy", options);
        }

        /**
         * Filter by your reaction emoji.
         */
        public ReviewRequestedMergeRequestsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by your reaction emoji.
         */
        public ReviewRequestedMergeRequestsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ReviewRequestedMergeRequestsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ReviewRequestedMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public ReviewRequestedMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection, options);
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public ReviewRequestedMergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public ReviewRequestedMergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public ReviewRequestedMergeRequestsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public ReviewRequestedMergeRequestsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public ReviewRequestedMergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public ReviewRequestedMergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Limit result to draft merge requests.
         */
        public ReviewRequestedMergeRequestsArgs draft() {
            return $_arg("draft");
        }

        /**
         * Limit result to draft merge requests.
         */
        public ReviewRequestedMergeRequestsArgs draft(Consumer<CgArgBuilder> options) {
            return $_arg("draft", options);
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public ReviewRequestedMergeRequestsArgs blobPath() {
            return $_arg("blobPath");
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public ReviewRequestedMergeRequestsArgs blobPath(Consumer<CgArgBuilder> options) {
            return $_arg("blobPath", options);
        }

        /**
         * Merge requests closed after the date.
         */
        public ReviewRequestedMergeRequestsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Merge requests closed after the date.
         */
        public ReviewRequestedMergeRequestsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Merge requests closed before the date.
         */
        public ReviewRequestedMergeRequestsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Merge requests closed before the date.
         */
        public ReviewRequestedMergeRequestsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Merge requests created after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Merge requests created after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Merge requests created before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Merge requests created before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs deployedAfter() {
            return $_arg("deployedAfter");
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs deployedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("deployedAfter", options);
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs deployedBefore() {
            return $_arg("deployedBefore");
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs deployedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("deployedBefore", options);
        }

        /**
         * ID of the deployment.
         */
        public ReviewRequestedMergeRequestsArgs deploymentId() {
            return $_arg("deploymentId");
        }

        /**
         * ID of the deployment.
         */
        public ReviewRequestedMergeRequestsArgs deploymentId(Consumer<CgArgBuilder> options) {
            return $_arg("deploymentId", options);
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public ReviewRequestedMergeRequestsArgs environmentName() {
            return $_arg("environmentName");
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public ReviewRequestedMergeRequestsArgs environmentName(Consumer<CgArgBuilder> options) {
            return $_arg("environmentName", options);
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public ReviewRequestedMergeRequestsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public ReviewRequestedMergeRequestsArgs ignoredReviewerUsername() {
            return $_arg("ignoredReviewerUsername");
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public ReviewRequestedMergeRequestsArgs ignoredReviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("ignoredReviewerUsername", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public ReviewRequestedMergeRequestsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the merge request.
         */
        public ReviewRequestedMergeRequestsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public ReviewRequestedMergeRequestsArgs labels() {
            return $_arg("labels");
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public ReviewRequestedMergeRequestsArgs labels(Consumer<CgArgBuilder> options) {
            return $_arg("labels", options);
        }

        /**
         * Merge requests merged after the date.
         */
        public ReviewRequestedMergeRequestsArgs mergedAfter() {
            return $_arg("mergedAfter");
        }

        /**
         * Merge requests merged after the date.
         */
        public ReviewRequestedMergeRequestsArgs mergedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("mergedAfter", options);
        }

        /**
         * Merge requests merged before the date.
         */
        public ReviewRequestedMergeRequestsArgs mergedBefore() {
            return $_arg("mergedBefore");
        }

        /**
         * Merge requests merged before the date.
         */
        public ReviewRequestedMergeRequestsArgs mergedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBefore", options);
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public ReviewRequestedMergeRequestsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public ReviewRequestedMergeRequestsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public ReviewRequestedMergeRequestsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public ReviewRequestedMergeRequestsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Reviewer state of the merge request.
         */
        public ReviewRequestedMergeRequestsArgs reviewState() {
            return $_arg("reviewState");
        }

        /**
         * Reviewer state of the merge request.
         */
        public ReviewRequestedMergeRequestsArgs reviewState(Consumer<CgArgBuilder> options) {
            return $_arg("reviewState", options);
        }

        /**
         * Reviewer states of the merge request.
         */
        public ReviewRequestedMergeRequestsArgs reviewStates() {
            return $_arg("reviewStates");
        }

        /**
         * Reviewer states of the merge request.
         */
        public ReviewRequestedMergeRequestsArgs reviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewStates", options);
        }

        /**
         * Sort merge requests by the criteria.
         */
        public ReviewRequestedMergeRequestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort merge requests by the criteria.
         */
        public ReviewRequestedMergeRequestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public ReviewRequestedMergeRequestsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public ReviewRequestedMergeRequestsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public ReviewRequestedMergeRequestsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public ReviewRequestedMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public ReviewRequestedMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Usernames of possible approvers.
         */
        public ReviewRequestedMergeRequestsArgs approver() {
            return $_arg("approver");
        }

        /**
         * Usernames of possible approvers.
         */
        public ReviewRequestedMergeRequestsArgs approver(Consumer<CgArgBuilder> options) {
            return $_arg("approver", options);
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public ReviewRequestedMergeRequestsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public ReviewRequestedMergeRequestsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public ReviewRequestedMergeRequestsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public ReviewRequestedMergeRequestsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public ReviewRequestedMergeRequestsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public ReviewRequestedMergeRequestsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Merge requests from archived projects.
         */
        public ReviewRequestedMergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Merge requests from archived projects.
         */
        public ReviewRequestedMergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Username of the author.
         */
        public ReviewRequestedMergeRequestsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Username of the author.
         */
        public ReviewRequestedMergeRequestsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Username of the assignee.
         */
        public ReviewRequestedMergeRequestsArgs assigneeUsername() {
            return $_arg("assigneeUsername");
        }

        /**
         * Username of the assignee.
         */
        public ReviewRequestedMergeRequestsArgs assigneeUsername(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsername", options);
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public ReviewRequestedMergeRequestsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the merge request.
         */
        public ReviewRequestedMergeRequestsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public ReviewRequestedMergeRequestsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee presence. Incompatible with assigneeUsernames and assigneeUsername.
         */
        public ReviewRequestedMergeRequestsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReviewRequestedMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReviewRequestedMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReviewRequestedMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReviewRequestedMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReviewRequestedMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReviewRequestedMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReviewRequestedMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReviewRequestedMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>savedReplies</code>. The required ones are always parameters of the method.
     */
    public static class SavedRepliesArgs extends CgFieldBuilder<SavedRepliesArgs> {

        public SavedRepliesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedRepliesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SavedRepliesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedRepliesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SavedRepliesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedRepliesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SavedRepliesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedRepliesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SavedRepliesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>savedReply</code>. The required ones are always parameters of the method.
     */
    public static class SavedReplyArgs extends CgFieldBuilder<SavedReplyArgs> {

        public SavedReplyArgs $_addAllArgs() {
            $_arg("id");
            return this;
        }

        /**
         * ID of a saved reply.
         */
        public SavedReplyArgs id() {
            return $_arg("id");
        }

        /**
         * ID of a saved reply.
         */
        public SavedReplyArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>snippets</code>. The required ones are always parameters of the method.
     */
    public static class SnippetsArgs extends CgFieldBuilder<SnippetsArgs> {

        public SnippetsArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("visibility");
            $_arg("type");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Array of global snippet IDs. For example, `gid://gitlab/ProjectSnippet/1`.
         */
        public SnippetsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Array of global snippet IDs. For example, `gid://gitlab/ProjectSnippet/1`.
         */
        public SnippetsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Visibility of the snippet.
         */
        public SnippetsArgs visibility() {
            return $_arg("visibility");
        }

        /**
         * Visibility of the snippet.
         */
        public SnippetsArgs visibility(Consumer<CgArgBuilder> options) {
            return $_arg("visibility", options);
        }

        /**
         * Type of snippet.
         */
        public SnippetsArgs type() {
            return $_arg("type");
        }

        /**
         * Type of snippet.
         */
        public SnippetsArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public SnippetsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public SnippetsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public SnippetsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public SnippetsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>starredProjects</code>. The required ones are always parameters of the method.
     */
    public static class StarredProjectsArgs extends CgFieldBuilder<StarredProjectsArgs> {

        public StarredProjectsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("active");
            $_arg("sort");
            $_arg("minAccessLevel");
            $_arg("programmingLanguageName");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query.
         */
        public StarredProjectsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query.
         */
        public StarredProjectsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filters by projects that are not archived and not scheduled for deletion.
         */
        public StarredProjectsArgs active() {
            return $_arg("active");
        }

        /**
         * Filters by projects that are not archived and not scheduled for deletion.
         */
        public StarredProjectsArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * List starred projects by sort order.
         */
        public StarredProjectsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List starred projects by sort order.
         */
        public StarredProjectsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public StarredProjectsArgs minAccessLevel() {
            return $_arg("minAccessLevel");
        }

        /**
         * Return only projects where current user has at least the specified access level.
         */
        public StarredProjectsArgs minAccessLevel(Consumer<CgArgBuilder> options) {
            return $_arg("minAccessLevel", options);
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public StarredProjectsArgs programmingLanguageName() {
            return $_arg("programmingLanguageName");
        }

        /**
         * Filter projects by programming language name (case insensitive). For example: `css` or `ruby`.
         */
        public StarredProjectsArgs programmingLanguageName(Consumer<CgArgBuilder> options) {
            return $_arg("programmingLanguageName", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StarredProjectsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StarredProjectsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StarredProjectsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StarredProjectsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StarredProjectsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StarredProjectsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StarredProjectsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StarredProjectsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>timelogs</code>. The required ones are always parameters of the method.
     */
    public static class TimelogsArgs extends CgFieldBuilder<TimelogsArgs> {

        public TimelogsArgs $_addAllArgs() {
            $_arg("startDate");
            $_arg("endDate");
            $_arg("startTime");
            $_arg("endTime");
            $_arg("projectId");
            $_arg("groupId");
            $_arg("username");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * List timelogs within a date range where the logged date is equal to or after startDate.
         */
        public TimelogsArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * List timelogs within a date range where the logged date is equal to or after startDate.
         */
        public TimelogsArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * List timelogs within a date range where the logged date is equal to or before endDate.
         */
        public TimelogsArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * List timelogs within a date range where the logged date is equal to or before endDate.
         */
        public TimelogsArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * List timelogs within a time range where the logged time is equal to or after startTime.
         */
        public TimelogsArgs startTime() {
            return $_arg("startTime");
        }

        /**
         * List timelogs within a time range where the logged time is equal to or after startTime.
         */
        public TimelogsArgs startTime(Consumer<CgArgBuilder> options) {
            return $_arg("startTime", options);
        }

        /**
         * List timelogs within a time range where the logged time is equal to or before endTime.
         */
        public TimelogsArgs endTime() {
            return $_arg("endTime");
        }

        /**
         * List timelogs within a time range where the logged time is equal to or before endTime.
         */
        public TimelogsArgs endTime(Consumer<CgArgBuilder> options) {
            return $_arg("endTime", options);
        }

        /**
         * List timelogs for a project.
         */
        public TimelogsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * List timelogs for a project.
         */
        public TimelogsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * List timelogs for a group.
         */
        public TimelogsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * List timelogs for a group.
         */
        public TimelogsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * List timelogs for a user.
         */
        public TimelogsArgs username() {
            return $_arg("username");
        }

        /**
         * List timelogs for a user.
         */
        public TimelogsArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }

        /**
         * List timelogs in a particular order.
         */
        public TimelogsArgs sort() {
            return $_arg("sort");
        }

        /**
         * List timelogs in a particular order.
         */
        public TimelogsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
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

    /**
     * Arguments of <code>todos</code>. The required ones are always parameters of the method.
     */
    public static class TodosArgs extends CgFieldBuilder<TodosArgs> {

        public TodosArgs $_addAllArgs() {
            $_arg("action");
            $_arg("authorId");
            $_arg("projectId");
            $_arg("groupId");
            $_arg("state");
            $_arg("isSnoozed");
            $_arg("type");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Action to be filtered.
         */
        public TodosArgs action() {
            return $_arg("action");
        }

        /**
         * Action to be filtered.
         */
        public TodosArgs action(Consumer<CgArgBuilder> options) {
            return $_arg("action", options);
        }

        /**
         * ID of an author.
         */
        public TodosArgs authorId() {
            return $_arg("authorId");
        }

        /**
         * ID of an author.
         */
        public TodosArgs authorId(Consumer<CgArgBuilder> options) {
            return $_arg("authorId", options);
        }

        /**
         * ID of a project.
         */
        public TodosArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * ID of a project.
         */
        public TodosArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * ID of a group.
         */
        public TodosArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * ID of a group.
         */
        public TodosArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * State of the todo.
         */
        public TodosArgs state() {
            return $_arg("state");
        }

        /**
         * State of the todo.
         */
        public TodosArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Whether the to-do item is snoozed.
         */
        public TodosArgs isSnoozed() {
            return $_arg("isSnoozed");
        }

        /**
         * Whether the to-do item is snoozed.
         */
        public TodosArgs isSnoozed(Consumer<CgArgBuilder> options) {
            return $_arg("isSnoozed", options);
        }

        /**
         * Type of the todo.
         */
        public TodosArgs type() {
            return $_arg("type");
        }

        /**
         * Type of the todo.
         */
        public TodosArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Sort todos by given criteria.
         */
        public TodosArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort todos by given criteria.
         */
        public TodosArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TodosArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TodosArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TodosArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TodosArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TodosArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TodosArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TodosArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TodosArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>userAchievements</code>. The required ones are always parameters of the method.
     */
    public static class UserAchievementsArgs extends CgFieldBuilder<UserAchievementsArgs> {

        public UserAchievementsArgs $_addAllArgs() {
            $_arg("includeHidden");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Indicates whether or not achievements hidden from the profile should be included in the result.
         */
        public UserAchievementsArgs includeHidden() {
            return $_arg("includeHidden");
        }

        /**
         * Indicates whether or not achievements hidden from the profile should be included in the result.
         */
        public UserAchievementsArgs includeHidden(Consumer<CgArgBuilder> options) {
            return $_arg("includeHidden", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAchievementsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public UserAchievementsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAchievementsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public UserAchievementsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAchievementsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public UserAchievementsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAchievementsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public UserAchievementsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>workspaces</code>. The required ones are always parameters of the method.
     */
    public static class WorkspacesArgs extends CgFieldBuilder<WorkspacesArgs> {

        public WorkspacesArgs $_addAllArgs() {
            $_arg("ids");
            $_arg("projectIds");
            $_arg("actualStates");
            $_arg("agentIds");
            $_arg("includeActualStates");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter workspaces by workspace GlobalIDs. For example, `["gid://gitlab/RemoteDevelopment::Workspace/1"]`.
         */
        public WorkspacesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds() {
            return $_arg("projectIds");
        }

        /**
         * Filter workspaces by project GlobalIDs.
         */
        public WorkspacesArgs projectIds(Consumer<CgArgBuilder> options) {
            return $_arg("projectIds", options);
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates() {
            return $_arg("actualStates");
        }

        /**
         * Filter workspaces by actual states.
         */
        public WorkspacesArgs actualStates(Consumer<CgArgBuilder> options) {
            return $_arg("actualStates", options);
        }

        /**
         * Filter workspaces by agent GlobalIDs.
         */
        public WorkspacesArgs agentIds() {
            return $_arg("agentIds");
        }

        /**
         * Filter workspaces by agent GlobalIDs.
         */
        public WorkspacesArgs agentIds(Consumer<CgArgBuilder> options) {
            return $_arg("agentIds", options);
        }

        /**
         * Filter workspaces by actual states. Deprecated in GitLab 16.7: Use actual_states instead.
         *
         * @deprecated Use actual_states instead. Deprecated in GitLab 16.7.
         */
        @Deprecated
        public WorkspacesArgs includeActualStates() {
            return $_arg("includeActualStates");
        }

        /**
         * Filter workspaces by actual states. Deprecated in GitLab 16.7: Use actual_states instead.
         *
         * @deprecated Use actual_states instead. Deprecated in GitLab 16.7.
         */
        @Deprecated
        public WorkspacesArgs includeActualStates(Consumer<CgArgBuilder> options) {
            return $_arg("includeActualStates", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkspacesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkspacesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkspacesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkspacesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
