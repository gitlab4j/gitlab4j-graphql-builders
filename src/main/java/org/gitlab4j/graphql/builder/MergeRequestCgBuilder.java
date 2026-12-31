package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class MergeRequestCgBuilder extends CgTypeBuilder<MergeRequestCgBuilder> {

    public MergeRequestCgBuilder() {
        super("MergeRequest");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestCgBuilder $_addAllFields() {
        $_field("allowCollaboration");
        $_field("allowsMultipleAssignees");
        $_field("allowsMultipleReviewers");
        $_field("approvalsLeft");
        $_field("approvalsRequired");
        $_field("approved");
        $_field("autoMergeEnabled");
        $_field("autoMergeStrategy");
        $_field("availableAutoMergeStrategies");
        $_field("closedAt");
        $_field("commitCount");
        $_field("conflicts");
        $_field("createdAt");
        $_field("defaultMergeCommitMessage");
        $_field("defaultSquashCommitMessage");
        $_field("description");
        $_field("descriptionHtml");
        $_field("detailedMergeStatus");
        $_field("diffHeadSha");
        $_field("discussionLocked");
        $_field("divergedFromTargetBranch");
        $_field("downvotes");
        $_field("draft");
        $_field("forceRemoveSourceBranch");
        $_field("hasCi");
        $_field("hasSecurityReports");
        $_field("hidden");
        $_field("humanTimeEstimate");
        $_field("humanTotalTimeSpent");
        $_field("id");
        $_field("iid");
        $_field("inProgressMergeCommitSha");
        $_field("mergeAfter");
        $_field("mergeCommitSha");
        $_field("mergeError");
        $_field("mergeOngoing");
        $_field("mergeStatusEnum");
        $_field("mergeable");
        $_field("mergeableDiscussionsState");
        $_field("mergedAt");
        $_field("name");
        $_field("preparedAt");
        $_field("projectId");
        $_field("rebaseCommitSha");
        $_field("rebaseInProgress");
        $_field("reference");
        $_field("resolvableDiscussionsCount");
        $_field("resolvedDiscussionsCount");
        $_field("retargeted");
        $_field("securityReportsUpToDateOnTargetBranch");
        $_field("shouldBeRebased");
        $_field("shouldRemoveSourceBranch");
        $_field("sourceBranch");
        $_field("sourceBranchExists");
        $_field("sourceBranchProtected");
        $_field("sourceProjectId");
        $_field("squash");
        $_field("squashOnMerge");
        $_field("squashReadOnly");
        $_field("state");
        $_field("subscribed");
        $_field("supportsLockOnMerge");
        $_field("targetBranch");
        $_field("targetBranchExists");
        $_field("targetBranchPath");
        $_field("targetProjectId");
        $_field("timeEstimate");
        $_field("title");
        $_field("titleHtml");
        $_field("totalTimeSpent");
        $_field("updatedAt");
        $_field("upvotes");
        $_field("userDiscussionsCount");
        $_field("userNotesCount");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * AI-recommended reviewers for the merge request. Returns `null` unless the recommend reviewers flow is enabled for the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder aiSuggestedReviewers(Consumer<AiSuggestedReviewerConnectionCgBuilder> selection) {
        return $_field("aiSuggestedReviewers", new AiSuggestedReviewerConnectionCgBuilder(), selection);
    }

    /**
     * AI-recommended reviewers for the merge request. Returns `null` unless the recommend reviewers flow is enabled for the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder aiSuggestedReviewers(AiSuggestedReviewerConnectionCgBuilder selection) {
        return $_field("aiSuggestedReviewers", selection);
    }

    /**
     * AI-recommended reviewers for the merge request. Returns `null` unless the recommend reviewers flow is enabled for the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder aiSuggestedReviewers(Consumer<AiSuggestedReviewerConnectionCgBuilder> selection, Consumer<AiSuggestedReviewersArgs> options) {
        return $_field("aiSuggestedReviewers", new AiSuggestedReviewerConnectionCgBuilder(), selection, new AiSuggestedReviewersArgs(), options);
    }

    /**
     * AI-recommended reviewers for the merge request. Returns `null` unless the recommend reviewers flow is enabled for the project. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder aiSuggestedReviewers(AiSuggestedReviewerConnectionCgBuilder selection, Consumer<AiSuggestedReviewersArgs> options) {
        return $_field("aiSuggestedReviewers", selection, new AiSuggestedReviewersArgs(), options);
    }

    /**
     * Indicates if members of the target project can push to the fork.
     */
    public MergeRequestCgBuilder allowCollaboration() {
        return $_field("allowCollaboration");
    }

    /**
     * Indicates if members of the target project can push to the fork.
     */
    public MergeRequestCgBuilder allowCollaboration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowCollaboration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allows assigning multiple users to a merge request.
     */
    public MergeRequestCgBuilder allowsMultipleAssignees() {
        return $_field("allowsMultipleAssignees");
    }

    /**
     * Allows assigning multiple users to a merge request.
     */
    public MergeRequestCgBuilder allowsMultipleAssignees(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleAssignees", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allows assigning multiple reviewers to a merge request.
     */
    public MergeRequestCgBuilder allowsMultipleReviewers() {
        return $_field("allowsMultipleReviewers");
    }

    /**
     * Allows assigning multiple reviewers to a merge request.
     */
    public MergeRequestCgBuilder allowsMultipleReviewers(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowsMultipleReviewers", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information relating to rules that must be satisfied to merge the merge request.
     */
    public MergeRequestCgBuilder approvalState(Consumer<MergeRequestApprovalStateCgBuilder> selection) {
        return $_field("approvalState", new MergeRequestApprovalStateCgBuilder(), selection);
    }

    /**
     * Information relating to rules that must be satisfied to merge the merge request.
     */
    public MergeRequestCgBuilder approvalState(MergeRequestApprovalStateCgBuilder selection) {
        return $_field("approvalState", selection);
    }

    /**
     * Information relating to rules that must be satisfied to merge the merge request.
     */
    public MergeRequestCgBuilder approvalState(Consumer<MergeRequestApprovalStateCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalState", new MergeRequestApprovalStateCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information relating to rules that must be satisfied to merge the merge request.
     */
    public MergeRequestCgBuilder approvalState(MergeRequestApprovalStateCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalState", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of approvals left.
     */
    public MergeRequestCgBuilder approvalsLeft() {
        return $_field("approvalsLeft");
    }

    /**
     * Number of approvals left.
     */
    public MergeRequestCgBuilder approvalsLeft(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalsLeft", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of approvals required.
     */
    public MergeRequestCgBuilder approvalsRequired() {
        return $_field("approvalsRequired");
    }

    /**
     * Number of approvals required.
     */
    public MergeRequestCgBuilder approvalsRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approvalsRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request has all the required approvals.
     */
    public MergeRequestCgBuilder approved() {
        return $_field("approved");
    }

    /**
     * Indicates if the merge request has all the required approvals.
     */
    public MergeRequestCgBuilder approved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("approved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users who approved the merge request.
     */
    public MergeRequestCgBuilder approvedBy(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("approvedBy", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Users who approved the merge request.
     */
    public MergeRequestCgBuilder approvedBy(UserCoreConnectionCgBuilder selection) {
        return $_field("approvedBy", selection);
    }

    /**
     * Users who approved the merge request.
     */
    public MergeRequestCgBuilder approvedBy(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ApprovedByArgs> options) {
        return $_field("approvedBy", new UserCoreConnectionCgBuilder(), selection, new ApprovedByArgs(), options);
    }

    /**
     * Users who approved the merge request.
     */
    public MergeRequestCgBuilder approvedBy(UserCoreConnectionCgBuilder selection, Consumer<ApprovedByArgs> options) {
        return $_field("approvedBy", selection, new ApprovedByArgs(), options);
    }

    /**
     * Assignees of the merge request.
     */
    public MergeRequestCgBuilder assignees(Consumer<MergeRequestAssigneeConnectionCgBuilder> selection) {
        return $_field("assignees", new MergeRequestAssigneeConnectionCgBuilder(), selection);
    }

    /**
     * Assignees of the merge request.
     */
    public MergeRequestCgBuilder assignees(MergeRequestAssigneeConnectionCgBuilder selection) {
        return $_field("assignees", selection);
    }

    /**
     * Assignees of the merge request.
     */
    public MergeRequestCgBuilder assignees(Consumer<MergeRequestAssigneeConnectionCgBuilder> selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", new MergeRequestAssigneeConnectionCgBuilder(), selection, new AssigneesArgs(), options);
    }

    /**
     * Assignees of the merge request.
     */
    public MergeRequestCgBuilder assignees(MergeRequestAssigneeConnectionCgBuilder selection, Consumer<AssigneesArgs> options) {
        return $_field("assignees", selection, new AssigneesArgs(), options);
    }

    /**
     * User who created the merge request.
     */
    public MergeRequestCgBuilder author(Consumer<MergeRequestAuthorCgBuilder> selection) {
        return $_field("author", new MergeRequestAuthorCgBuilder(), selection);
    }

    /**
     * User who created the merge request.
     */
    public MergeRequestCgBuilder author(MergeRequestAuthorCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User who created the merge request.
     */
    public MergeRequestCgBuilder author(Consumer<MergeRequestAuthorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new MergeRequestAuthorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the merge request.
     */
    public MergeRequestCgBuilder author(MergeRequestAuthorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if auto merge is enabled for the merge request.
     */
    public MergeRequestCgBuilder autoMergeEnabled() {
        return $_field("autoMergeEnabled");
    }

    /**
     * Indicates if auto merge is enabled for the merge request.
     */
    public MergeRequestCgBuilder autoMergeEnabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoMergeEnabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Selected auto merge strategy.
     */
    public MergeRequestCgBuilder autoMergeStrategy() {
        return $_field("autoMergeStrategy");
    }

    /**
     * Selected auto merge strategy.
     */
    public MergeRequestCgBuilder autoMergeStrategy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("autoMergeStrategy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Array of available auto merge strategies.
     */
    public MergeRequestCgBuilder availableAutoMergeStrategies() {
        return $_field("availableAutoMergeStrategies");
    }

    /**
     * Array of available auto merge strategies.
     */
    public MergeRequestCgBuilder availableAutoMergeStrategies(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableAutoMergeStrategies", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the merge request.
     */
    public MergeRequestCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection);
    }

    /**
     * Quick actions available to the current user on the merge request.
     */
    public MergeRequestCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection) {
        return $_field("availableQuickActions", selection);
    }

    /**
     * Quick actions available to the current user on the merge request.
     */
    public MergeRequestCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the merge request.
     */
    public MergeRequestCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of emoji reactions associated with the merge request.
     */
    public MergeRequestCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection);
    }

    /**
     * List of emoji reactions associated with the merge request.
     */
    public MergeRequestCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection) {
        return $_field("awardEmoji", selection);
    }

    /**
     * List of emoji reactions associated with the merge request.
     */
    public MergeRequestCgBuilder awardEmoji(Consumer<AwardEmojiConnectionCgBuilder> selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", new AwardEmojiConnectionCgBuilder(), selection, new AwardEmojiArgs(), options);
    }

    /**
     * List of emoji reactions associated with the merge request.
     */
    public MergeRequestCgBuilder awardEmoji(AwardEmojiConnectionCgBuilder selection, Consumer<AwardEmojiArgs> options) {
        return $_field("awardEmoji", selection, new AwardEmojiArgs(), options);
    }

    /**
     * Merge requests that block another merge request from merging. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder blockingMergeRequests(Consumer<BlockingMergeRequestsCgBuilder> selection) {
        return $_field("blockingMergeRequests", new BlockingMergeRequestsCgBuilder(), selection);
    }

    /**
     * Merge requests that block another merge request from merging. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder blockingMergeRequests(BlockingMergeRequestsCgBuilder selection) {
        return $_field("blockingMergeRequests", selection);
    }

    /**
     * Merge requests that block another merge request from merging. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder blockingMergeRequests(Consumer<BlockingMergeRequestsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingMergeRequests", new BlockingMergeRequestsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge requests that block another merge request from merging. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder blockingMergeRequests(BlockingMergeRequestsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blockingMergeRequests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users that have requested changes to the merge request.
     */
    public MergeRequestCgBuilder changeRequesters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("changeRequesters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Users that have requested changes to the merge request.
     */
    public MergeRequestCgBuilder changeRequesters(UserCoreConnectionCgBuilder selection) {
        return $_field("changeRequesters", selection);
    }

    /**
     * Users that have requested changes to the merge request.
     */
    public MergeRequestCgBuilder changeRequesters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ChangeRequestersArgs> options) {
        return $_field("changeRequesters", new UserCoreConnectionCgBuilder(), selection, new ChangeRequestersArgs(), options);
    }

    /**
     * Users that have requested changes to the merge request.
     */
    public MergeRequestCgBuilder changeRequesters(UserCoreConnectionCgBuilder selection, Consumer<ChangeRequestersArgs> options) {
        return $_field("changeRequesters", selection, new ChangeRequestersArgs(), options);
    }

    /**
     * Timestamp of when the merge request was closed, null if not closed.
     */
    public MergeRequestCgBuilder closedAt() {
        return $_field("closedAt");
    }

    /**
     * Timestamp of when the merge request was closed, null if not closed.
     */
    public MergeRequestCgBuilder closedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code quality reports comparison reported on the merge request.
     */
    public MergeRequestCgBuilder codequalityReportsComparer(Consumer<CodequalityReportsComparerCgBuilder> selection) {
        return $_field("codequalityReportsComparer", new CodequalityReportsComparerCgBuilder(), selection);
    }

    /**
     * Code quality reports comparison reported on the merge request.
     */
    public MergeRequestCgBuilder codequalityReportsComparer(CodequalityReportsComparerCgBuilder selection) {
        return $_field("codequalityReportsComparer", selection);
    }

    /**
     * Code quality reports comparison reported on the merge request.
     */
    public MergeRequestCgBuilder codequalityReportsComparer(Consumer<CodequalityReportsComparerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codequalityReportsComparer", new CodequalityReportsComparerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code quality reports comparison reported on the merge request.
     */
    public MergeRequestCgBuilder codequalityReportsComparer(CodequalityReportsComparerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("codequalityReportsComparer", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public MergeRequestCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * All commenters on the noteable.
     */
    public MergeRequestCgBuilder commenters(UserCoreConnectionCgBuilder selection) {
        return $_field("commenters", selection);
    }

    /**
     * All commenters on the noteable.
     */
    public MergeRequestCgBuilder commenters(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", new UserCoreConnectionCgBuilder(), selection, new CommentersArgs(), options);
    }

    /**
     * All commenters on the noteable.
     */
    public MergeRequestCgBuilder commenters(UserCoreConnectionCgBuilder selection, Consumer<CommentersArgs> options) {
        return $_field("commenters", selection, new CommentersArgs(), options);
    }

    /**
     * Number of commits in the merge request.
     */
    public MergeRequestCgBuilder commitCount() {
        return $_field("commitCount");
    }

    /**
     * Number of commits in the merge request.
     */
    public MergeRequestCgBuilder commitCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge request commits.
     */
    public MergeRequestCgBuilder commits(Consumer<CommitConnectionCgBuilder> selection) {
        return $_field("commits", new CommitConnectionCgBuilder(), selection);
    }

    /**
     * Merge request commits.
     */
    public MergeRequestCgBuilder commits(CommitConnectionCgBuilder selection) {
        return $_field("commits", selection);
    }

    /**
     * Merge request commits.
     */
    public MergeRequestCgBuilder commits(Consumer<CommitConnectionCgBuilder> selection, Consumer<CommitsArgs> options) {
        return $_field("commits", new CommitConnectionCgBuilder(), selection, new CommitsArgs(), options);
    }

    /**
     * Merge request commits.
     */
    public MergeRequestCgBuilder commits(CommitConnectionCgBuilder selection, Consumer<CommitsArgs> options) {
        return $_field("commits", selection, new CommitsArgs(), options);
    }

    /**
     * Merge request commits excluding merge commits.
     */
    public MergeRequestCgBuilder commitsWithoutMergeCommits(Consumer<CommitConnectionCgBuilder> selection) {
        return $_field("commitsWithoutMergeCommits", new CommitConnectionCgBuilder(), selection);
    }

    /**
     * Merge request commits excluding merge commits.
     */
    public MergeRequestCgBuilder commitsWithoutMergeCommits(CommitConnectionCgBuilder selection) {
        return $_field("commitsWithoutMergeCommits", selection);
    }

    /**
     * Merge request commits excluding merge commits.
     */
    public MergeRequestCgBuilder commitsWithoutMergeCommits(Consumer<CommitConnectionCgBuilder> selection, Consumer<CommitsWithoutMergeCommitsArgs> options) {
        return $_field("commitsWithoutMergeCommits", new CommitConnectionCgBuilder(), selection, new CommitsWithoutMergeCommitsArgs(), options);
    }

    /**
     * Merge request commits excluding merge commits.
     */
    public MergeRequestCgBuilder commitsWithoutMergeCommits(CommitConnectionCgBuilder selection, Consumer<CommitsWithoutMergeCommitsArgs> options) {
        return $_field("commitsWithoutMergeCommits", selection, new CommitsWithoutMergeCommitsArgs(), options);
    }

    /**
     * Users who have added commits to the merge request.
     */
    public MergeRequestCgBuilder committers(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("committers", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Users who have added commits to the merge request.
     */
    public MergeRequestCgBuilder committers(UserCoreConnectionCgBuilder selection) {
        return $_field("committers", selection);
    }

    /**
     * Users who have added commits to the merge request.
     */
    public MergeRequestCgBuilder committers(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<CommittersArgs> options) {
        return $_field("committers", new UserCoreConnectionCgBuilder(), selection, new CommittersArgs(), options);
    }

    /**
     * Users who have added commits to the merge request.
     */
    public MergeRequestCgBuilder committers(UserCoreConnectionCgBuilder selection, Consumer<CommittersArgs> options) {
        return $_field("committers", selection, new CommittersArgs(), options);
    }

    /**
     * Files with conflicts that prevent the merge request from being merged, including raw Git conflict markers. Null unless the merge request cannot be merged and the current user can push to the source branch. This field can only be resolved once per request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictFiles(Consumer<MergeRequestConflictCgBuilder> selection) {
        return $_field("conflictFiles", new MergeRequestConflictCgBuilder(), selection);
    }

    /**
     * Files with conflicts that prevent the merge request from being merged, including raw Git conflict markers. Null unless the merge request cannot be merged and the current user can push to the source branch. This field can only be resolved once per request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictFiles(MergeRequestConflictCgBuilder selection) {
        return $_field("conflictFiles", selection);
    }

    /**
     * Files with conflicts that prevent the merge request from being merged, including raw Git conflict markers. Null unless the merge request cannot be merged and the current user can push to the source branch. This field can only be resolved once per request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictFiles(Consumer<MergeRequestConflictCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conflictFiles", new MergeRequestConflictCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Files with conflicts that prevent the merge request from being merged, including raw Git conflict markers. Null unless the merge request cannot be merged and the current user can push to the source branch. This field can only be resolved once per request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictFiles(MergeRequestConflictCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conflictFiles", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Why conflict files are or are not available. Use alongside conflictFiles to distinguish permission errors, unchecked mergeability, and missing branches. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictStatus() {
        return $_field("conflictStatus");
    }

    /**
     * Why conflict files are or are not available. Use alongside conflictFiles to distinguish permission errors, unchecked mergeability, and missing branches. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder conflictStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conflictStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request has conflicts.
     */
    public MergeRequestCgBuilder conflicts() {
        return $_field("conflicts");
    }

    /**
     * Indicates if the merge request has conflicts.
     */
    public MergeRequestCgBuilder conflicts(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("conflicts", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the merge request was created.
     */
    public MergeRequestCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the merge request was created.
     */
    public MergeRequestCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public MergeRequestCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection);
    }

    /**
     * To-do items for the current user.
     */
    public MergeRequestCgBuilder currentUserTodos(TodoConnectionCgBuilder selection) {
        return $_field("currentUserTodos", selection);
    }

    /**
     * To-do items for the current user.
     */
    public MergeRequestCgBuilder currentUserTodos(Consumer<TodoConnectionCgBuilder> selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", new TodoConnectionCgBuilder(), selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * To-do items for the current user.
     */
    public MergeRequestCgBuilder currentUserTodos(TodoConnectionCgBuilder selection, Consumer<CurrentUserTodosArgs> options) {
        return $_field("currentUserTodos", selection, new CurrentUserTodosArgs(), options);
    }

    /**
     * Default merge commit message of the merge request.
     */
    public MergeRequestCgBuilder defaultMergeCommitMessage() {
        return $_field("defaultMergeCommitMessage");
    }

    /**
     * Default merge commit message of the merge request.
     */
    public MergeRequestCgBuilder defaultMergeCommitMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultMergeCommitMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Default squash commit message of the merge request.
     */
    public MergeRequestCgBuilder defaultSquashCommitMessage() {
        return $_field("defaultSquashCommitMessage");
    }

    /**
     * Default squash commit message of the merge request.
     */
    public MergeRequestCgBuilder defaultSquashCommitMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultSquashCommitMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the merge request (Markdown rendered as HTML for caching).
     */
    public MergeRequestCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the merge request (Markdown rendered as HTML for caching).
     */
    public MergeRequestCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MergeRequestCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public MergeRequestCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Detailed merge status of the merge request.
     */
    public MergeRequestCgBuilder detailedMergeStatus() {
        return $_field("detailedMergeStatus");
    }

    /**
     * Detailed merge status of the merge request.
     */
    public MergeRequestCgBuilder detailedMergeStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("detailedMergeStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff head SHA of the merge request.
     */
    public MergeRequestCgBuilder diffHeadSha() {
        return $_field("diffHeadSha");
    }

    /**
     * Diff head SHA of the merge request.
     */
    public MergeRequestCgBuilder diffHeadSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffHeadSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * References of the base SHA, the head SHA, and the start SHA for the merge request.
     */
    public MergeRequestCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection);
    }

    /**
     * References of the base SHA, the head SHA, and the start SHA for the merge request.
     */
    public MergeRequestCgBuilder diffRefs(DiffRefsCgBuilder selection) {
        return $_field("diffRefs", selection);
    }

    /**
     * References of the base SHA, the head SHA, and the start SHA for the merge request.
     */
    public MergeRequestCgBuilder diffRefs(Consumer<DiffRefsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", new DiffRefsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * References of the base SHA, the head SHA, and the start SHA for the merge request.
     */
    public MergeRequestCgBuilder diffRefs(DiffRefsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffRefs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Details about which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStats(Consumer<DiffStatsCgBuilder> selection) {
        return $_field("diffStats", new DiffStatsCgBuilder(), selection);
    }

    /**
     * Details about which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStats(DiffStatsCgBuilder selection) {
        return $_field("diffStats", selection);
    }

    /**
     * Details about which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStats(Consumer<DiffStatsCgBuilder> selection, Consumer<DiffStatsArgs> options) {
        return $_field("diffStats", new DiffStatsCgBuilder(), selection, new DiffStatsArgs(), options);
    }

    /**
     * Details about which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStats(DiffStatsCgBuilder selection, Consumer<DiffStatsArgs> options) {
        return $_field("diffStats", selection, new DiffStatsArgs(), options);
    }

    /**
     * Summary of which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStatsSummary(Consumer<DiffStatsSummaryCgBuilder> selection) {
        return $_field("diffStatsSummary", new DiffStatsSummaryCgBuilder(), selection);
    }

    /**
     * Summary of which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStatsSummary(DiffStatsSummaryCgBuilder selection) {
        return $_field("diffStatsSummary", selection);
    }

    /**
     * Summary of which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStatsSummary(Consumer<DiffStatsSummaryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStatsSummary", new DiffStatsSummaryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Summary of which files were changed in the merge request.
     */
    public MergeRequestCgBuilder diffStatsSummary(DiffStatsSummaryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffStatsSummary", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diffs of the merge request, including per-file patch text. Files whose content is omitted because they exceed size limits are reported with the `collapsed` or `too_large` flags. When a page exceeds the diff size limits, later files are omitted entirely and the connection `overflow` field is set. Supports forward-only pagination. This field can only be resolved 10 times in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder diffs(Consumer<DiffConnectionCgBuilder> selection) {
        return $_field("diffs", new DiffConnectionCgBuilder(), selection);
    }

    /**
     * Diffs of the merge request, including per-file patch text. Files whose content is omitted because they exceed size limits are reported with the `collapsed` or `too_large` flags. When a page exceeds the diff size limits, later files are omitted entirely and the connection `overflow` field is set. Supports forward-only pagination. This field can only be resolved 10 times in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder diffs(DiffConnectionCgBuilder selection) {
        return $_field("diffs", selection);
    }

    /**
     * Diffs of the merge request, including per-file patch text. Files whose content is omitted because they exceed size limits are reported with the `collapsed` or `too_large` flags. When a page exceeds the diff size limits, later files are omitted entirely and the connection `overflow` field is set. Supports forward-only pagination. This field can only be resolved 10 times in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder diffs(Consumer<DiffConnectionCgBuilder> selection, Consumer<DiffsArgs> options) {
        return $_field("diffs", new DiffConnectionCgBuilder(), selection, new DiffsArgs(), options);
    }

    /**
     * Diffs of the merge request, including per-file patch text. Files whose content is omitted because they exceed size limits are reported with the `collapsed` or `too_large` flags. When a page exceeds the diff size limits, later files are omitted entirely and the connection `overflow` field is set. Supports forward-only pagination. This field can only be resolved 10 times in any single request. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder diffs(DiffConnectionCgBuilder selection, Consumer<DiffsArgs> options) {
        return $_field("diffs", selection, new DiffsArgs(), options);
    }

    /**
     * Indicates if comments on the merge request are locked to members only.
     */
    public MergeRequestCgBuilder discussionLocked() {
        return $_field("discussionLocked");
    }

    /**
     * Indicates if comments on the merge request are locked to members only.
     */
    public MergeRequestCgBuilder discussionLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public MergeRequestCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * All discussions on the noteable.
     */
    public MergeRequestCgBuilder discussions(DiscussionConnectionCgBuilder selection) {
        return $_field("discussions", selection);
    }

    /**
     * All discussions on the noteable.
     */
    public MergeRequestCgBuilder discussions(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", new DiscussionConnectionCgBuilder(), selection, new DiscussionsArgs(), options);
    }

    /**
     * All discussions on the noteable.
     */
    public MergeRequestCgBuilder discussions(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsArgs> options) {
        return $_field("discussions", selection, new DiscussionsArgs(), options);
    }

    /**
     * Discussions on the merge request, including synthetic system notes generated from resource events such as label, milestone, and state changes. Supports forward-only pagination. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder discussionsWithActivity(Consumer<DiscussionConnectionCgBuilder> selection) {
        return $_field("discussionsWithActivity", new DiscussionConnectionCgBuilder(), selection);
    }

    /**
     * Discussions on the merge request, including synthetic system notes generated from resource events such as label, milestone, and state changes. Supports forward-only pagination. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder discussionsWithActivity(DiscussionConnectionCgBuilder selection) {
        return $_field("discussionsWithActivity", selection);
    }

    /**
     * Discussions on the merge request, including synthetic system notes generated from resource events such as label, milestone, and state changes. Supports forward-only pagination. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder discussionsWithActivity(Consumer<DiscussionConnectionCgBuilder> selection, Consumer<DiscussionsWithActivityArgs> options) {
        return $_field("discussionsWithActivity", new DiscussionConnectionCgBuilder(), selection, new DiscussionsWithActivityArgs(), options);
    }

    /**
     * Discussions on the merge request, including synthetic system notes generated from resource events such as label, milestone, and state changes. Supports forward-only pagination. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder discussionsWithActivity(DiscussionConnectionCgBuilder selection, Consumer<DiscussionsWithActivityArgs> options) {
        return $_field("discussionsWithActivity", selection, new DiscussionsWithActivityArgs(), options);
    }

    /**
     * Indicates if the source branch is behind the target branch.
     */
    public MergeRequestCgBuilder divergedFromTargetBranch() {
        return $_field("divergedFromTargetBranch");
    }

    /**
     * Indicates if the source branch is behind the target branch.
     */
    public MergeRequestCgBuilder divergedFromTargetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("divergedFromTargetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of downvotes for the merge request.
     */
    public MergeRequestCgBuilder downvotes() {
        return $_field("downvotes");
    }

    /**
     * Number of downvotes for the merge request.
     */
    public MergeRequestCgBuilder downvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request is a draft.
     */
    public MergeRequestCgBuilder draft() {
        return $_field("draft");
    }

    /**
     * Indicates if the merge request is a draft.
     */
    public MergeRequestCgBuilder draft(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("draft", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the GitLab Duo resolve dependency bump breaking changes flow can be triggered for the merge request. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder duoDependencyBumpBreakingChangesAvailable() {
        return $_field("duoDependencyBumpBreakingChangesAvailable");
    }

    /**
     * Indicates whether the GitLab Duo resolve dependency bump breaking changes flow can be triggered for the merge request. Introduced in GitLab 19.2: Status: Experiment.
     */
    public MergeRequestCgBuilder duoDependencyBumpBreakingChangesAvailable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoDependencyBumpBreakingChangesAvailable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the merge request.
     */
    public MergeRequestCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowMergeRequestLinkConnectionCgBuilder> selection) {
        return $_field("duoWorkflowLinks", new DuoWorkflowMergeRequestLinkConnectionCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the merge request.
     */
    public MergeRequestCgBuilder duoWorkflowLinks(DuoWorkflowMergeRequestLinkConnectionCgBuilder selection) {
        return $_field("duoWorkflowLinks", selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the merge request.
     */
    public MergeRequestCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowMergeRequestLinkConnectionCgBuilder> selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", new DuoWorkflowMergeRequestLinkConnectionCgBuilder(), selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the merge request.
     */
    public MergeRequestCgBuilder duoWorkflowLinks(DuoWorkflowMergeRequestLinkConnectionCgBuilder selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * Duo Workflow sessions associated with the merge request. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MergeRequestCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection);
    }

    /**
     * Duo Workflow sessions associated with the merge request. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MergeRequestCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection) {
        return $_field("duoWorkflows", selection);
    }

    /**
     * Duo Workflow sessions associated with the merge request. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MergeRequestCgBuilder duoWorkflows(Consumer<DuoWorkflowConnectionCgBuilder> selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", new DuoWorkflowConnectionCgBuilder(), selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Duo Workflow sessions associated with the merge request. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MergeRequestCgBuilder duoWorkflows(DuoWorkflowConnectionCgBuilder selection, Consumer<DuoWorkflowsArgs> options) {
        return $_field("duoWorkflows", selection, new DuoWorkflowsArgs(), options);
    }

    /**
     * Vulnerability finding reports comparison reported on the merge request. Introduced in GitLab 16.1: Status: Experiment.
     */
    public MergeRequestCgBuilder findingReportsComparer(Consumer<FindingReportsComparerCgBuilder> selection) {
        return $_field("findingReportsComparer", new FindingReportsComparerCgBuilder(), selection);
    }

    /**
     * Vulnerability finding reports comparison reported on the merge request. Introduced in GitLab 16.1: Status: Experiment.
     */
    public MergeRequestCgBuilder findingReportsComparer(FindingReportsComparerCgBuilder selection) {
        return $_field("findingReportsComparer", selection);
    }

    /**
     * Vulnerability finding reports comparison reported on the merge request. Introduced in GitLab 16.1: Status: Experiment.
     */
    public MergeRequestCgBuilder findingReportsComparer(Consumer<FindingReportsComparerCgBuilder> selection, Consumer<FindingReportsComparerArgs> options) {
        return $_field("findingReportsComparer", new FindingReportsComparerCgBuilder(), selection, new FindingReportsComparerArgs(), options);
    }

    /**
     * Vulnerability finding reports comparison reported on the merge request. Introduced in GitLab 16.1: Status: Experiment.
     */
    public MergeRequestCgBuilder findingReportsComparer(FindingReportsComparerCgBuilder selection, Consumer<FindingReportsComparerArgs> options) {
        return $_field("findingReportsComparer", selection, new FindingReportsComparerArgs(), options);
    }

    /**
     * Indicates if the project settings will lead to source branch deletion after merge.
     */
    public MergeRequestCgBuilder forceRemoveSourceBranch() {
        return $_field("forceRemoveSourceBranch");
    }

    /**
     * Indicates if the project settings will lead to source branch deletion after merge.
     */
    public MergeRequestCgBuilder forceRemoveSourceBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("forceRemoveSourceBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of approvals left, counting Code Owner rules that share a section and approvers as a single rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder groupedApprovalsLeft() {
        return $_field("groupedApprovalsLeft");
    }

    /**
     * Number of approvals left, counting Code Owner rules that share a section and approvers as a single rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder groupedApprovalsLeft(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupedApprovalsLeft", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of approvals required, counting Code Owner rules that share a section and approvers as a single rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder groupedApprovalsRequired() {
        return $_field("groupedApprovalsRequired");
    }

    /**
     * Number of approvals required, counting Code Owner rules that share a section and approvers as a single rule. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder groupedApprovalsRequired(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("groupedApprovalsRequired", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request has CI.
     */
    public MergeRequestCgBuilder hasCi() {
        return $_field("hasCi");
    }

    /**
     * Indicates if the merge request has CI.
     */
    public MergeRequestCgBuilder hasCi(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasCi", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the source branch has any security reports.
     */
    public MergeRequestCgBuilder hasSecurityReports() {
        return $_field("hasSecurityReports");
    }

    /**
     * Indicates if the source branch has any security reports.
     */
    public MergeRequestCgBuilder hasSecurityReports(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hasSecurityReports", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline running on the branch HEAD of the merge request.
     */
    public MergeRequestCgBuilder headPipeline(Consumer<PipelineCgBuilder> selection) {
        return $_field("headPipeline", new PipelineCgBuilder(), selection);
    }

    /**
     * Pipeline running on the branch HEAD of the merge request.
     */
    public MergeRequestCgBuilder headPipeline(PipelineCgBuilder selection) {
        return $_field("headPipeline", selection);
    }

    /**
     * Pipeline running on the branch HEAD of the merge request.
     */
    public MergeRequestCgBuilder headPipeline(Consumer<PipelineCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("headPipeline", new PipelineCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline running on the branch HEAD of the merge request.
     */
    public MergeRequestCgBuilder headPipeline(PipelineCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("headPipeline", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the merge request is hidden because the author has been banned.
     */
    public MergeRequestCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates the merge request is hidden because the author has been banned.
     */
    public MergeRequestCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable time estimate of the merge request.
     */
    public MergeRequestCgBuilder humanTimeEstimate() {
        return $_field("humanTimeEstimate");
    }

    /**
     * Human-readable time estimate of the merge request.
     */
    public MergeRequestCgBuilder humanTimeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTimeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human-readable total time reported as spent on the merge request.
     */
    public MergeRequestCgBuilder humanTotalTimeSpent() {
        return $_field("humanTotalTimeSpent");
    }

    /**
     * Human-readable total time reported as spent on the merge request.
     */
    public MergeRequestCgBuilder humanTotalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("humanTotalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the merge request.
     */
    public MergeRequestCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the merge request.
     */
    public MergeRequestCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the merge request.
     */
    public MergeRequestCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the merge request.
     */
    public MergeRequestCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit SHA of the merge request if merge is in progress.
     */
    public MergeRequestCgBuilder inProgressMergeCommitSha() {
        return $_field("inProgressMergeCommitSha");
    }

    /**
     * Commit SHA of the merge request if merge is in progress.
     */
    public MergeRequestCgBuilder inProgressMergeCommitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inProgressMergeCommitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Labels of the merge request.
     */
    public MergeRequestCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection);
    }

    /**
     * Labels of the merge request.
     */
    public MergeRequestCgBuilder labels(LabelConnectionCgBuilder selection) {
        return $_field("labels", selection);
    }

    /**
     * Labels of the merge request.
     */
    public MergeRequestCgBuilder labels(Consumer<LabelConnectionCgBuilder> selection, Consumer<LabelsArgs> options) {
        return $_field("labels", new LabelConnectionCgBuilder(), selection, new LabelsArgs(), options);
    }

    /**
     * Labels of the merge request.
     */
    public MergeRequestCgBuilder labels(LabelConnectionCgBuilder selection, Consumer<LabelsArgs> options) {
        return $_field("labels", selection, new LabelsArgs(), options);
    }

    /**
     * Work items linked to this merge request (closing or mentioned). Deprecated in GitLab 19.2: Use `workItemRelations` instead.
     *
     * @deprecated Use `workItemRelations` instead. Deprecated in GitLab 19.2.
     */
    @Deprecated
    public MergeRequestCgBuilder linkedWorkItems(Consumer<MergeRequestLinkedWorkItemCgBuilder> selection) {
        return $_field("linkedWorkItems", new MergeRequestLinkedWorkItemCgBuilder(), selection);
    }

    /**
     * Work items linked to this merge request (closing or mentioned). Deprecated in GitLab 19.2: Use `workItemRelations` instead.
     *
     * @deprecated Use `workItemRelations` instead. Deprecated in GitLab 19.2.
     */
    @Deprecated
    public MergeRequestCgBuilder linkedWorkItems(MergeRequestLinkedWorkItemCgBuilder selection) {
        return $_field("linkedWorkItems", selection);
    }

    /**
     * Work items linked to this merge request (closing or mentioned). Deprecated in GitLab 19.2: Use `workItemRelations` instead.
     *
     * @deprecated Use `workItemRelations` instead. Deprecated in GitLab 19.2.
     */
    @Deprecated
    public MergeRequestCgBuilder linkedWorkItems(Consumer<MergeRequestLinkedWorkItemCgBuilder> selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", new MergeRequestLinkedWorkItemCgBuilder(), selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Work items linked to this merge request (closing or mentioned). Deprecated in GitLab 19.2: Use `workItemRelations` instead.
     *
     * @deprecated Use `workItemRelations` instead. Deprecated in GitLab 19.2.
     */
    @Deprecated
    public MergeRequestCgBuilder linkedWorkItems(MergeRequestLinkedWorkItemCgBuilder selection, Consumer<LinkedWorkItemsArgs> options) {
        return $_field("linkedWorkItems", selection, new LinkedWorkItemsArgs(), options);
    }

    /**
     * Date after which the merge request can be merged.
     */
    public MergeRequestCgBuilder mergeAfter() {
        return $_field("mergeAfter");
    }

    /**
     * Date after which the merge request can be merged.
     */
    public MergeRequestCgBuilder mergeAfter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeAfter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SHA of the merge request commit (set once merged).
     */
    public MergeRequestCgBuilder mergeCommitSha() {
        return $_field("mergeCommitSha");
    }

    /**
     * SHA of the merge request commit (set once merged).
     */
    public MergeRequestCgBuilder mergeCommitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeCommitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Error message due to a merge error.
     */
    public MergeRequestCgBuilder mergeError() {
        return $_field("mergeError");
    }

    /**
     * Error message due to a merge error.
     */
    public MergeRequestCgBuilder mergeError(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeError", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if a merge is currently occurring.
     */
    public MergeRequestCgBuilder mergeOngoing() {
        return $_field("mergeOngoing");
    }

    /**
     * Indicates if a merge is currently occurring.
     */
    public MergeRequestCgBuilder mergeOngoing(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeOngoing", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Diff versions of a merge request. Introduced in GitLab 16.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeRequestDiffs(Consumer<MergeRequestDiffConnectionCgBuilder> selection) {
        return $_field("mergeRequestDiffs", new MergeRequestDiffConnectionCgBuilder(), selection);
    }

    /**
     * Diff versions of a merge request. Introduced in GitLab 16.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeRequestDiffs(MergeRequestDiffConnectionCgBuilder selection) {
        return $_field("mergeRequestDiffs", selection);
    }

    /**
     * Diff versions of a merge request. Introduced in GitLab 16.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeRequestDiffs(Consumer<MergeRequestDiffConnectionCgBuilder> selection, Consumer<MergeRequestDiffsArgs> options) {
        return $_field("mergeRequestDiffs", new MergeRequestDiffConnectionCgBuilder(), selection, new MergeRequestDiffsArgs(), options);
    }

    /**
     * Diff versions of a merge request. Introduced in GitLab 16.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeRequestDiffs(MergeRequestDiffConnectionCgBuilder selection, Consumer<MergeRequestDiffsArgs> options) {
        return $_field("mergeRequestDiffs", selection, new MergeRequestDiffsArgs(), options);
    }

    /**
     * Status of the merge request. Deprecated in GitLab 14.0: Renamed.
     *
     * @deprecated Renamed. Use `MergeRequest.mergeStatusEnum` instead. Deprecated in GitLab 14.0.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeStatus() {
        return $_field("mergeStatus");
    }

    /**
     * Status of the merge request. Deprecated in GitLab 14.0: Renamed.
     *
     * @deprecated Renamed. Use `MergeRequest.mergeStatusEnum` instead. Deprecated in GitLab 14.0.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merge status of the merge request.
     */
    public MergeRequestCgBuilder mergeStatusEnum() {
        return $_field("mergeStatusEnum");
    }

    /**
     * Merge status of the merge request.
     */
    public MergeRequestCgBuilder mergeStatusEnum(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeStatusEnum", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the merge request in a merge train. Introduced in GitLab 17.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeTrainCar(Consumer<MergeTrainCarCgBuilder> selection) {
        return $_field("mergeTrainCar", new MergeTrainCarCgBuilder(), selection);
    }

    /**
     * Represents the merge request in a merge train. Introduced in GitLab 17.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeTrainCar(MergeTrainCarCgBuilder selection) {
        return $_field("mergeTrainCar", selection);
    }

    /**
     * Represents the merge request in a merge train. Introduced in GitLab 17.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeTrainCar(Consumer<MergeTrainCarCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainCar", new MergeTrainCarCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the merge request in a merge train. Introduced in GitLab 17.2: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeTrainCar(MergeTrainCarCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainCar", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Zero-based position of the merge request in the merge train. Returns `null` if the merge request is not in a merge train. Deprecated in GitLab 17.4: Use `index` on `MergeTrains::CarType` instead.
     *
     * @deprecated Use `index` on `MergeTrains::CarType` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeTrainIndex() {
        return $_field("mergeTrainIndex");
    }

    /**
     * Zero-based position of the merge request in the merge train. Returns `null` if the merge request is not in a merge train. Deprecated in GitLab 17.4: Use `index` on `MergeTrains::CarType` instead.
     *
     * @deprecated Use `index` on `MergeTrains::CarType` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeTrainIndex(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainIndex", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of merge requests in the merge train. Deprecated in GitLab 17.4: Use `count` from `cars` connection on `MergeTrains::TrainType` instead.
     *
     * @deprecated Use `count` from `cars` connection on `MergeTrains::TrainType` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeTrainsCount() {
        return $_field("mergeTrainsCount");
    }

    /**
     * Number of merge requests in the merge train. Deprecated in GitLab 17.4: Use `count` from `cars` connection on `MergeTrains::TrainType` instead.
     *
     * @deprecated Use `count` from `cars` connection on `MergeTrains::TrainType` instead. Deprecated in GitLab 17.4.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeTrainsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeTrainsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who merged the merge request or set it to auto-merge.
     */
    public MergeRequestCgBuilder mergeUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("mergeUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who merged the merge request or set it to auto-merge.
     */
    public MergeRequestCgBuilder mergeUser(UserCoreCgBuilder selection) {
        return $_field("mergeUser", selection);
    }

    /**
     * User who merged the merge request or set it to auto-merge.
     */
    public MergeRequestCgBuilder mergeUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who merged the merge request or set it to auto-merge.
     */
    public MergeRequestCgBuilder mergeUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge has been set to auto-merge. Deprecated in GitLab 17.11: Renamed.
     *
     * @deprecated Renamed. Use `MergeRequest.autoMergeEnabled` instead. Deprecated in GitLab 17.11.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeWhenPipelineSucceeds() {
        return $_field("mergeWhenPipelineSucceeds");
    }

    /**
     * Indicates if the merge has been set to auto-merge. Deprecated in GitLab 17.11: Renamed.
     *
     * @deprecated Renamed. Use `MergeRequest.autoMergeEnabled` instead. Deprecated in GitLab 17.11.
     */
    @Deprecated
    public MergeRequestCgBuilder mergeWhenPipelineSucceeds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeWhenPipelineSucceeds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of all mergeability checks of the merge request. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeabilityChecks(Consumer<MergeRequestMergeabilityCheckCgBuilder> selection) {
        return $_field("mergeabilityChecks", new MergeRequestMergeabilityCheckCgBuilder(), selection);
    }

    /**
     * Status of all mergeability checks of the merge request. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeabilityChecks(MergeRequestMergeabilityCheckCgBuilder selection) {
        return $_field("mergeabilityChecks", selection);
    }

    /**
     * Status of all mergeability checks of the merge request. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeabilityChecks(Consumer<MergeRequestMergeabilityCheckCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeabilityChecks", new MergeRequestMergeabilityCheckCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of all mergeability checks of the merge request. Introduced in GitLab 16.5: Status: Experiment.
     */
    public MergeRequestCgBuilder mergeabilityChecks(MergeRequestMergeabilityCheckCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeabilityChecks", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request is mergeable.
     */
    public MergeRequestCgBuilder mergeable() {
        return $_field("mergeable");
    }

    /**
     * Indicates if the merge request is mergeable.
     */
    public MergeRequestCgBuilder mergeable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if all discussions in the merge request have been resolved, allowing the merge request to be merged.
     */
    public MergeRequestCgBuilder mergeableDiscussionsState() {
        return $_field("mergeableDiscussionsState");
    }

    /**
     * Indicates if all discussions in the merge request have been resolved, allowing the merge request to be merged.
     */
    public MergeRequestCgBuilder mergeableDiscussionsState(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeableDiscussionsState", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the merge request was merged, null if not merged.
     */
    public MergeRequestCgBuilder mergedAt() {
        return $_field("mergedAt");
    }

    /**
     * Timestamp of when the merge request was merged, null if not merged.
     */
    public MergeRequestCgBuilder mergedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the merge request.
     */
    public MergeRequestCgBuilder milestone(Consumer<MilestoneCgBuilder> selection) {
        return $_field("milestone", new MilestoneCgBuilder(), selection);
    }

    /**
     * Milestone of the merge request.
     */
    public MergeRequestCgBuilder milestone(MilestoneCgBuilder selection) {
        return $_field("milestone", selection);
    }

    /**
     * Milestone of the merge request.
     */
    public MergeRequestCgBuilder milestone(Consumer<MilestoneCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", new MilestoneCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Milestone of the merge request.
     */
    public MergeRequestCgBuilder milestone(MilestoneCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestone", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public MergeRequestCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public MergeRequestCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public MergeRequestCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection);
    }

    /**
     * All notes on this noteable.
     */
    public MergeRequestCgBuilder notes(NoteConnectionCgBuilder selection) {
        return $_field("notes", selection);
    }

    /**
     * All notes on this noteable.
     */
    public MergeRequestCgBuilder notes(Consumer<NoteConnectionCgBuilder> selection, Consumer<NotesArgs> options) {
        return $_field("notes", new NoteConnectionCgBuilder(), selection, new NotesArgs(), options);
    }

    /**
     * All notes on this noteable.
     */
    public MergeRequestCgBuilder notes(NoteConnectionCgBuilder selection, Consumer<NotesArgs> options) {
        return $_field("notes", selection, new NotesArgs(), options);
    }

    /**
     * Participants in the merge request. This includes the author, assignees, reviewers, and users mentioned in notes.
     */
    public MergeRequestCgBuilder participants(Consumer<MergeRequestParticipantConnectionCgBuilder> selection) {
        return $_field("participants", new MergeRequestParticipantConnectionCgBuilder(), selection);
    }

    /**
     * Participants in the merge request. This includes the author, assignees, reviewers, and users mentioned in notes.
     */
    public MergeRequestCgBuilder participants(MergeRequestParticipantConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * Participants in the merge request. This includes the author, assignees, reviewers, and users mentioned in notes.
     */
    public MergeRequestCgBuilder participants(Consumer<MergeRequestParticipantConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new MergeRequestParticipantConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * Participants in the merge request. This includes the author, assignees, reviewers, and users mentioned in notes.
     */
    public MergeRequestCgBuilder participants(MergeRequestParticipantConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * Pipeline creation requests for the merge request.
     */
    public MergeRequestCgBuilder pipelineCreationRequests(Consumer<CiPipelineCreationRequestCgBuilder> selection) {
        return $_field("pipelineCreationRequests", new CiPipelineCreationRequestCgBuilder(), selection);
    }

    /**
     * Pipeline creation requests for the merge request.
     */
    public MergeRequestCgBuilder pipelineCreationRequests(CiPipelineCreationRequestCgBuilder selection) {
        return $_field("pipelineCreationRequests", selection);
    }

    /**
     * Pipeline creation requests for the merge request.
     */
    public MergeRequestCgBuilder pipelineCreationRequests(Consumer<CiPipelineCreationRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineCreationRequests", new CiPipelineCreationRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipeline creation requests for the merge request.
     */
    public MergeRequestCgBuilder pipelineCreationRequests(CiPipelineCreationRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineCreationRequests", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Pipelines for the merge request. Note: for performance reasons, no more than the most recent 500 pipelines will be returned.
     */
    public MergeRequestCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection);
    }

    /**
     * Pipelines for the merge request. Note: for performance reasons, no more than the most recent 500 pipelines will be returned.
     */
    public MergeRequestCgBuilder pipelines(PipelineConnectionCgBuilder selection) {
        return $_field("pipelines", selection);
    }

    /**
     * Pipelines for the merge request. Note: for performance reasons, no more than the most recent 500 pipelines will be returned.
     */
    public MergeRequestCgBuilder pipelines(Consumer<PipelineConnectionCgBuilder> selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", new PipelineConnectionCgBuilder(), selection, new PipelinesArgs(), options);
    }

    /**
     * Pipelines for the merge request. Note: for performance reasons, no more than the most recent 500 pipelines will be returned.
     */
    public MergeRequestCgBuilder pipelines(PipelineConnectionCgBuilder selection, Consumer<PipelinesArgs> options) {
        return $_field("pipelines", selection, new PipelinesArgs(), options);
    }

    /**
     * Approval settings that are overridden by the policies for the merge request.
     */
    public MergeRequestCgBuilder policiesOverridingApprovalSettings(Consumer<PolicyApprovalSettingsOverrideCgBuilder> selection) {
        return $_field("policiesOverridingApprovalSettings", new PolicyApprovalSettingsOverrideCgBuilder(), selection);
    }

    /**
     * Approval settings that are overridden by the policies for the merge request.
     */
    public MergeRequestCgBuilder policiesOverridingApprovalSettings(PolicyApprovalSettingsOverrideCgBuilder selection) {
        return $_field("policiesOverridingApprovalSettings", selection);
    }

    /**
     * Approval settings that are overridden by the policies for the merge request.
     */
    public MergeRequestCgBuilder policiesOverridingApprovalSettings(Consumer<PolicyApprovalSettingsOverrideCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policiesOverridingApprovalSettings", new PolicyApprovalSettingsOverrideCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Approval settings that are overridden by the policies for the merge request.
     */
    public MergeRequestCgBuilder policiesOverridingApprovalSettings(PolicyApprovalSettingsOverrideCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policiesOverridingApprovalSettings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of bypass settings for security policies. Introduced in GitLab 18.5: Status: Experiment.
     */
    public MergeRequestCgBuilder policyBypassStatuses(Consumer<PolicyBypassStatusCgBuilder> selection) {
        return $_field("policyBypassStatuses", new PolicyBypassStatusCgBuilder(), selection);
    }

    /**
     * List of bypass settings for security policies. Introduced in GitLab 18.5: Status: Experiment.
     */
    public MergeRequestCgBuilder policyBypassStatuses(PolicyBypassStatusCgBuilder selection) {
        return $_field("policyBypassStatuses", selection);
    }

    /**
     * List of bypass settings for security policies. Introduced in GitLab 18.5: Status: Experiment.
     */
    public MergeRequestCgBuilder policyBypassStatuses(Consumer<PolicyBypassStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBypassStatuses", new PolicyBypassStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of bypass settings for security policies. Introduced in GitLab 18.5: Status: Experiment.
     */
    public MergeRequestCgBuilder policyBypassStatuses(PolicyBypassStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyBypassStatuses", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy violations reported on the merge request.
     */
    public MergeRequestCgBuilder policyViolations(Consumer<PolicyViolationDetailsCgBuilder> selection) {
        return $_field("policyViolations", new PolicyViolationDetailsCgBuilder(), selection);
    }

    /**
     * Policy violations reported on the merge request.
     */
    public MergeRequestCgBuilder policyViolations(PolicyViolationDetailsCgBuilder selection) {
        return $_field("policyViolations", selection);
    }

    /**
     * Policy violations reported on the merge request.
     */
    public MergeRequestCgBuilder policyViolations(Consumer<PolicyViolationDetailsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyViolations", new PolicyViolationDetailsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Policy violations reported on the merge request.
     */
    public MergeRequestCgBuilder policyViolations(PolicyViolationDetailsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("policyViolations", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the merge request was prepared.
     */
    public MergeRequestCgBuilder preparedAt() {
        return $_field("preparedAt");
    }

    /**
     * Timestamp of when the merge request was prepared.
     */
    public MergeRequestCgBuilder preparedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("preparedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alias for target_project.
     */
    public MergeRequestCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Alias for target_project.
     */
    public MergeRequestCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Alias for target_project.
     */
    public MergeRequestCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Alias for target_project.
     */
    public MergeRequestCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the merge request project.
     */
    public MergeRequestCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the merge request project.
     */
    public MergeRequestCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rebase commit SHA of the merge request.
     */
    public MergeRequestCgBuilder rebaseCommitSha() {
        return $_field("rebaseCommitSha");
    }

    /**
     * Rebase commit SHA of the merge request.
     */
    public MergeRequestCgBuilder rebaseCommitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rebaseCommitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if there is a rebase currently in progress for the merge request.
     */
    public MergeRequestCgBuilder rebaseInProgress() {
        return $_field("rebaseInProgress");
    }

    /**
     * Indicates if there is a rebase currently in progress for the merge request.
     */
    public MergeRequestCgBuilder rebaseInProgress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rebaseInProgress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal reference of the merge request. Returned in shortened format by default.
     */
    public MergeRequestCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Internal reference of the merge request. Returned in shortened format by default.
     */
    public MergeRequestCgBuilder reference(Consumer<ReferenceArgs> options) {
        return $_field("reference", new ReferenceArgs(), options);
    }

    /**
     * Number of user discussions that are resolvable in the merge request.
     */
    public MergeRequestCgBuilder resolvableDiscussionsCount() {
        return $_field("resolvableDiscussionsCount");
    }

    /**
     * Number of user discussions that are resolvable in the merge request.
     */
    public MergeRequestCgBuilder resolvableDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvableDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions that are resolved in the merge request.
     */
    public MergeRequestCgBuilder resolvedDiscussionsCount() {
        return $_field("resolvedDiscussionsCount");
    }

    /**
     * Number of user discussions that are resolved in the merge request.
     */
    public MergeRequestCgBuilder resolvedDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolvedDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label events of the merge request.
     */
    public MergeRequestCgBuilder resourceLabelEvents(Consumer<MergeRequestResourceLabelEventConnectionCgBuilder> selection) {
        return $_field("resourceLabelEvents", new MergeRequestResourceLabelEventConnectionCgBuilder(), selection);
    }

    /**
     * Label events of the merge request.
     */
    public MergeRequestCgBuilder resourceLabelEvents(MergeRequestResourceLabelEventConnectionCgBuilder selection) {
        return $_field("resourceLabelEvents", selection);
    }

    /**
     * Label events of the merge request.
     */
    public MergeRequestCgBuilder resourceLabelEvents(Consumer<MergeRequestResourceLabelEventConnectionCgBuilder> selection, Consumer<ResourceLabelEventsArgs> options) {
        return $_field("resourceLabelEvents", new MergeRequestResourceLabelEventConnectionCgBuilder(), selection, new ResourceLabelEventsArgs(), options);
    }

    /**
     * Label events of the merge request.
     */
    public MergeRequestCgBuilder resourceLabelEvents(MergeRequestResourceLabelEventConnectionCgBuilder selection, Consumer<ResourceLabelEventsArgs> options) {
        return $_field("resourceLabelEvents", selection, new ResourceLabelEventsArgs(), options);
    }

    /**
     * Indicates if merge request was retargeted.
     */
    public MergeRequestCgBuilder retargeted() {
        return $_field("retargeted");
    }

    /**
     * Indicates if merge request was retargeted.
     */
    public MergeRequestCgBuilder retargeted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("retargeted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Users from whom a review has been requested.
     */
    public MergeRequestCgBuilder reviewers(Consumer<MergeRequestReviewerConnectionCgBuilder> selection) {
        return $_field("reviewers", new MergeRequestReviewerConnectionCgBuilder(), selection);
    }

    /**
     * Users from whom a review has been requested.
     */
    public MergeRequestCgBuilder reviewers(MergeRequestReviewerConnectionCgBuilder selection) {
        return $_field("reviewers", selection);
    }

    /**
     * Users from whom a review has been requested.
     */
    public MergeRequestCgBuilder reviewers(Consumer<MergeRequestReviewerConnectionCgBuilder> selection, Consumer<ReviewersArgs> options) {
        return $_field("reviewers", new MergeRequestReviewerConnectionCgBuilder(), selection, new ReviewersArgs(), options);
    }

    /**
     * Users from whom a review has been requested.
     */
    public MergeRequestCgBuilder reviewers(MergeRequestReviewerConnectionCgBuilder selection, Consumer<ReviewersArgs> options) {
        return $_field("reviewers", selection, new ReviewersArgs(), options);
    }

    /**
     * Risk assessment for the merge request. Ultimate only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder riskAssessment(Consumer<MergeRequestRiskAssessmentCgBuilder> selection) {
        return $_field("riskAssessment", new MergeRequestRiskAssessmentCgBuilder(), selection);
    }

    /**
     * Risk assessment for the merge request. Ultimate only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder riskAssessment(MergeRequestRiskAssessmentCgBuilder selection) {
        return $_field("riskAssessment", selection);
    }

    /**
     * Risk assessment for the merge request. Ultimate only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder riskAssessment(Consumer<MergeRequestRiskAssessmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("riskAssessment", new MergeRequestRiskAssessmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Risk assessment for the merge request. Ultimate only. Introduced in GitLab 19.4: Status: Experiment.
     */
    public MergeRequestCgBuilder riskAssessment(MergeRequestRiskAssessmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("riskAssessment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request is created by @GitLab-Security-Bot. Deprecated in GitLab 16.11: Security Auto Fix experiment feature was removed. It was always hidden behind `security_auto_fix` feature flag.
     *
     * @deprecated Security Auto Fix experiment feature was removed. It was always hidden behind `security_auto_fix` feature flag. Deprecated in GitLab 16.11.
     */
    @Deprecated
    public MergeRequestCgBuilder securityAutoFix() {
        return $_field("securityAutoFix");
    }

    /**
     * Indicates if the merge request is created by @GitLab-Security-Bot. Deprecated in GitLab 16.11: Security Auto Fix experiment feature was removed. It was always hidden behind `security_auto_fix` feature flag.
     *
     * @deprecated Security Auto Fix experiment feature was removed. It was always hidden behind `security_auto_fix` feature flag. Deprecated in GitLab 16.11.
     */
    @Deprecated
    public MergeRequestCgBuilder securityAutoFix(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityAutoFix", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the target branch security reports are out of date.
     */
    public MergeRequestCgBuilder securityReportsUpToDateOnTargetBranch() {
        return $_field("securityReportsUpToDateOnTargetBranch");
    }

    /**
     * Indicates if the target branch security reports are out of date.
     */
    public MergeRequestCgBuilder securityReportsUpToDateOnTargetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("securityReportsUpToDateOnTargetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request will be rebased.
     */
    public MergeRequestCgBuilder shouldBeRebased() {
        return $_field("shouldBeRebased");
    }

    /**
     * Indicates if the merge request will be rebased.
     */
    public MergeRequestCgBuilder shouldBeRebased(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shouldBeRebased", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the source branch of the merge request will be deleted after merge.
     */
    public MergeRequestCgBuilder shouldRemoveSourceBranch() {
        return $_field("shouldRemoveSourceBranch");
    }

    /**
     * Indicates if the source branch of the merge request will be deleted after merge.
     */
    public MergeRequestCgBuilder shouldRemoveSourceBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shouldRemoveSourceBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source branch of the merge request.
     */
    public MergeRequestCgBuilder sourceBranch() {
        return $_field("sourceBranch");
    }

    /**
     * Source branch of the merge request.
     */
    public MergeRequestCgBuilder sourceBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the source branch of the merge request exists.
     */
    public MergeRequestCgBuilder sourceBranchExists() {
        return $_field("sourceBranchExists");
    }

    /**
     * Indicates if the source branch of the merge request exists.
     */
    public MergeRequestCgBuilder sourceBranchExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceBranchExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the source branch is protected.
     */
    public MergeRequestCgBuilder sourceBranchProtected() {
        return $_field("sourceBranchProtected");
    }

    /**
     * Indicates if the source branch is protected.
     */
    public MergeRequestCgBuilder sourceBranchProtected(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceBranchProtected", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source project of the merge request.
     */
    public MergeRequestCgBuilder sourceProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("sourceProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Source project of the merge request.
     */
    public MergeRequestCgBuilder sourceProject(ProjectCgBuilder selection) {
        return $_field("sourceProject", selection);
    }

    /**
     * Source project of the merge request.
     */
    public MergeRequestCgBuilder sourceProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source project of the merge request.
     */
    public MergeRequestCgBuilder sourceProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the merge request source project.
     */
    public MergeRequestCgBuilder sourceProjectId() {
        return $_field("sourceProjectId");
    }

    /**
     * ID of the merge request source project.
     */
    public MergeRequestCgBuilder sourceProjectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceProjectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request is set to be squashed when merged. [Project settings](https://docs.gitlab.com/user/project/merge_requests/squash_and_merge/#configure-squash-options-for-a-project) may override this value. Use `squash_on_merge` instead to take project squash options into account.
     */
    public MergeRequestCgBuilder squash() {
        return $_field("squash");
    }

    /**
     * Indicates if the merge request is set to be squashed when merged. [Project settings](https://docs.gitlab.com/user/project/merge_requests/squash_and_merge/#configure-squash-options-for-a-project) may override this value. Use `squash_on_merge` instead to take project squash options into account.
     */
    public MergeRequestCgBuilder squash(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squash", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request will be squashed when merged.
     */
    public MergeRequestCgBuilder squashOnMerge() {
        return $_field("squashOnMerge");
    }

    /**
     * Indicates if the merge request will be squashed when merged.
     */
    public MergeRequestCgBuilder squashOnMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashOnMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if `squashReadOnly` is enabled.
     */
    public MergeRequestCgBuilder squashReadOnly() {
        return $_field("squashReadOnly");
    }

    /**
     * Indicates if `squashReadOnly` is enabled.
     */
    public MergeRequestCgBuilder squashReadOnly(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("squashReadOnly", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Other open merge requests in the same stack as this merge request, ordered from the top of the stack to the bottom. Returns null if this merge request is not part of a stack, or if the stack contains more than 20 merge requests.
     */
    public MergeRequestCgBuilder stack(Consumer<MergeRequestCgBuilder> selection) {
        return $_field("stack", new MergeRequestCgBuilder(), selection);
    }

    /**
     * Other open merge requests in the same stack as this merge request, ordered from the top of the stack to the bottom. Returns null if this merge request is not part of a stack, or if the stack contains more than 20 merge requests.
     */
    public MergeRequestCgBuilder stack(MergeRequestCgBuilder selection) {
        return $_field("stack", selection);
    }

    /**
     * Other open merge requests in the same stack as this merge request, ordered from the top of the stack to the bottom. Returns null if this merge request is not part of a stack, or if the stack contains more than 20 merge requests.
     */
    public MergeRequestCgBuilder stack(Consumer<MergeRequestCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stack", new MergeRequestCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Other open merge requests in the same stack as this merge request, ordered from the top of the stack to the bottom. Returns null if this merge request is not part of a stack, or if the stack contains more than 20 merge requests.
     */
    public MergeRequestCgBuilder stack(MergeRequestCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stack", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the merge request.
     */
    public MergeRequestCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the merge request.
     */
    public MergeRequestCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the currently logged in user is subscribed to the merge request.
     */
    public MergeRequestCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Indicates if the currently logged in user is subscribed to the merge request.
     */
    public MergeRequestCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested reviewers for merge request.
     */
    public MergeRequestCgBuilder suggestedReviewers(Consumer<SuggestedReviewersTypeCgBuilder> selection) {
        return $_field("suggestedReviewers", new SuggestedReviewersTypeCgBuilder(), selection);
    }

    /**
     * Suggested reviewers for merge request.
     */
    public MergeRequestCgBuilder suggestedReviewers(SuggestedReviewersTypeCgBuilder selection) {
        return $_field("suggestedReviewers", selection);
    }

    /**
     * Suggested reviewers for merge request.
     */
    public MergeRequestCgBuilder suggestedReviewers(Consumer<SuggestedReviewersTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestedReviewers", new SuggestedReviewersTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Suggested reviewers for merge request.
     */
    public MergeRequestCgBuilder suggestedReviewers(SuggestedReviewersTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("suggestedReviewers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the merge request supports locked labels.
     */
    public MergeRequestCgBuilder supportsLockOnMerge() {
        return $_field("supportsLockOnMerge");
    }

    /**
     * Indicates if the merge request supports locked labels.
     */
    public MergeRequestCgBuilder supportsLockOnMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("supportsLockOnMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target branch of the merge request.
     */
    public MergeRequestCgBuilder targetBranch() {
        return $_field("targetBranch");
    }

    /**
     * Target branch of the merge request.
     */
    public MergeRequestCgBuilder targetBranch(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranch", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates if the target branch of the merge request exists.
     */
    public MergeRequestCgBuilder targetBranchExists() {
        return $_field("targetBranchExists");
    }

    /**
     * Indicates if the target branch of the merge request exists.
     */
    public MergeRequestCgBuilder targetBranchExists(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranchExists", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Path to the target branch of the merge request.
     */
    public MergeRequestCgBuilder targetBranchPath() {
        return $_field("targetBranchPath");
    }

    /**
     * Path to the target branch of the merge request.
     */
    public MergeRequestCgBuilder targetBranchPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetBranchPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target project of the merge request.
     */
    public MergeRequestCgBuilder targetProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("targetProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Target project of the merge request.
     */
    public MergeRequestCgBuilder targetProject(ProjectCgBuilder selection) {
        return $_field("targetProject", selection);
    }

    /**
     * Target project of the merge request.
     */
    public MergeRequestCgBuilder targetProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Target project of the merge request.
     */
    public MergeRequestCgBuilder targetProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the merge request target project.
     */
    public MergeRequestCgBuilder targetProjectId() {
        return $_field("targetProjectId");
    }

    /**
     * ID of the merge request target project.
     */
    public MergeRequestCgBuilder targetProjectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("targetProjectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Completion status of tasks
     */
    public MergeRequestCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection);
    }

    /**
     * Completion status of tasks
     */
    public MergeRequestCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection) {
        return $_field("taskCompletionStatus", selection);
    }

    /**
     * Completion status of tasks
     */
    public MergeRequestCgBuilder taskCompletionStatus(Consumer<TaskCompletionStatusCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", new TaskCompletionStatusCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Completion status of tasks
     */
    public MergeRequestCgBuilder taskCompletionStatus(TaskCompletionStatusCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("taskCompletionStatus", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time estimate of the merge request.
     */
    public MergeRequestCgBuilder timeEstimate() {
        return $_field("timeEstimate");
    }

    /**
     * Time estimate of the merge request.
     */
    public MergeRequestCgBuilder timeEstimate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeEstimate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timelogs on the merge request.
     */
    public MergeRequestCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection);
    }

    /**
     * Timelogs on the merge request.
     */
    public MergeRequestCgBuilder timelogs(TimelogConnectionCgBuilder selection) {
        return $_field("timelogs", selection);
    }

    /**
     * Timelogs on the merge request.
     */
    public MergeRequestCgBuilder timelogs(Consumer<TimelogConnectionCgBuilder> selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", new TimelogConnectionCgBuilder(), selection, new TimelogsArgs(), options);
    }

    /**
     * Timelogs on the merge request.
     */
    public MergeRequestCgBuilder timelogs(TimelogConnectionCgBuilder selection, Consumer<TimelogsArgs> options) {
        return $_field("timelogs", selection, new TimelogsArgs(), options);
    }

    /**
     * Title of the merge request.
     */
    public MergeRequestCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the merge request.
     */
    public MergeRequestCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public MergeRequestCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public MergeRequestCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total time (in seconds) reported as spent on the merge request.
     */
    public MergeRequestCgBuilder totalTimeSpent() {
        return $_field("totalTimeSpent");
    }

    /**
     * Total time (in seconds) reported as spent on the merge request.
     */
    public MergeRequestCgBuilder totalTimeSpent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalTimeSpent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the merge request was last updated.
     */
    public MergeRequestCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the merge request was last updated.
     */
    public MergeRequestCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of upvotes for the merge request.
     */
    public MergeRequestCgBuilder upvotes() {
        return $_field("upvotes");
    }

    /**
     * Number of upvotes for the merge request.
     */
    public MergeRequestCgBuilder upvotes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upvotes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions in the merge request.
     */
    public MergeRequestCgBuilder userDiscussionsCount() {
        return $_field("userDiscussionsCount");
    }

    /**
     * Number of user discussions in the merge request.
     */
    public MergeRequestCgBuilder userDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User notes count of the merge request.
     */
    public MergeRequestCgBuilder userNotesCount() {
        return $_field("userNotesCount");
    }

    /**
     * User notes count of the merge request.
     */
    public MergeRequestCgBuilder userNotesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userNotesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestCgBuilder userPermissions(Consumer<MergeRequestPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new MergeRequestPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestCgBuilder userPermissions(MergeRequestPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestCgBuilder userPermissions(Consumer<MergeRequestPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new MergeRequestPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestCgBuilder userPermissions(MergeRequestPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the merge request.
     */
    public MergeRequestCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the merge request.
     */
    public MergeRequestCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the merge request.
     */
    public MergeRequestCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the merge request.
     */
    public MergeRequestCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relations between this merge request and work items (closing or mentioned).
     */
    public MergeRequestCgBuilder workItemRelations(Consumer<MergeRequestWorkItemRelationConnectionCgBuilder> selection) {
        return $_field("workItemRelations", new MergeRequestWorkItemRelationConnectionCgBuilder(), selection);
    }

    /**
     * Relations between this merge request and work items (closing or mentioned).
     */
    public MergeRequestCgBuilder workItemRelations(MergeRequestWorkItemRelationConnectionCgBuilder selection) {
        return $_field("workItemRelations", selection);
    }

    /**
     * Relations between this merge request and work items (closing or mentioned).
     */
    public MergeRequestCgBuilder workItemRelations(Consumer<MergeRequestWorkItemRelationConnectionCgBuilder> selection, Consumer<WorkItemRelationsArgs> options) {
        return $_field("workItemRelations", new MergeRequestWorkItemRelationConnectionCgBuilder(), selection, new WorkItemRelationsArgs(), options);
    }

    /**
     * Relations between this merge request and work items (closing or mentioned).
     */
    public MergeRequestCgBuilder workItemRelations(MergeRequestWorkItemRelationConnectionCgBuilder selection, Consumer<WorkItemRelationsArgs> options) {
        return $_field("workItemRelations", selection, new WorkItemRelationsArgs(), options);
    }

    /**
     * Arguments of <code>aiSuggestedReviewers</code>. The required ones are always parameters of the method.
     */
    public static class AiSuggestedReviewersArgs extends CgFieldBuilder<AiSuggestedReviewersArgs> {

        public AiSuggestedReviewersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiSuggestedReviewersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AiSuggestedReviewersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiSuggestedReviewersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AiSuggestedReviewersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiSuggestedReviewersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AiSuggestedReviewersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiSuggestedReviewersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AiSuggestedReviewersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>approvedBy</code>. The required ones are always parameters of the method.
     */
    public static class ApprovedByArgs extends CgFieldBuilder<ApprovedByArgs> {

        public ApprovedByArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovedByArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApprovedByArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovedByArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApprovedByArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovedByArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApprovedByArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovedByArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApprovedByArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>awardEmoji</code>. The required ones are always parameters of the method.
     */
    public static class AwardEmojiArgs extends CgFieldBuilder<AwardEmojiArgs> {

        public AwardEmojiArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AwardEmojiArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AwardEmojiArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AwardEmojiArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AwardEmojiArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>changeRequesters</code>. The required ones are always parameters of the method.
     */
    public static class ChangeRequestersArgs extends CgFieldBuilder<ChangeRequestersArgs> {

        public ChangeRequestersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChangeRequestersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ChangeRequestersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChangeRequestersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ChangeRequestersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChangeRequestersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ChangeRequestersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChangeRequestersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ChangeRequestersArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>commits</code>. The required ones are always parameters of the method.
     */
    public static class CommitsArgs extends CgFieldBuilder<CommitsArgs> {

        public CommitsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommitsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommitsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommitsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommitsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>commitsWithoutMergeCommits</code>. The required ones are always parameters of the method.
     */
    public static class CommitsWithoutMergeCommitsArgs extends CgFieldBuilder<CommitsWithoutMergeCommitsArgs> {

        public CommitsWithoutMergeCommitsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsWithoutMergeCommitsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommitsWithoutMergeCommitsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommitsWithoutMergeCommitsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommitsWithoutMergeCommitsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsWithoutMergeCommitsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommitsWithoutMergeCommitsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommitsWithoutMergeCommitsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommitsWithoutMergeCommitsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>committers</code>. The required ones are always parameters of the method.
     */
    public static class CommittersArgs extends CgFieldBuilder<CommittersArgs> {

        public CommittersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommittersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CommittersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommittersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CommittersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommittersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CommittersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommittersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CommittersArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>diffStats</code>. The required ones are always parameters of the method.
     */
    public static class DiffStatsArgs extends CgFieldBuilder<DiffStatsArgs> {

        public DiffStatsArgs $_addAllArgs() {
            $_arg("path");
            return this;
        }

        /**
         * Specific file path.
         */
        public DiffStatsArgs path() {
            return $_arg("path");
        }

        /**
         * Specific file path.
         */
        public DiffStatsArgs path(Consumer<CgArgBuilder> options) {
            return $_arg("path", options);
        }
    }

    /**
     * Arguments of <code>diffs</code>. The required ones are always parameters of the method.
     */
    public static class DiffsArgs extends CgFieldBuilder<DiffsArgs> {

        public DiffsArgs $_addAllArgs() {
            $_arg("expanded");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Return full patch text even for files that would otherwise be collapsed for size.
         */
        public DiffsArgs expanded() {
            return $_arg("expanded");
        }

        /**
         * Return full patch text even for files that would otherwise be collapsed for size.
         */
        public DiffsArgs expanded(Consumer<CgArgBuilder> options) {
            return $_arg("expanded", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiffsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiffsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiffsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiffsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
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
     * Arguments of <code>discussionsWithActivity</code>. The required ones are always parameters of the method.
     */
    public static class DiscussionsWithActivityArgs extends CgFieldBuilder<DiscussionsWithActivityArgs> {

        public DiscussionsWithActivityArgs $_addAllArgs() {
            $_arg("filter");
            $_arg("sort");
            $_arg("after");
            $_arg("first");
            return this;
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public DiscussionsWithActivityArgs filter() {
            return $_arg("filter");
        }

        /**
         * Type of notes collection: ALL_NOTES, ONLY_COMMENTS, ONLY_ACTIVITY.
         */
        public DiscussionsWithActivityArgs filter(Consumer<CgArgBuilder> options) {
            return $_arg("filter", options);
        }

        /**
         * Sort order for the discussions.
         */
        public DiscussionsWithActivityArgs sort() {
            return $_arg("sort");
        }

        /**
         * Sort order for the discussions.
         */
        public DiscussionsWithActivityArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsWithActivityArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DiscussionsWithActivityArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsWithActivityArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DiscussionsWithActivityArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }
    }

    /**
     * Arguments of <code>duoWorkflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowLinksArgs extends CgFieldBuilder<DuoWorkflowLinksArgs> {

        public DuoWorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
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

    /**
     * Arguments of <code>findingReportsComparer</code>. The required ones are always parameters of the method.
     */
    public static class FindingReportsComparerArgs extends CgFieldBuilder<FindingReportsComparerArgs> {

        public FindingReportsComparerArgs $_addAllArgs() {
            $_arg("reportType");
            $_arg("scanMode");
            return this;
        }

        /**
         * Filter vulnerability findings by report type.
         */
        public FindingReportsComparerArgs reportType() {
            return $_arg("reportType");
        }

        /**
         * Filter vulnerability findings by report type.
         */
        public FindingReportsComparerArgs reportType(Consumer<CgArgBuilder> options) {
            return $_arg("reportType", options);
        }

        /**
         * Filter results by scan mode.
         */
        public FindingReportsComparerArgs scanMode() {
            return $_arg("scanMode");
        }

        /**
         * Filter results by scan mode.
         */
        public FindingReportsComparerArgs scanMode(Consumer<CgArgBuilder> options) {
            return $_arg("scanMode", options);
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
            $_arg("types");
            return this;
        }

        /**
         * Filter by link types. Returns all types if not specified.
         */
        public LinkedWorkItemsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter by link types. Returns all types if not specified.
         */
        public LinkedWorkItemsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }
    }

    /**
     * Arguments of <code>mergeRequestDiffs</code>. The required ones are always parameters of the method.
     */
    public static class MergeRequestDiffsArgs extends CgFieldBuilder<MergeRequestDiffsArgs> {

        public MergeRequestDiffsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestDiffsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public MergeRequestDiffsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestDiffsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public MergeRequestDiffsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestDiffsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public MergeRequestDiffsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestDiffsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public MergeRequestDiffsArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>pipelines</code>. The required ones are always parameters of the method.
     */
    public static class PipelinesArgs extends CgFieldBuilder<PipelinesArgs> {

        public PipelinesArgs $_addAllArgs() {
            $_arg("status");
            $_arg("scope");
            $_arg("ref");
            $_arg("refType");
            $_arg("sha");
            $_arg("source");
            $_arg("ids");
            $_arg("updatedAfter");
            $_arg("updatedBefore");
            $_arg("username");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status() {
            return $_arg("status");
        }

        /**
         * Filter pipelines by their status.
         */
        public PipelinesArgs status(Consumer<CgArgBuilder> options) {
            return $_arg("status", options);
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope() {
            return $_arg("scope");
        }

        /**
         * Filter pipelines by scope.
         */
        public PipelinesArgs scope(Consumer<CgArgBuilder> options) {
            return $_arg("scope", options);
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref() {
            return $_arg("ref");
        }

        /**
         * Filter pipelines by the ref they are run for.
         */
        public PipelinesArgs ref(Consumer<CgArgBuilder> options) {
            return $_arg("ref", options);
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType() {
            return $_arg("refType");
        }

        /**
         * Type of ref.
         */
        public PipelinesArgs refType(Consumer<CgArgBuilder> options) {
            return $_arg("refType", options);
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha() {
            return $_arg("sha");
        }

        /**
         * Filter pipelines by the sha of the commit they are run for.
         */
        public PipelinesArgs sha(Consumer<CgArgBuilder> options) {
            return $_arg("sha", options);
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source() {
            return $_arg("source");
        }

        /**
         * Filter pipelines by their source.
         */
        public PipelinesArgs source(Consumer<CgArgBuilder> options) {
            return $_arg("source", options);
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids() {
            return $_arg("ids");
        }

        /**
         * Filter pipelines by their Global IDs. Maximum 20 IDs per request.
         */
        public PipelinesArgs ids(Consumer<CgArgBuilder> options) {
            return $_arg("ids", options);
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter() {
            return $_arg("updatedAfter");
        }

        /**
         * Pipelines updated after the date.
         */
        public PipelinesArgs updatedAfter(Consumer<CgArgBuilder> options) {
            return $_arg("updatedAfter", options);
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore() {
            return $_arg("updatedBefore");
        }

        /**
         * Pipelines updated before the date.
         */
        public PipelinesArgs updatedBefore(Consumer<CgArgBuilder> options) {
            return $_arg("updatedBefore", options);
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username() {
            return $_arg("username");
        }

        /**
         * Filter pipelines by the user that triggered the pipeline.
         */
        public PipelinesArgs username(Consumer<CgArgBuilder> options) {
            return $_arg("username", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelinesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelinesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelinesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelinesArgs last(Consumer<CgArgBuilder> options) {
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
     * Arguments of <code>resourceLabelEvents</code>. The required ones are always parameters of the method.
     */
    public static class ResourceLabelEventsArgs extends CgFieldBuilder<ResourceLabelEventsArgs> {

        public ResourceLabelEventsArgs $_addAllArgs() {
            $_arg("labelId");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Global ID of the label to filter the label events.
         */
        public ResourceLabelEventsArgs labelId() {
            return $_arg("labelId");
        }

        /**
         * Global ID of the label to filter the label events.
         */
        public ResourceLabelEventsArgs labelId(Consumer<CgArgBuilder> options) {
            return $_arg("labelId", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ResourceLabelEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ResourceLabelEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ResourceLabelEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ResourceLabelEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ResourceLabelEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ResourceLabelEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ResourceLabelEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ResourceLabelEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>reviewers</code>. The required ones are always parameters of the method.
     */
    public static class ReviewersArgs extends CgFieldBuilder<ReviewersArgs> {

        public ReviewersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReviewersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ReviewersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReviewersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ReviewersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReviewersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ReviewersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReviewersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ReviewersArgs last(Consumer<CgArgBuilder> options) {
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

    /**
     * Arguments of <code>workItemRelations</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemRelationsArgs extends CgFieldBuilder<WorkItemRelationsArgs> {

        public WorkItemRelationsArgs $_addAllArgs() {
            $_arg("types");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter by link types. Returns all types if not specified.
         */
        public WorkItemRelationsArgs types() {
            return $_arg("types");
        }

        /**
         * Filter by link types. Returns all types if not specified.
         */
        public WorkItemRelationsArgs types(Consumer<CgArgBuilder> options) {
            return $_arg("types", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemRelationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemRelationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemRelationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemRelationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemRelationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemRelationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemRelationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemRelationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
