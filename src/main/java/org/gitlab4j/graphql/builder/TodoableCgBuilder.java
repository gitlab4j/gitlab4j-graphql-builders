package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TodoableCgBuilder extends CgTypeBuilder<TodoableCgBuilder> {

    public TodoableCgBuilder() {
        super("Todoable");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TodoableCgBuilder $_addAllFields() {
        $_field("name");
        $_field("webUrl");
        return this;
    }

    /**
     * Name or title of the object.
     */
    public TodoableCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public TodoableCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the object.
     */
    public TodoableCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the object.
     */
    public TodoableCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    public TodoableCgBuilder $_onAddOnUser(Consumer<AddOnUserCgBuilder> selection) {
        return $_on(new AddOnUserCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onAddOnUser(AddOnUserCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onAlertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_on(new AlertManagementAlertCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onAlertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onAutocompletedUser(Consumer<AutocompletedUserCgBuilder> selection) {
        return $_on(new AutocompletedUserCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onAutocompletedUser(AutocompletedUserCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onBoardEpic(Consumer<BoardEpicCgBuilder> selection) {
        return $_on(new BoardEpicCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onBoardEpic(BoardEpicCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onCommit(Consumer<CommitCgBuilder> selection) {
        return $_on(new CommitCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onCommit(CommitCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onCountableVulnerability(Consumer<CountableVulnerabilityCgBuilder> selection) {
        return $_on(new CountableVulnerabilityCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onCountableVulnerability(CountableVulnerabilityCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onCurrentUser(Consumer<CurrentUserCgBuilder> selection) {
        return $_on(new CurrentUserCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onCurrentUser(CurrentUserCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onDuoWorkflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_on(new DuoWorkflowCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onDuoWorkflow(DuoWorkflowCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onEpicIssue(Consumer<EpicIssueCgBuilder> selection) {
        return $_on(new EpicIssueCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onEpicIssue(EpicIssueCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onGroup(Consumer<GroupCgBuilder> selection) {
        return $_on(new GroupCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onGroup(GroupCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onKey(Consumer<KeyCgBuilder> selection) {
        return $_on(new KeyCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onKey(KeyCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onMergeRequestAssignee(Consumer<MergeRequestAssigneeCgBuilder> selection) {
        return $_on(new MergeRequestAssigneeCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onMergeRequestAssignee(MergeRequestAssigneeCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onMergeRequestAuthor(Consumer<MergeRequestAuthorCgBuilder> selection) {
        return $_on(new MergeRequestAuthorCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onMergeRequestAuthor(MergeRequestAuthorCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onMergeRequestParticipant(Consumer<MergeRequestParticipantCgBuilder> selection) {
        return $_on(new MergeRequestParticipantCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onMergeRequestParticipant(MergeRequestParticipantCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onMergeRequestReviewer(Consumer<MergeRequestReviewerCgBuilder> selection) {
        return $_on(new MergeRequestReviewerCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onMergeRequestReviewer(MergeRequestReviewerCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_on(new NamespaceCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onNamespace(NamespaceCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onProject(Consumer<ProjectCgBuilder> selection) {
        return $_on(new ProjectCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onProject(ProjectCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onProjectComplianceViolation(Consumer<ProjectComplianceViolationCgBuilder> selection) {
        return $_on(new ProjectComplianceViolationCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onProjectComplianceViolation(ProjectComplianceViolationCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onUserCore(Consumer<UserCoreCgBuilder> selection) {
        return $_on(new UserCoreCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onUserCore(UserCoreCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onVulnerability(Consumer<VulnerabilityCgBuilder> selection) {
        return $_on(new VulnerabilityCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onVulnerability(VulnerabilityCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onWikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_on(new WikiPageCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onWikiPage(WikiPageCgBuilder selection) {
        return $_on(selection);
    }

    public TodoableCgBuilder $_onWorkItem(Consumer<WorkItemCgBuilder> selection) {
        return $_on(new WorkItemCgBuilder(), selection);
    }

    public TodoableCgBuilder $_onWorkItem(WorkItemCgBuilder selection) {
        return $_on(selection);
    }
}
