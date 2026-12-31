package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The currently authenticated GitLab user.
 */
public class CurrentUserCgBuilder extends CgTypeBuilder<CurrentUserCgBuilder> {

    public CurrentUserCgBuilder() {
        super("CurrentUser");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CurrentUserCgBuilder $_addAllFields() {
        $_field("active");
        $_field("admin");
        $_field("avatarUrl");
        $_field("bio");
        $_field("bot");
        $_field("commitEmail");
        $_field("compositeIdentityEnforced");
        $_field("createdAt");
        $_field("discord");
        $_field("duoClassicChatAvailable");
        $_field("github");
        $_field("gitpodEnabled");
        $_field("groupCount");
        $_field("human");
        $_field("id");
        $_field("jobTitle");
        $_field("lastActivityOn");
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
    public CurrentUserCgBuilder active() {
        return $_field("active");
    }

    /**
     * Indicates if the user is active.
     */
    public CurrentUserCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the user is an instance administrator.
     */
    public CurrentUserCgBuilder admin() {
        return $_field("admin");
    }

    /**
     * Indicates if the user is an instance administrator.
     */
    public CurrentUserCgBuilder admin(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("admin", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests assigned to the user.
     */
    public CurrentUserCgBuilder assignedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("assignedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests assigned to the user.
     */
    public CurrentUserCgBuilder assignedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("assignedMergeRequests", selection);
    }

    /**
     * Merge requests assigned to the user.
     */
    public CurrentUserCgBuilder assignedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<AssignedMergeRequestsArgs> options) {
        return $_field("assignedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new AssignedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests assigned to the user.
     */
    public CurrentUserCgBuilder assignedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<AssignedMergeRequestsArgs> options) {
        return $_field("assignedMergeRequests", selection, new AssignedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests the current user is an assignee or a reviewer of.
     */
    public CurrentUserCgBuilder assigneeOrReviewerMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("assigneeOrReviewerMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests the current user is an assignee or a reviewer of.
     */
    public CurrentUserCgBuilder assigneeOrReviewerMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("assigneeOrReviewerMergeRequests", selection);
    }

    /**
     * Merge requests the current user is an assignee or a reviewer of.
     */
    public CurrentUserCgBuilder assigneeOrReviewerMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<AssigneeOrReviewerMergeRequestsArgs> options) {
        return $_field("assigneeOrReviewerMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new AssigneeOrReviewerMergeRequestsArgs(), options);
    }

    /**
     * Merge requests the current user is an assignee or a reviewer of.
     */
    public CurrentUserCgBuilder assigneeOrReviewerMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<AssigneeOrReviewerMergeRequestsArgs> options) {
        return $_field("assigneeOrReviewerMergeRequests", selection, new AssigneeOrReviewerMergeRequestsArgs(), options);
    }

    /**
     * Merge requests authored by the user.
     */
    public CurrentUserCgBuilder authoredMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("authoredMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests authored by the user.
     */
    public CurrentUserCgBuilder authoredMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("authoredMergeRequests", selection);
    }

    /**
     * Merge requests authored by the user.
     */
    public CurrentUserCgBuilder authoredMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<AuthoredMergeRequestsArgs> options) {
        return $_field("authoredMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new AuthoredMergeRequestsArgs(), options);
    }

    /**
     * Merge requests authored by the user.
     */
    public CurrentUserCgBuilder authoredMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<AuthoredMergeRequestsArgs> options) {
        return $_field("authoredMergeRequests", selection, new AuthoredMergeRequestsArgs(), options);
    }

    /**
     * URL of the user's avatar.
     */
    public CurrentUserCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * URL of the user's avatar.
     */
    public CurrentUserCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Bio of the user.
     */
    public CurrentUserCgBuilder bio() {
        return $_field("bio");
    }

    /**
     * Bio of the user.
     */
    public CurrentUserCgBuilder bio(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bio", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the user is a bot.
     */
    public CurrentUserCgBuilder bot() {
        return $_field("bot");
    }

    /**
     * Indicates if the user is a bot.
     */
    public CurrentUserCgBuilder bot(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bot", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User callouts that belong to the user.
     */
    public CurrentUserCgBuilder callouts(Consumer<UserCalloutConnectionCgBuilder> selection) {
        return $_field("callouts", new UserCalloutConnectionCgBuilder(), selection);
    }

    /**
     * User callouts that belong to the user.
     */
    public CurrentUserCgBuilder callouts(UserCalloutConnectionCgBuilder selection) {
        return $_field("callouts", selection);
    }

    /**
     * User callouts that belong to the user.
     */
    public CurrentUserCgBuilder callouts(Consumer<UserCalloutConnectionCgBuilder> selection, Consumer<CalloutsArgs> options) {
        return $_field("callouts", new UserCalloutConnectionCgBuilder(), selection, new CalloutsArgs(), options);
    }

    /**
     * User callouts that belong to the user.
     */
    public CurrentUserCgBuilder callouts(UserCalloutConnectionCgBuilder selection, Consumer<CalloutsArgs> options) {
        return $_field("callouts", selection, new CalloutsArgs(), options);
    }

    /**
     * List of additional contexts enabled for Code Suggestions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder codeSuggestionsContexts() {
        return $_field("codeSuggestionsContexts");
    }

    /**
     * List of additional contexts enabled for Code Suggestions. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder codeSuggestionsContexts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codeSuggestionsContexts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's default commit email.
     */
    public CurrentUserCgBuilder commitEmail() {
        return $_field("commitEmail");
    }

    /**
     * User's default commit email.
     */
    public CurrentUserCgBuilder commitEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if composite identity is enforced for the user.
     */
    public CurrentUserCgBuilder compositeIdentityEnforced() {
        return $_field("compositeIdentityEnforced");
    }

    /**
     * Indicates if composite identity is enforced for the user.
     */
    public CurrentUserCgBuilder compositeIdentityEnforced(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("compositeIdentityEnforced", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Projects the user has contributed to.
     */
    public CurrentUserCgBuilder contributedProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("contributedProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects the user has contributed to.
     */
    public CurrentUserCgBuilder contributedProjects(ProjectConnectionCgBuilder selection) {
        return $_field("contributedProjects", selection);
    }

    /**
     * Projects the user has contributed to.
     */
    public CurrentUserCgBuilder contributedProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<ContributedProjectsArgs> options) {
        return $_field("contributedProjects", new ProjectConnectionCgBuilder(), selection, new ContributedProjectsArgs(), options);
    }

    /**
     * Projects the user has contributed to.
     */
    public CurrentUserCgBuilder contributedProjects(ProjectConnectionCgBuilder selection, Consumer<ContributedProjectsArgs> options) {
        return $_field("contributedProjects", selection, new ContributedProjectsArgs(), options);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder contributionCalendar(Consumer<UserContributionCalendarCgBuilder> selection) {
        return $_field("contributionCalendar", new UserContributionCalendarCgBuilder(), selection);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder contributionCalendar(UserContributionCalendarCgBuilder selection) {
        return $_field("contributionCalendar", selection);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder contributionCalendar(Consumer<UserContributionCalendarCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionCalendar", new UserContributionCalendarCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Contribution calendar of the user: the profile page activity heatmap for the past year. Null when the current user cannot read the profile. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder contributionCalendar(UserContributionCalendarCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributionCalendar", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the user was created.
     */
    public CurrentUserCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the user was created.
     */
    public CurrentUserCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Credits usage for the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder creditsUsage(Consumer<GitlabSubscriptionUserCreditsUsageCgBuilder> selection) {
        return $_field("creditsUsage", new GitlabSubscriptionUserCreditsUsageCgBuilder(), selection);
    }

    /**
     * GitLab Credits usage for the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder creditsUsage(GitlabSubscriptionUserCreditsUsageCgBuilder selection) {
        return $_field("creditsUsage", selection);
    }

    /**
     * GitLab Credits usage for the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder creditsUsage(Consumer<GitlabSubscriptionUserCreditsUsageCgBuilder> selection, Consumer<CreditsUsageArgs> options) {
        return $_field("creditsUsage", new GitlabSubscriptionUserCreditsUsageCgBuilder(), selection, new CreditsUsageArgs(), options);
    }

    /**
     * GitLab Credits usage for the current user. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder creditsUsage(GitlabSubscriptionUserCreditsUsageCgBuilder selection, Consumer<CreditsUsageArgs> options) {
        return $_field("creditsUsage", selection, new CreditsUsageArgs(), options);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public CurrentUserCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public CurrentUserCgBuilder customAttributes(CustomAttributeCgBuilder selection) {
        return $_field("customAttributes", selection);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public CurrentUserCgBuilder customAttributes(Consumer<CustomAttributeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", new CustomAttributeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom attributes of the user. Only available to admins.
     */
    public CurrentUserCgBuilder customAttributes(CustomAttributeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customAttributes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Discord ID of the user.
     */
    public CurrentUserCgBuilder discord() {
        return $_field("discord");
    }

    /**
     * Discord ID of the user.
     */
    public CurrentUserCgBuilder discord(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discord", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User access to AI chat feature. Introduced in GitLab 16.8: Status: Experiment.
     */
    public CurrentUserCgBuilder duoChatAvailable() {
        return $_field("duoChatAvailable");
    }

    /**
     * User access to AI chat feature. Introduced in GitLab 16.8: Status: Experiment.
     */
    public CurrentUserCgBuilder duoChatAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoChatAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of available features for AI chat. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CurrentUserCgBuilder duoChatAvailableFeatures() {
        return $_field("duoChatAvailableFeatures");
    }

    /**
     * List of available features for AI chat. Introduced in GitLab 17.6: Status: Experiment.
     */
    public CurrentUserCgBuilder duoChatAvailableFeatures(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoChatAvailableFeatures", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User access to GitLab Duo Chat (non-agentic) feature.
     */
    public CurrentUserCgBuilder duoClassicChatAvailable() {
        return $_field("duoClassicChatAvailable");
    }

    /**
     * User access to GitLab Duo Chat (non-agentic) feature.
     */
    public CurrentUserCgBuilder duoClassicChatAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoClassicChatAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User access to code suggestions feature. Introduced in GitLab 16.8: Status: Experiment.
     */
    public CurrentUserCgBuilder duoCodeSuggestionsAvailable() {
        return $_field("duoCodeSuggestionsAvailable");
    }

    /**
     * User access to code suggestions feature. Introduced in GitLab 16.8: Status: Experiment.
     */
    public CurrentUserCgBuilder duoCodeSuggestionsAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoCodeSuggestionsAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo status for the user.
     */
    public CurrentUserCgBuilder duoStatus(Consumer<UserDuoStatusCgBuilder> selection) {
        return $_field("duoStatus", new UserDuoStatusCgBuilder(), selection);
    }

    /**
     * Duo status for the user.
     */
    public CurrentUserCgBuilder duoStatus(UserDuoStatusCgBuilder selection) {
        return $_field("duoStatus", selection);
    }

    /**
     * Duo status for the user.
     */
    public CurrentUserCgBuilder duoStatus(Consumer<UserDuoStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoStatus", new UserDuoStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Duo status for the user.
     */
    public CurrentUserCgBuilder duoStatus(UserDuoStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User email. Deprecated in GitLab 13.7: Renamed.
     *
     * @deprecated Renamed. Use `User.publicEmail` instead. Deprecated in GitLab 13.7.
     */
    @Deprecated
    public CurrentUserCgBuilder email() {
        return $_field("email");
    }

    /**
     * User email. Deprecated in GitLab 13.7: Renamed.
     *
     * @deprecated Renamed. Use `User.publicEmail` instead. Deprecated in GitLab 13.7.
     */
    @Deprecated
    public CurrentUserCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's email addresses.
     */
    public CurrentUserCgBuilder emails(Consumer<EmailConnectionCgBuilder> selection) {
        return $_field("emails", new EmailConnectionCgBuilder(), selection);
    }

    /**
     * User's email addresses.
     */
    public CurrentUserCgBuilder emails(EmailConnectionCgBuilder selection) {
        return $_field("emails", selection);
    }

    /**
     * User's email addresses.
     */
    public CurrentUserCgBuilder emails(Consumer<EmailConnectionCgBuilder> selection, Consumer<EmailsArgs> options) {
        return $_field("emails", new EmailConnectionCgBuilder(), selection, new EmailsArgs(), options);
    }

    /**
     * User's email addresses.
     */
    public CurrentUserCgBuilder emails(EmailConnectionCgBuilder selection, Consumer<EmailsArgs> options) {
        return $_field("emails", selection, new EmailsArgs(), options);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public CurrentUserCgBuilder events(Consumer<EventConnectionCgBuilder> selection) {
        return $_field("events", new EventConnectionCgBuilder(), selection);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public CurrentUserCgBuilder events(EventConnectionCgBuilder selection) {
        return $_field("events", selection);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public CurrentUserCgBuilder events(Consumer<EventConnectionCgBuilder> selection, Consumer<EventsArgs> options) {
        return $_field("events", new EventConnectionCgBuilder(), selection, new EventsArgs(), options);
    }

    /**
     * Activity events visible to the current user, most recent first.
     */
    public CurrentUserCgBuilder events(EventConnectionCgBuilder selection, Consumer<EventsArgs> options) {
        return $_field("events", selection, new EventsArgs(), options);
    }

    /**
     * GitHub profile name of the user.
     */
    public CurrentUserCgBuilder github() {
        return $_field("github");
    }

    /**
     * GitHub profile name of the user.
     */
    public CurrentUserCgBuilder github(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("github", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether Ona is enabled at the user level.
     */
    public CurrentUserCgBuilder gitpodEnabled() {
        return $_field("gitpodEnabled");
    }

    /**
     * Whether Ona is enabled at the user level.
     */
    public CurrentUserCgBuilder gitpodEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gitpodEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public CurrentUserCgBuilder groupCallouts(Consumer<UserGroupCalloutConnectionCgBuilder> selection) {
        return $_field("groupCallouts", new UserGroupCalloutConnectionCgBuilder(), selection);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public CurrentUserCgBuilder groupCallouts(UserGroupCalloutConnectionCgBuilder selection) {
        return $_field("groupCallouts", selection);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public CurrentUserCgBuilder groupCallouts(Consumer<UserGroupCalloutConnectionCgBuilder> selection, Consumer<GroupCalloutsArgs> options) {
        return $_field("groupCallouts", new UserGroupCalloutConnectionCgBuilder(), selection, new GroupCalloutsArgs(), options);
    }

    /**
     * User callouts that belong to the user per group.
     */
    public CurrentUserCgBuilder groupCallouts(UserGroupCalloutConnectionCgBuilder selection, Consumer<GroupCalloutsArgs> options) {
        return $_field("groupCallouts", selection, new GroupCalloutsArgs(), options);
    }

    /**
     * Group count for the user.
     */
    public CurrentUserCgBuilder groupCount() {
        return $_field("groupCount");
    }

    /**
     * Group count for the user.
     */
    public CurrentUserCgBuilder groupCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group memberships of the user.
     */
    public CurrentUserCgBuilder groupMemberships(Consumer<GroupMemberConnectionCgBuilder> selection) {
        return $_field("groupMemberships", new GroupMemberConnectionCgBuilder(), selection);
    }

    /**
     * Group memberships of the user.
     */
    public CurrentUserCgBuilder groupMemberships(GroupMemberConnectionCgBuilder selection) {
        return $_field("groupMemberships", selection);
    }

    /**
     * Group memberships of the user.
     */
    public CurrentUserCgBuilder groupMemberships(Consumer<GroupMemberConnectionCgBuilder> selection, Consumer<GroupMembershipsArgs> options) {
        return $_field("groupMemberships", new GroupMemberConnectionCgBuilder(), selection, new GroupMembershipsArgs(), options);
    }

    /**
     * Group memberships of the user.
     */
    public CurrentUserCgBuilder groupMemberships(GroupMemberConnectionCgBuilder selection, Consumer<GroupMembershipsArgs> options) {
        return $_field("groupMemberships", selection, new GroupMembershipsArgs(), options);
    }

    /**
     * Groups where the user has access.
     */
    public CurrentUserCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection);
    }

    /**
     * Groups where the user has access.
     */
    public CurrentUserCgBuilder groups(GroupConnectionCgBuilder selection) {
        return $_field("groups", selection);
    }

    /**
     * Groups where the user has access.
     */
    public CurrentUserCgBuilder groups(Consumer<GroupConnectionCgBuilder> selection, Consumer<GroupsArgs> options) {
        return $_field("groups", new GroupConnectionCgBuilder(), selection, new GroupsArgs(), options);
    }

    /**
     * Groups where the user has access.
     */
    public CurrentUserCgBuilder groups(GroupConnectionCgBuilder selection, Consumer<GroupsArgs> options) {
        return $_field("groups", selection, new GroupsArgs(), options);
    }

    /**
     * Indicates if the user is a regular user.
     */
    public CurrentUserCgBuilder human() {
        return $_field("human");
    }

    /**
     * Indicates if the user is a regular user.
     */
    public CurrentUserCgBuilder human(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("human", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the user.
     */
    public CurrentUserCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the user.
     */
    public CurrentUserCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IDE settings.
     */
    public CurrentUserCgBuilder ide(Consumer<IdeCgBuilder> selection) {
        return $_field("ide", new IdeCgBuilder(), selection);
    }

    /**
     * IDE settings.
     */
    public CurrentUserCgBuilder ide(IdeCgBuilder selection) {
        return $_field("ide", selection);
    }

    /**
     * IDE settings.
     */
    public CurrentUserCgBuilder ide(Consumer<IdeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ide", new IdeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IDE settings.
     */
    public CurrentUserCgBuilder ide(IdeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ide", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Completed mappings of source users whose contributions were reassigned to the current user. Returns an empty result if the `revoke_import_source_user_reassignment` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection);
    }

    /**
     * Completed mappings of source users whose contributions were reassigned to the current user. Returns an empty result if the `revoke_import_source_user_reassignment` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection) {
        return $_field("importSourceUsers", selection);
    }

    /**
     * Completed mappings of source users whose contributions were reassigned to the current user. Returns an empty result if the `revoke_import_source_user_reassignment` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder importSourceUsers(Consumer<ImportSourceUserConnectionCgBuilder> selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", new ImportSourceUserConnectionCgBuilder(), selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Completed mappings of source users whose contributions were reassigned to the current user. Returns an empty result if the `revoke_import_source_user_reassignment` feature flag is disabled. Introduced in GitLab 19.5: Status: Experiment.
     */
    public CurrentUserCgBuilder importSourceUsers(ImportSourceUserConnectionCgBuilder selection, Consumer<ImportSourceUsersArgs> options) {
        return $_field("importSourceUsers", selection, new ImportSourceUsersArgs(), options);
    }

    /**
     * Job title of the user.
     */
    public CurrentUserCgBuilder jobTitle() {
        return $_field("jobTitle");
    }

    /**
     * Job title of the user.
     */
    public CurrentUserCgBuilder jobTitle(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobTitle", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date the user last performed any actions.
     */
    public CurrentUserCgBuilder lastActivityOn() {
        return $_field("lastActivityOn");
    }

    /**
     * Date the user last performed any actions.
     */
    public CurrentUserCgBuilder lastActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LinkedIn profile name of the user.
     */
    public CurrentUserCgBuilder linkedin() {
        return $_field("linkedin");
    }

    /**
     * LinkedIn profile name of the user.
     */
    public CurrentUserCgBuilder linkedin(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkedin", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Location of the user.
     */
    public CurrentUserCgBuilder location() {
        return $_field("location");
    }

    /**
     * Location of the user.
     */
    public CurrentUserCgBuilder location(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("location", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Saved views on the merge request dashboard for the current user. Returns an empty result if the `mr_dashboard_saved_views` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder mergeRequestSavedViews(Consumer<MergeRequestSavedViewConnectionCgBuilder> selection) {
        return $_field("mergeRequestSavedViews", new MergeRequestSavedViewConnectionCgBuilder(), selection);
    }

    /**
     * Saved views on the merge request dashboard for the current user. Returns an empty result if the `mr_dashboard_saved_views` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder mergeRequestSavedViews(MergeRequestSavedViewConnectionCgBuilder selection) {
        return $_field("mergeRequestSavedViews", selection);
    }

    /**
     * Saved views on the merge request dashboard for the current user. Returns an empty result if the `mr_dashboard_saved_views` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder mergeRequestSavedViews(Consumer<MergeRequestSavedViewConnectionCgBuilder> selection, Consumer<MergeRequestSavedViewsArgs> options) {
        return $_field("mergeRequestSavedViews", new MergeRequestSavedViewConnectionCgBuilder(), selection, new MergeRequestSavedViewsArgs(), options);
    }

    /**
     * Saved views on the merge request dashboard for the current user. Returns an empty result if the `mr_dashboard_saved_views` feature flag is disabled. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CurrentUserCgBuilder mergeRequestSavedViews(MergeRequestSavedViewConnectionCgBuilder selection, Consumer<MergeRequestSavedViewsArgs> options) {
        return $_field("mergeRequestSavedViews", selection, new MergeRequestSavedViewsArgs(), options);
    }

    /**
     * Human-readable name of the user. Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public CurrentUserCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the user. Returns `****` if the user is a project bot and the requester does not have permission to view the project.
     */
    public CurrentUserCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Personal namespace of the user.
     */
    public CurrentUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Personal namespace of the user.
     */
    public CurrentUserCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Personal namespace of the user.
     */
    public CurrentUserCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Personal namespace of the user.
     */
    public CurrentUserCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's custom namespace commit emails.
     */
    public CurrentUserCgBuilder namespaceCommitEmails(Consumer<NamespaceCommitEmailConnectionCgBuilder> selection) {
        return $_field("namespaceCommitEmails", new NamespaceCommitEmailConnectionCgBuilder(), selection);
    }

    /**
     * User's custom namespace commit emails.
     */
    public CurrentUserCgBuilder namespaceCommitEmails(NamespaceCommitEmailConnectionCgBuilder selection) {
        return $_field("namespaceCommitEmails", selection);
    }

    /**
     * User's custom namespace commit emails.
     */
    public CurrentUserCgBuilder namespaceCommitEmails(Consumer<NamespaceCommitEmailConnectionCgBuilder> selection, Consumer<NamespaceCommitEmailsArgs> options) {
        return $_field("namespaceCommitEmails", new NamespaceCommitEmailConnectionCgBuilder(), selection, new NamespaceCommitEmailsArgs(), options);
    }

    /**
     * User's custom namespace commit emails.
     */
    public CurrentUserCgBuilder namespaceCommitEmails(NamespaceCommitEmailConnectionCgBuilder selection, Consumer<NamespaceCommitEmailsArgs> options) {
        return $_field("namespaceCommitEmails", selection, new NamespaceCommitEmailsArgs(), options);
    }

    /**
     * Who the user represents or works for.
     */
    public CurrentUserCgBuilder organization() {
        return $_field("organization");
    }

    /**
     * Who the user represents or works for.
     */
    public CurrentUserCgBuilder organization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public CurrentUserCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public CurrentUserCgBuilder organizations(OrganizationConnectionCgBuilder selection) {
        return $_field("organizations", selection);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public CurrentUserCgBuilder organizations(Consumer<OrganizationConnectionCgBuilder> selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", new OrganizationConnectionCgBuilder(), selection, new OrganizationsArgs(), options);
    }

    /**
     * Organizations where the user has access. Introduced in GitLab 16.6: Status: Experiment.
     */
    public CurrentUserCgBuilder organizations(OrganizationConnectionCgBuilder selection, Consumer<OrganizationsArgs> options) {
        return $_field("organizations", selection, new OrganizationsArgs(), options);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public CurrentUserCgBuilder personalAccessTokens(Consumer<PersonalAccessTokenConnectionCgBuilder> selection) {
        return $_field("personalAccessTokens", new PersonalAccessTokenConnectionCgBuilder(), selection);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public CurrentUserCgBuilder personalAccessTokens(PersonalAccessTokenConnectionCgBuilder selection) {
        return $_field("personalAccessTokens", selection);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public CurrentUserCgBuilder personalAccessTokens(Consumer<PersonalAccessTokenConnectionCgBuilder> selection, Consumer<PersonalAccessTokensArgs> options) {
        return $_field("personalAccessTokens", new PersonalAccessTokenConnectionCgBuilder(), selection, new PersonalAccessTokensArgs(), options);
    }

    /**
     * Personal access tokens of the user. Introduced in GitLab 18.6: Status: Experiment.
     */
    public CurrentUserCgBuilder personalAccessTokens(PersonalAccessTokenConnectionCgBuilder selection, Consumer<PersonalAccessTokensArgs> options) {
        return $_field("personalAccessTokens", selection, new PersonalAccessTokensArgs(), options);
    }

    /**
     * Web path to the Ona section within user preferences.
     */
    public CurrentUserCgBuilder preferencesGitpodPath() {
        return $_field("preferencesGitpodPath");
    }

    /**
     * Web path to the Ona section within user preferences.
     */
    public CurrentUserCgBuilder preferencesGitpodPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preferencesGitpodPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to enable Ona for the user.
     */
    public CurrentUserCgBuilder profileEnableGitpodPath() {
        return $_field("profileEnableGitpodPath");
    }

    /**
     * Web path to enable Ona for the user.
     */
    public CurrentUserCgBuilder profileEnableGitpodPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("profileEnableGitpodPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project count for the user.
     */
    public CurrentUserCgBuilder projectCount() {
        return $_field("projectCount");
    }

    /**
     * Project count for the user.
     */
    public CurrentUserCgBuilder projectCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project memberships of the user.
     */
    public CurrentUserCgBuilder projectMemberships(Consumer<ProjectMemberConnectionCgBuilder> selection) {
        return $_field("projectMemberships", new ProjectMemberConnectionCgBuilder(), selection);
    }

    /**
     * Project memberships of the user.
     */
    public CurrentUserCgBuilder projectMemberships(ProjectMemberConnectionCgBuilder selection) {
        return $_field("projectMemberships", selection);
    }

    /**
     * Project memberships of the user.
     */
    public CurrentUserCgBuilder projectMemberships(Consumer<ProjectMemberConnectionCgBuilder> selection, Consumer<ProjectMembershipsArgs> options) {
        return $_field("projectMemberships", new ProjectMemberConnectionCgBuilder(), selection, new ProjectMembershipsArgs(), options);
    }

    /**
     * Project memberships of the user.
     */
    public CurrentUserCgBuilder projectMemberships(ProjectMemberConnectionCgBuilder selection, Consumer<ProjectMembershipsArgs> options) {
        return $_field("projectMemberships", selection, new ProjectMembershipsArgs(), options);
    }

    /**
     * Pronouns of the user.
     */
    public CurrentUserCgBuilder pronouns() {
        return $_field("pronouns");
    }

    /**
     * Pronouns of the user.
     */
    public CurrentUserCgBuilder pronouns(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pronouns", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User's public email.
     */
    public CurrentUserCgBuilder publicEmail() {
        return $_field("publicEmail");
    }

    /**
     * User's public email.
     */
    public CurrentUserCgBuilder publicEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publicEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed issues for the current user. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedIssues(Consumer<IssueCgBuilder> selection) {
        return $_field("recentlyViewedIssues", new IssueCgBuilder(), selection);
    }

    /**
     * Most-recently viewed issues for the current user. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedIssues(IssueCgBuilder selection) {
        return $_field("recentlyViewedIssues", selection);
    }

    /**
     * Most-recently viewed issues for the current user. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedIssues(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedIssues", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed issues for the current user. Introduced in GitLab 17.9: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedIssues(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedIssues", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed items for the current user.
     */
    public CurrentUserCgBuilder recentlyViewedItems(Consumer<RecentlyViewedItemCgBuilder> selection) {
        return $_field("recentlyViewedItems", new RecentlyViewedItemCgBuilder(), selection);
    }

    /**
     * Most-recently viewed items for the current user.
     */
    public CurrentUserCgBuilder recentlyViewedItems(RecentlyViewedItemCgBuilder selection) {
        return $_field("recentlyViewedItems", selection);
    }

    /**
     * Most-recently viewed items for the current user.
     */
    public CurrentUserCgBuilder recentlyViewedItems(Consumer<RecentlyViewedItemCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedItems", new RecentlyViewedItemCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed items for the current user.
     */
    public CurrentUserCgBuilder recentlyViewedItems(RecentlyViewedItemCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedItems", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed merge requests for the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedMergeRequests(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("recentlyViewedMergeRequests", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Most-recently viewed merge requests for the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedMergeRequests(MergeRequestCgBuilder selection) {
        return $_field("recentlyViewedMergeRequests", selection);
    }

    /**
     * Most-recently viewed merge requests for the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedMergeRequests(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedMergeRequests", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most-recently viewed merge requests for the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder recentlyViewedMergeRequests(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("recentlyViewedMergeRequests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public CurrentUserCgBuilder reviewRequestedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection) {
        return $_field("reviewRequestedMergeRequests", new MergeRequestConnectionCgBuilder(), selection);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public CurrentUserCgBuilder reviewRequestedMergeRequests(MergeRequestConnectionCgBuilder selection) {
        return $_field("reviewRequestedMergeRequests", selection);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public CurrentUserCgBuilder reviewRequestedMergeRequests(Consumer<MergeRequestConnectionCgBuilder> selection, Consumer<ReviewRequestedMergeRequestsArgs> options) {
        return $_field("reviewRequestedMergeRequests", new MergeRequestConnectionCgBuilder(), selection, new ReviewRequestedMergeRequestsArgs(), options);
    }

    /**
     * Merge requests assigned to the user for review.
     */
    public CurrentUserCgBuilder reviewRequestedMergeRequests(MergeRequestConnectionCgBuilder selection, Consumer<ReviewRequestedMergeRequestsArgs> options) {
        return $_field("reviewRequestedMergeRequests", selection, new ReviewRequestedMergeRequestsArgs(), options);
    }

    /**
     * List all runners the current user manages. Introduced in GitLab 18.3: Status: Experiment.
     */
    public CurrentUserCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection);
    }

    /**
     * List all runners the current user manages. Introduced in GitLab 18.3: Status: Experiment.
     */
    public CurrentUserCgBuilder runners(CiRunnerConnectionCgBuilder selection) {
        return $_field("runners", selection);
    }

    /**
     * List all runners the current user manages. Introduced in GitLab 18.3: Status: Experiment.
     */
    public CurrentUserCgBuilder runners(Consumer<CiRunnerConnectionCgBuilder> selection, Consumer<RunnersArgs> options) {
        return $_field("runners", new CiRunnerConnectionCgBuilder(), selection, new RunnersArgs(), options);
    }

    /**
     * List all runners the current user manages. Introduced in GitLab 18.3: Status: Experiment.
     */
    public CurrentUserCgBuilder runners(CiRunnerConnectionCgBuilder selection, Consumer<RunnersArgs> options) {
        return $_field("runners", selection, new RunnersArgs(), options);
    }

    /**
     * Saved replies authored by the user.
     */
    public CurrentUserCgBuilder savedReplies(Consumer<SavedReplyConnectionCgBuilder> selection) {
        return $_field("savedReplies", new SavedReplyConnectionCgBuilder(), selection);
    }

    /**
     * Saved replies authored by the user.
     */
    public CurrentUserCgBuilder savedReplies(SavedReplyConnectionCgBuilder selection) {
        return $_field("savedReplies", selection);
    }

    /**
     * Saved replies authored by the user.
     */
    public CurrentUserCgBuilder savedReplies(Consumer<SavedReplyConnectionCgBuilder> selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", new SavedReplyConnectionCgBuilder(), selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved replies authored by the user.
     */
    public CurrentUserCgBuilder savedReplies(SavedReplyConnectionCgBuilder selection, Consumer<SavedRepliesArgs> options) {
        return $_field("savedReplies", selection, new SavedRepliesArgs(), options);
    }

    /**
     * Saved reply authored by the user.
     */
    public CurrentUserCgBuilder savedReply(Consumer<SavedReplyCgBuilder> selection) {
        return $_field("savedReply", new SavedReplyCgBuilder(), selection);
    }

    /**
     * Saved reply authored by the user.
     */
    public CurrentUserCgBuilder savedReply(SavedReplyCgBuilder selection) {
        return $_field("savedReply", selection);
    }

    /**
     * Saved reply authored by the user.
     */
    public CurrentUserCgBuilder savedReply(Consumer<SavedReplyCgBuilder> selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", new SavedReplyCgBuilder(), selection, new SavedReplyArgs(), options);
    }

    /**
     * Saved reply authored by the user.
     */
    public CurrentUserCgBuilder savedReply(SavedReplyCgBuilder selection, Consumer<SavedReplyArgs> options) {
        return $_field("savedReply", selection, new SavedReplyArgs(), options);
    }

    /**
     * Snippets authored by the user.
     */
    public CurrentUserCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection);
    }

    /**
     * Snippets authored by the user.
     */
    public CurrentUserCgBuilder snippets(SnippetConnectionCgBuilder selection) {
        return $_field("snippets", selection);
    }

    /**
     * Snippets authored by the user.
     */
    public CurrentUserCgBuilder snippets(Consumer<SnippetConnectionCgBuilder> selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", new SnippetConnectionCgBuilder(), selection, new SnippetsArgs(), options);
    }

    /**
     * Snippets authored by the user.
     */
    public CurrentUserCgBuilder snippets(SnippetConnectionCgBuilder selection, Consumer<SnippetsArgs> options) {
        return $_field("snippets", selection, new SnippetsArgs(), options);
    }

    /**
     * Projects starred by the user.
     */
    public CurrentUserCgBuilder starredProjects(Consumer<ProjectConnectionCgBuilder> selection) {
        return $_field("starredProjects", new ProjectConnectionCgBuilder(), selection);
    }

    /**
     * Projects starred by the user.
     */
    public CurrentUserCgBuilder starredProjects(ProjectConnectionCgBuilder selection) {
        return $_field("starredProjects", selection);
    }

    /**
     * Projects starred by the user.
     */
    public CurrentUserCgBuilder starredProjects(Consumer<ProjectConnectionCgBuilder> selection, Consumer<StarredProjectsArgs> options) {
        return $_field("starredProjects", new ProjectConnectionCgBuilder(), selection, new StarredProjectsArgs(), options);
    }

    /**
     * Projects starred by the user.
     */
    public CurrentUserCgBuilder starredProjects(ProjectConnectionCgBuilder selection, Consumer<StarredProjectsArgs> options) {
        return $_field("starredProjects", selection, new StarredProjectsArgs(), options);
    }

    /**
     * State of the user.
     */
    public CurrentUserCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the user.
     */
    public CurrentUserCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User status.
     */
    public CurrentUserCgBuilder status(Consumer<UserStatusCgBuilder> selection) {
        return $_field("status", new UserStatusCgBuilder(), selection);
    }

    /**
     * User status.
     */
    public CurrentUserCgBuilder status(UserStatusCgBuilder selection) {
        return $_field("status", selection);
    }

    /**
     * User status.
     */
    public CurrentUserCgBuilder status(Consumer<UserStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new UserStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User status.
     */
    public CurrentUserCgBuilder status(UserStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time logged by the user.
     */
    public CurrentUserCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Time logged by the user.
     */
    public CurrentUserCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Time logged by the user.
     */
    public CurrentUserCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Time logged by the user.
     */
    public CurrentUserCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * To-do items of the user.
     */
    public CurrentUserCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items of the user.
     */
    public CurrentUserCgBuilder todos(TodoConnectionCgBuilder selection) {
        return $_field("todos", selection);
    }

    /**
     * To-do items of the user.
     */
    public CurrentUserCgBuilder todos(Consumer<TodoConnectionCgBuilder> selection, Consumer<TodosArgs> options) {
        return $_field("todos", new TodoConnectionCgBuilder(), selection, new TodosArgs(), options);
    }

    /**
     * To-do items of the user.
     */
    public CurrentUserCgBuilder todos(TodoConnectionCgBuilder selection, Consumer<TodosArgs> options) {
        return $_field("todos", selection, new TodosArgs(), options);
    }

    /**
     * X (formerly Twitter) username of the user.
     */
    public CurrentUserCgBuilder twitter() {
        return $_field("twitter");
    }

    /**
     * X (formerly Twitter) username of the user.
     */
    public CurrentUserCgBuilder twitter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("twitter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the user.
     */
    public CurrentUserCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the user.
     */
    public CurrentUserCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Achievements for the user.
     */
    public CurrentUserCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection);
    }

    /**
     * Achievements for the user.
     */
    public CurrentUserCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection) {
        return $_field("userAchievements", selection);
    }

    /**
     * Achievements for the user.
     */
    public CurrentUserCgBuilder userAchievements(Consumer<UserAchievementConnectionCgBuilder> selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", new UserAchievementConnectionCgBuilder(), selection, new UserAchievementsArgs(), options);
    }

    /**
     * Achievements for the user.
     */
    public CurrentUserCgBuilder userAchievements(UserAchievementConnectionCgBuilder selection, Consumer<UserAchievementsArgs> options) {
        return $_field("userAchievements", selection, new UserAchievementsArgs(), options);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public CurrentUserCgBuilder userPermissions(Consumer<UserPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new UserPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public CurrentUserCgBuilder userPermissions(UserPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public CurrentUserCgBuilder userPermissions(Consumer<UserPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new UserPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource.
     */
    public CurrentUserCgBuilder userPermissions(UserPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preferences for the user.
     */
    public CurrentUserCgBuilder userPreferences(Consumer<UserPreferencesCgBuilder> selection) {
        return $_field("userPreferences", new UserPreferencesCgBuilder(), selection);
    }

    /**
     * Preferences for the user.
     */
    public CurrentUserCgBuilder userPreferences(UserPreferencesCgBuilder selection) {
        return $_field("userPreferences", selection);
    }

    /**
     * Preferences for the user.
     */
    public CurrentUserCgBuilder userPreferences(Consumer<UserPreferencesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", new UserPreferencesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Preferences for the user.
     */
    public CurrentUserCgBuilder userPreferences(UserPreferencesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPreferences", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public CurrentUserCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user. Unique within the instance of GitLab.
     */
    public CurrentUserCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the user.
     */
    public CurrentUserCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the user.
     */
    public CurrentUserCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the user.
     */
    public CurrentUserCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the user.
     */
    public CurrentUserCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User preferences for the given work item type and namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItemPreferences(Consumer<WorkItemTypesUserPreferenceCgBuilder> selection) {
        return $_field("workItemPreferences", new WorkItemTypesUserPreferenceCgBuilder(), selection);
    }

    /**
     * User preferences for the given work item type and namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItemPreferences(WorkItemTypesUserPreferenceCgBuilder selection) {
        return $_field("workItemPreferences", selection);
    }

    /**
     * User preferences for the given work item type and namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItemPreferences(Consumer<WorkItemTypesUserPreferenceCgBuilder> selection, Consumer<WorkItemPreferencesArgs> options) {
        return $_field("workItemPreferences", new WorkItemTypesUserPreferenceCgBuilder(), selection, new WorkItemPreferencesArgs(), options);
    }

    /**
     * User preferences for the given work item type and namespace. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItemPreferences(WorkItemTypesUserPreferenceCgBuilder selection, Consumer<WorkItemPreferencesArgs> options) {
        return $_field("workItemPreferences", selection, new WorkItemPreferencesArgs(), options);
    }

    /**
     * Find work items visible to the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Find work items visible to the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItems(WorkItemConnectionCgBuilder selection) {
        return $_field("workItems", selection);
    }

    /**
     * Find work items visible to the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection, new WorkItemsArgs(), options);
    }

    /**
     * Find work items visible to the current user. Introduced in GitLab 17.10: Status: Experiment.
     */
    public CurrentUserCgBuilder workItems(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", selection, new WorkItemsArgs(), options);
    }

    /**
     * Workspaces owned by the current user.
     */
    public CurrentUserCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection);
    }

    /**
     * Workspaces owned by the current user.
     */
    public CurrentUserCgBuilder workspaces(WorkspaceConnectionCgBuilder selection) {
        return $_field("workspaces", selection);
    }

    /**
     * Workspaces owned by the current user.
     */
    public CurrentUserCgBuilder workspaces(Consumer<WorkspaceConnectionCgBuilder> selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", new WorkspaceConnectionCgBuilder(), selection, new WorkspacesArgs(), options);
    }

    /**
     * Workspaces owned by the current user.
     */
    public CurrentUserCgBuilder workspaces(WorkspaceConnectionCgBuilder selection, Consumer<WorkspacesArgs> options) {
        return $_field("workspaces", selection, new WorkspacesArgs(), options);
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
     * Arguments of <code>assigneeOrReviewerMergeRequests</code>. The required ones are always parameters of the method.
     */
    public static class AssigneeOrReviewerMergeRequestsArgs extends CgFieldBuilder<AssigneeOrReviewerMergeRequestsArgs> {

        public AssigneeOrReviewerMergeRequestsArgs $_addAllArgs() {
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
            $_arg("assignedReviewStates");
            $_arg("reviewerReviewStates");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public AssigneeOrReviewerMergeRequestsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public AssigneeOrReviewerMergeRequestsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AssigneeOrReviewerMergeRequestsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public AssigneeOrReviewerMergeRequestsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Usernames of the approvers.
         */
        public AssigneeOrReviewerMergeRequestsArgs approvedBy() {
            return $_arg("approvedBy");
        }

        /**
         * Usernames of the approvers.
         */
        public AssigneeOrReviewerMergeRequestsArgs approvedBy(Consumer<CgArgBuilder> options) {
            return $_arg("approvedBy", options);
        }

        /**
         * Filter by release tag.
         */
        public AssigneeOrReviewerMergeRequestsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Filter by release tag.
         */
        public AssigneeOrReviewerMergeRequestsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AssigneeOrReviewerMergeRequestsArgs iids() {
            return $_arg("iids");
        }

        /**
         * Array of IIDs of merge requests, for example `[1, 2]`.
         */
        public AssigneeOrReviewerMergeRequestsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Username of the merger.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedBy() {
            return $_arg("mergedBy");
        }

        /**
         * Username of the merger.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedBy(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBy", options);
        }

        /**
         * Filter by your reaction emoji.
         */
        public AssigneeOrReviewerMergeRequestsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by your reaction emoji.
         */
        public AssigneeOrReviewerMergeRequestsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssigneeOrReviewerMergeRequestsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssigneeOrReviewerMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive OR.
         */
        public AssigneeOrReviewerMergeRequestsArgs or(Consumer<UnionedMergeRequestFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedMergeRequestFilterInputCgBuilder(), selection, options);
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AssigneeOrReviewerMergeRequestsArgs sourceBranches() {
            return $_arg("sourceBranches");
        }

        /**
         * Array of source branch names.<br>
         * All resolved merge requests will have one of these branches as their source.
         */
        public AssigneeOrReviewerMergeRequestsArgs sourceBranches(Consumer<CgArgBuilder> options) {
            return $_arg("sourceBranches", options);
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AssigneeOrReviewerMergeRequestsArgs targetBranches() {
            return $_arg("targetBranches");
        }

        /**
         * Array of target branch names.<br>
         * All resolved merge requests will have one of these branches as their target.
         */
        public AssigneeOrReviewerMergeRequestsArgs targetBranches(Consumer<CgArgBuilder> options) {
            return $_arg("targetBranches", options);
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AssigneeOrReviewerMergeRequestsArgs state() {
            return $_arg("state");
        }

        /**
         * Merge request state. If provided, all resolved merge requests will have the state.
         */
        public AssigneeOrReviewerMergeRequestsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Limit result to draft merge requests.
         */
        public AssigneeOrReviewerMergeRequestsArgs draft() {
            return $_arg("draft");
        }

        /**
         * Limit result to draft merge requests.
         */
        public AssigneeOrReviewerMergeRequestsArgs draft(Consumer<CgArgBuilder> options) {
            return $_arg("draft", options);
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AssigneeOrReviewerMergeRequestsArgs blobPath() {
            return $_arg("blobPath");
        }

        /**
         * Path of the blob changed in merge request.<br>
         * Requires state, targetBranches, and createdAfter arguments. Introduced in GitLab 17.7: Status: Experiment.
         */
        public AssigneeOrReviewerMergeRequestsArgs blobPath(Consumer<CgArgBuilder> options) {
            return $_arg("blobPath", options);
        }

        /**
         * Merge requests closed after the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Merge requests closed after the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Merge requests closed before the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Merge requests closed before the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Merge requests created after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Merge requests created before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs deployedAfter() {
            return $_arg("deployedAfter");
        }

        /**
         * Merge requests deployed after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs deployedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("deployedAfter", options);
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs deployedBefore() {
            return $_arg("deployedBefore");
        }

        /**
         * Merge requests deployed before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs deployedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("deployedBefore", options);
        }

        /**
         * ID of the deployment.
         */
        public AssigneeOrReviewerMergeRequestsArgs deploymentId() {
            return $_arg("deploymentId");
        }

        /**
         * ID of the deployment.
         */
        public AssigneeOrReviewerMergeRequestsArgs deploymentId(Consumer<CgArgBuilder> options) {
            return $_arg("deploymentId", options);
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AssigneeOrReviewerMergeRequestsArgs environmentName() {
            return $_arg("environmentName");
        }

        /**
         * Environment merge requests have been deployed to.
         */
        public AssigneeOrReviewerMergeRequestsArgs environmentName(Consumer<CgArgBuilder> options) {
            return $_arg("environmentName", options);
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Merge requests updated after the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Merge requests updated before the timestamp.
         */
        public AssigneeOrReviewerMergeRequestsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AssigneeOrReviewerMergeRequestsArgs ignoredReviewerUsername() {
            return $_arg("ignoredReviewerUsername");
        }

        /**
         * Username of the reviewer to ignore when searching by reviewer state. Introduced in GitLab 18.0: Status: Experiment.
         */
        public AssigneeOrReviewerMergeRequestsArgs ignoredReviewerUsername(Consumer<CgArgBuilder> options) {
            return $_arg("ignoredReviewerUsername", options);
        }

        /**
         * Labels applied to the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AssigneeOrReviewerMergeRequestsArgs labels() {
            return $_arg("labels");
        }

        /**
         * Array of label names. All resolved merge requests will have all of these labels. Deprecated in GitLab 17.1: Use `labelName`.
         *
         * @deprecated Use `labelName`. Deprecated in GitLab 17.1.
         */
        @Deprecated
        public AssigneeOrReviewerMergeRequestsArgs labels(Consumer<CgArgBuilder> options) {
            return $_arg("labels", options);
        }

        /**
         * Merge requests merged after the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedAfter() {
            return $_arg("mergedAfter");
        }

        /**
         * Merge requests merged after the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("mergedAfter", options);
        }

        /**
         * Merge requests merged before the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedBefore() {
            return $_arg("mergedBefore");
        }

        /**
         * Merge requests merged before the date.
         */
        public AssigneeOrReviewerMergeRequestsArgs mergedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("mergedBefore", options);
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AssigneeOrReviewerMergeRequestsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Title of the milestone. Incompatible with milestoneWildcardId.
         */
        public AssigneeOrReviewerMergeRequestsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AssigneeOrReviewerMergeRequestsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter issues by milestone ID wildcard. Incompatible with milestoneTitle.
         */
        public AssigneeOrReviewerMergeRequestsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Reviewer state of the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewState() {
            return $_arg("reviewState");
        }

        /**
         * Reviewer state of the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewState(Consumer<CgArgBuilder> options) {
            return $_arg("reviewState", options);
        }

        /**
         * Reviewer states of the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewStates() {
            return $_arg("reviewStates");
        }

        /**
         * Reviewer states of the merge request.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewStates", options);
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AssigneeOrReviewerMergeRequestsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort merge requests by the criteria.
         */
        public AssigneeOrReviewerMergeRequestsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AssigneeOrReviewerMergeRequestsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Merge requests the current user is subscribed to.
         */
        public AssigneeOrReviewerMergeRequestsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssigneeOrReviewerMergeRequestsArgs not() {
            return $_arg("not");
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssigneeOrReviewerMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection);
        }

        /**
         * List of negated arguments.<br>
         * Warning: this argument is experimental and a subject to change in future.
         */
        public AssigneeOrReviewerMergeRequestsArgs not(Consumer<MergeRequestsResolverNegatedParamsCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new MergeRequestsResolverNegatedParamsCgBuilder(), selection, options);
        }

        /**
         * Usernames of possible approvers.
         */
        public AssigneeOrReviewerMergeRequestsArgs approver() {
            return $_arg("approver");
        }

        /**
         * Usernames of possible approvers.
         */
        public AssigneeOrReviewerMergeRequestsArgs approver(Consumer<CgArgBuilder> options) {
            return $_arg("approver", options);
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AssigneeOrReviewerMergeRequestsArgs groupId() {
            return $_arg("groupId");
        }

        /**
         * The global ID of the group the authored merge requests should be in.<br>
         * Merge requests in subgroups are included.
         */
        public AssigneeOrReviewerMergeRequestsArgs groupId(Consumer<CgArgBuilder> options) {
            return $_arg("groupId", options);
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AssigneeOrReviewerMergeRequestsArgs projectPath() {
            return $_arg("projectPath");
        }

        /**
         * The full-path of the project the authored merge requests should be in.<br>
         * Incompatible with projectId.
         */
        public AssigneeOrReviewerMergeRequestsArgs projectPath(Consumer<CgArgBuilder> options) {
            return $_arg("projectPath", options);
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AssigneeOrReviewerMergeRequestsArgs projectId() {
            return $_arg("projectId");
        }

        /**
         * The global ID of the project the authored merge requests should be in.<br>
         * Incompatible with projectPath.
         */
        public AssigneeOrReviewerMergeRequestsArgs projectId(Consumer<CgArgBuilder> options) {
            return $_arg("projectId", options);
        }

        /**
         * Merge requests from archived projects.
         */
        public AssigneeOrReviewerMergeRequestsArgs includeArchived() {
            return $_arg("includeArchived");
        }

        /**
         * Merge requests from archived projects.
         */
        public AssigneeOrReviewerMergeRequestsArgs includeArchived(Consumer<CgArgBuilder> options) {
            return $_arg("includeArchived", options);
        }

        /**
         * Reviewer states for merge requests the current user is assigned to.
         */
        public AssigneeOrReviewerMergeRequestsArgs assignedReviewStates() {
            return $_arg("assignedReviewStates");
        }

        /**
         * Reviewer states for merge requests the current user is assigned to.
         */
        public AssigneeOrReviewerMergeRequestsArgs assignedReviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("assignedReviewStates", options);
        }

        /**
         * Reviewer states for the merge requests the current user is a reviewer of.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewerReviewStates() {
            return $_arg("reviewerReviewStates");
        }

        /**
         * Reviewer states for the merge requests the current user is a reviewer of.
         */
        public AssigneeOrReviewerMergeRequestsArgs reviewerReviewStates(Consumer<CgArgBuilder> options) {
            return $_arg("reviewerReviewStates", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneeOrReviewerMergeRequestsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AssigneeOrReviewerMergeRequestsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneeOrReviewerMergeRequestsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AssigneeOrReviewerMergeRequestsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneeOrReviewerMergeRequestsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AssigneeOrReviewerMergeRequestsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneeOrReviewerMergeRequestsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AssigneeOrReviewerMergeRequestsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>creditsUsage</code>. The required ones are always parameters of the method.
     */
    public static class CreditsUsageArgs extends CgFieldBuilder<CreditsUsageArgs> {

        public CreditsUsageArgs $_addAllArgs() {
            $_arg("namespacePath");
            $_arg("startDate");
            $_arg("endDate");
            $_arg("flowTypes");
            return this;
        }

        /**
         * Path of the top-level namespace to report usage for.
         */
        public CreditsUsageArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Path of the top-level namespace to report usage for.
         */
        public CreditsUsageArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }

        /**
         * Start date of the usage period to query. Defaults to the beginning of the current month.
         */
        public CreditsUsageArgs startDate() {
            return $_arg("startDate");
        }

        /**
         * Start date of the usage period to query. Defaults to the beginning of the current month.
         */
        public CreditsUsageArgs startDate(Consumer<CgArgBuilder> options) {
            return $_arg("startDate", options);
        }

        /**
         * End date of the usage period to query. Defaults to the end of the current month.
         */
        public CreditsUsageArgs endDate() {
            return $_arg("endDate");
        }

        /**
         * End date of the usage period to query. Defaults to the end of the current month.
         */
        public CreditsUsageArgs endDate(Consumer<CgArgBuilder> options) {
            return $_arg("endDate", options);
        }

        /**
         * Filter usage data by flow type identifiers (for example, ["chat", "code_review"]).
         */
        public CreditsUsageArgs flowTypes() {
            return $_arg("flowTypes");
        }

        /**
         * Filter usage data by flow type identifiers (for example, ["chat", "code_review"]).
         */
        public CreditsUsageArgs flowTypes(Consumer<CgArgBuilder> options) {
            return $_arg("flowTypes", options);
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
     * Arguments of <code>importSourceUsers</code>. The required ones are always parameters of the method.
     */
    public static class ImportSourceUsersArgs extends CgFieldBuilder<ImportSourceUsersArgs> {

        public ImportSourceUsersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportSourceUsersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ImportSourceUsersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportSourceUsersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ImportSourceUsersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportSourceUsersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ImportSourceUsersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportSourceUsersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ImportSourceUsersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestSavedViews</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestSavedViewsArgs extends CgFieldBuilder<MergeRequestSavedViewsArgs> {

        public MergeRequestSavedViewsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestSavedViewsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestSavedViewsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestSavedViewsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestSavedViewsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestSavedViewsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestSavedViewsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestSavedViewsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestSavedViewsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>runners</code>. The required ones are always parameters of the method.
     */
    public static class RunnersArgs extends CgFieldBuilder<RunnersArgs> {

        public RunnersArgs $_addAllArgs() {
            $_arg("active");
            $_arg("paused");
            $_arg("status");
            $_arg("type");
            $_arg("tagList");
            $_arg("search");
            $_arg("sort");
            $_arg("upgradeStatus");
            $_arg("creatorId");
            $_arg("creatorUsername");
            $_arg("versionPrefix");
            $_arg("ownerFullPath");
            $_arg("assignableToProjectPath");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter runners by `active` (true) or `paused` (false) status. Deprecated in GitLab 14.8: Renamed.
         *
         * @deprecated Renamed. Use `paused` instead. Deprecated in GitLab 14.8.
         */
        @Deprecated
        public RunnersArgs active() {
            return $_arg("active");
        }

        /**
         * Filter runners by `active` (true) or `paused` (false) status. Deprecated in GitLab 14.8: Renamed.
         *
         * @deprecated Renamed. Use `paused` instead. Deprecated in GitLab 14.8.
         */
        @Deprecated
        public RunnersArgs active(Consumer<CgArgBuilder> options) {
            return $_arg("active", options);
        }

        /**
         * Filter runners by `paused` (true) or `active` (false) status.
         */
        public RunnersArgs paused() {
            return $_arg("paused");
        }

        /**
         * Filter runners by `paused` (true) or `active` (false) status.
         */
        public RunnersArgs paused(Consumer<CgArgBuilder> options) {
            return $_arg("paused", options);
        }

        /**
         * Filter runners by status.
         */
        public RunnersArgs status() {
            return $_arg("status");
        }

        /**
         * Filter runners by status.
         */
        public RunnersArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter runners by type.
         */
        public RunnersArgs type() {
            return $_arg("type");
        }

        /**
         * Filter runners by type.
         */
        public RunnersArgs type(Consumer<CgArgBuilder> options) {
            return $_arg("type", options);
        }

        /**
         * Filter by tags associated with the runner (comma-separated or array).
         */
        public RunnersArgs tagList() {
            return $_arg("tagList");
        }

        /**
         * Filter by tags associated with the runner (comma-separated or array).
         */
        public RunnersArgs tagList(Consumer<CgArgBuilder> options) {
            return $_arg("tagList", options);
        }

        /**
         * Filter by full token or partial text in description field.
         */
        public RunnersArgs search() {
            return $_arg("search");
        }

        /**
         * Filter by full token or partial text in description field.
         */
        public RunnersArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Sort order of results.
         */
        public RunnersArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order of results.
         */
        public RunnersArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Filter by upgrade status.
         */
        public RunnersArgs upgradeStatus() {
            return $_arg("upgradeStatus");
        }

        /**
         * Filter by upgrade status.
         */
        public RunnersArgs upgradeStatus(Consumer<CgArgBuilder> options) {
            return $_arg("upgradeStatus", options);
        }

        /**
         * Filter runners by creator ID.
         */
        public RunnersArgs creatorId() {
            return $_arg("creatorId");
        }

        /**
         * Filter runners by creator ID.
         */
        public RunnersArgs creatorId(Consumer<CgArgBuilder> options) {
            return $_arg("creatorId", options);
        }

        /**
         * Filter runners by creator username.
         */
        public RunnersArgs creatorUsername() {
            return $_arg("creatorUsername");
        }

        /**
         * Filter runners by creator username.
         */
        public RunnersArgs creatorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("creatorUsername", options);
        }

        /**
         * Filter runners by version. Runners that contain runner managers with the version at the start of the search term are returned. For example, the search term '14.' returns runner managers with versions '14.11.1' and '14.2.3'.
         */
        public RunnersArgs versionPrefix() {
            return $_arg("versionPrefix");
        }

        /**
         * Filter runners by version. Runners that contain runner managers with the version at the start of the search term are returned. For example, the search term '14.' returns runner managers with versions '14.11.1' and '14.2.3'.
         */
        public RunnersArgs versionPrefix(Consumer<CgArgBuilder> options) {
            return $_arg("versionPrefix", options);
        }

        /**
         * Filter runners by owning project or group. Introduced in GitLab 17.8: Status: Experiment.
         */
        public RunnersArgs ownerFullPath() {
            return $_arg("ownerFullPath");
        }

        /**
         * Filter runners by owning project or group. Introduced in GitLab 17.8: Status: Experiment.
         */
        public RunnersArgs ownerFullPath(Consumer<CgArgBuilder> options) {
            return $_arg("ownerFullPath", options);
        }

        /**
         * Path of a project. When set, returns runners that can be assigned to a project, are not locked, and not already assigned to the project.
         */
        public RunnersArgs assignableToProjectPath() {
            return $_arg("assignableToProjectPath");
        }

        /**
         * Path of a project. When set, returns runners that can be assigned to a project, are not locked, and not already assigned to the project.
         */
        public RunnersArgs assignableToProjectPath(Consumer<CgArgBuilder> options) {
            return $_arg("assignableToProjectPath", options);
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
     * Arguments of <code>workItemPreferences</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemPreferencesArgs extends CgFieldBuilder<WorkItemPreferencesArgs> {

        public WorkItemPreferencesArgs $_addAllArgs() {
            $_arg("namespacePath");
            $_arg("workItemTypeId");
            return this;
        }

        /**
         * Full path of the namespace the work item is created in.
         */
        public WorkItemPreferencesArgs namespacePath() {
            return $_arg("namespacePath");
        }

        /**
         * Full path of the namespace the work item is created in.
         */
        public WorkItemPreferencesArgs namespacePath(Consumer<CgArgBuilder> options) {
            return $_arg("namespacePath", options);
        }

        /**
         * Global ID of a work item type.
         */
        public WorkItemPreferencesArgs workItemTypeId() {
            return $_arg("workItemTypeId");
        }

        /**
         * Global ID of a work item type.
         */
        public WorkItemPreferencesArgs workItemTypeId(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeId", options);
        }
    }

    /**
     * Arguments of <code>workItems</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemsArgs extends CgFieldBuilder<WorkItemsArgs> {

        public WorkItemsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("in");
            $_arg("ids");
            $_arg("authorUsername");
            $_arg("confidential");
            $_arg("assigneeUsernames");
            $_arg("assigneeWildcardId");
            $_arg("labelName");
            $_arg("milestoneTitle");
            $_arg("milestoneWildcardId");
            $_arg("myReactionEmoji");
            $_arg("iids");
            $_arg("state");
            $_arg("types");
            $_arg("workItemTypeIds");
            $_arg("createdBefore");
            $_arg("createdAfter");
            $_arg("updatedBefore");
            $_arg("updatedAfter");
            $_arg("dueBefore");
            $_arg("dueAfter");
            $_arg("closedBefore");
            $_arg("closedAfter");
            $_arg("subscribed");
            $_arg("not");
            $_arg("or");
            $_arg("hierarchyFilters");
            $_arg("parentIds");
            $_arg("parentWildcardId");
            $_arg("includeDescendantWorkItems");
            $_arg("releaseTag");
            $_arg("releaseTagWildcardId");
            $_arg("crmContactId");
            $_arg("crmOrganizationId");
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search query for title or description.
         */
        public WorkItemsArgs search() {
            return $_arg("search");
        }

        /**
         * Search query for title or description.
         */
        public WorkItemsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemsArgs in() {
            return $_arg("in");
        }

        /**
         * Specify the fields to perform the search in.<br>
         * Defaults to `[TITLE, DESCRIPTION]`. Requires the `search` argument.'
         */
        public WorkItemsArgs in(Consumer<CgArgBuilder> options) {
            return $_arg("in", options);
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemsArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter by global IDs of work items (maximum is 100 IDs).
         */
        public WorkItemsArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemsArgs authorUsername() {
            return $_arg("authorUsername");
        }

        /**
         * Filter work items by author username.
         */
        public WorkItemsArgs authorUsername(Consumer<CgArgBuilder> options) {
            return $_arg("authorUsername", options);
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemsArgs confidential() {
            return $_arg("confidential");
        }

        /**
         * Filter for confidential work items. If `false`, excludes confidential work items. If `true`, returns only confidential work items.
         */
        public WorkItemsArgs confidential(Consumer<CgArgBuilder> options) {
            return $_arg("confidential", options);
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemsArgs assigneeUsernames() {
            return $_arg("assigneeUsernames");
        }

        /**
         * Usernames of users assigned to the work item (maximum is 100 usernames).
         */
        public WorkItemsArgs assigneeUsernames(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeUsernames", options);
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemsArgs assigneeWildcardId() {
            return $_arg("assigneeWildcardId");
        }

        /**
         * Filter by assignee wildcard. Incompatible with `assigneeUsernames`.
         */
        public WorkItemsArgs assigneeWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("assigneeWildcardId", options);
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemsArgs labelName() {
            return $_arg("labelName");
        }

        /**
         * Labels applied to the work item (maximum is 100 labels).
         */
        public WorkItemsArgs labelName(Consumer<CgArgBuilder> options) {
            return $_arg("labelName", options);
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemsArgs milestoneTitle() {
            return $_arg("milestoneTitle");
        }

        /**
         * Milestone applied to the work item (maximum is 100 milestones).
         */
        public WorkItemsArgs milestoneTitle(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneTitle", options);
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemsArgs milestoneWildcardId() {
            return $_arg("milestoneWildcardId");
        }

        /**
         * Filter by milestone ID wildcard. Incompatible with `milestoneTitle`.
         */
        public WorkItemsArgs milestoneWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("milestoneWildcardId", options);
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemsArgs myReactionEmoji() {
            return $_arg("myReactionEmoji");
        }

        /**
         * Filter by reaction emoji applied by the current user. Wildcard values `NONE` and `ANY` are supported.
         */
        public WorkItemsArgs myReactionEmoji(Consumer<CgArgBuilder> options) {
            return $_arg("myReactionEmoji", options);
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemsArgs iids() {
            return $_arg("iids");
        }

        /**
         * List of IIDs of work items. For example, `["1", "2"]` (maximum is 100 IIDs).
         */
        public WorkItemsArgs iids(Consumer<CgArgBuilder> options) {
            return $_arg("iids", options);
        }

        /**
         * Current state of the work item.
         */
        public WorkItemsArgs state() {
            return $_arg("state");
        }

        /**
         * Current state of the work item.
         */
        public WorkItemsArgs state(Consumer<CgArgBuilder> options) {
            return $_arg("state", options);
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter work items by the given work item types.
         */
        public WorkItemsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemsArgs workItemTypeIds() {
            return $_arg("workItemTypeIds");
        }

        /**
         * Filter work items by work item type global IDs.
         */
        public WorkItemsArgs workItemTypeIds(Consumer<CgArgBuilder> options) {
            return $_arg("workItemTypeIds", options);
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemsArgs createdBefore() {
            return $_arg("createdBefore");
        }

        /**
         * Work items created before the timestamp.
         */
        public WorkItemsArgs createdBefore(Consumer<CgArgBuilder> options) {
            return $_arg("createdBefore", options);
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemsArgs createdAfter() {
            return $_arg("createdAfter");
        }

        /**
         * Work items created after the timestamp.
         */
        public WorkItemsArgs createdAfter(Consumer<CgArgBuilder> options) {
            return $_arg("createdAfter", options);
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemsArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Work items updated before the timestamp.
         */
        public WorkItemsArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemsArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Work items updated after the timestamp.
         */
        public WorkItemsArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemsArgs dueBefore() {
            return $_arg("dueBefore");
        }

        /**
         * Work items due before the timestamp.
         */
        public WorkItemsArgs dueBefore(Consumer<CgArgBuilder> options) {
            return $_arg("dueBefore", options);
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemsArgs dueAfter() {
            return $_arg("dueAfter");
        }

        /**
         * Work items due after the timestamp.
         */
        public WorkItemsArgs dueAfter(Consumer<CgArgBuilder> options) {
            return $_arg("dueAfter", options);
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemsArgs closedBefore() {
            return $_arg("closedBefore");
        }

        /**
         * Work items closed before the date.
         */
        public WorkItemsArgs closedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("closedBefore", options);
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemsArgs closedAfter() {
            return $_arg("closedAfter");
        }

        /**
         * Work items closed after the date.
         */
        public WorkItemsArgs closedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("closedAfter", options);
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemsArgs subscribed() {
            return $_arg("subscribed");
        }

        /**
         * Work items the current user is subscribed to.
         */
        public WorkItemsArgs subscribed(Consumer<CgArgBuilder> options) {
            return $_arg("subscribed", options);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not() {
            return $_arg("not");
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * Negated work item arguments.
         */
        public WorkItemsArgs not(Consumer<NegatedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("not", new NegatedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or() {
            return $_arg("or");
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection);
        }

        /**
         * List of arguments with inclusive `OR`.
         */
        public WorkItemsArgs or(Consumer<UnionedWorkItemFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("or", new UnionedWorkItemFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters() {
            return $_arg("hierarchyFilters");
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection);
        }

        /**
         * Filtering options related to the work item hierarchy. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs hierarchyFilters(Consumer<HierarchyFilterInputCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("hierarchyFilters", new HierarchyFilterInputCgBuilder(), selection, options);
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemsArgs parentIds() {
            return $_arg("parentIds");
        }

        /**
         * Filter work items by global IDs of their parent items (maximum is 100 IDs).
         */
        public WorkItemsArgs parentIds(Consumer<CgArgBuilder> options) {
            return $_arg("parentIds", options);
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs parentWildcardId() {
            return $_arg("parentWildcardId");
        }

        /**
         * Filter by parent ID wildcard. Incompatible with parentIds. Introduced in GitLab 18.5: Status: Experiment.
         */
        public WorkItemsArgs parentWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("parentWildcardId", options);
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs includeDescendantWorkItems() {
            return $_arg("includeDescendantWorkItems");
        }

        /**
         * Whether to include work items of descendant parents when filtering by parent_ids. Introduced in GitLab 18.3: Status: Experiment.
         */
        public WorkItemsArgs includeDescendantWorkItems(Consumer<CgArgBuilder> options) {
            return $_arg("includeDescendantWorkItems", options);
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemsArgs releaseTag() {
            return $_arg("releaseTag");
        }

        /**
         * Release tag associated with the work item's milestone (maximum is 100 tags). Ignored when parent is a group.
         */
        public WorkItemsArgs releaseTag(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTag", options);
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemsArgs releaseTagWildcardId() {
            return $_arg("releaseTagWildcardId");
        }

        /**
         * Filter by release tag wildcard.
         */
        public WorkItemsArgs releaseTagWildcardId(Consumer<CgArgBuilder> options) {
            return $_arg("releaseTagWildcardId", options);
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemsArgs crmContactId() {
            return $_arg("crmContactId");
        }

        /**
         * Filter by ID of CRM contact.
         */
        public WorkItemsArgs crmContactId(Consumer<CgArgBuilder> options) {
            return $_arg("crmContactId", options);
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemsArgs crmOrganizationId() {
            return $_arg("crmOrganizationId");
        }

        /**
         * Filter by ID of CRM contact organization.
         */
        public WorkItemsArgs crmOrganizationId(Consumer<CgArgBuilder> options) {
            return $_arg("crmOrganizationId", options);
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort work items by criteria.
         */
        public WorkItemsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last(Consumer<CgArgBuilder> options) {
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
