package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an object that supports notes.
 */
public class NoteableTypeCgBuilder extends CgTypeBuilder<NoteableTypeCgBuilder> {

    public NoteableTypeCgBuilder() {
        super("NoteableType");
    }

    public NoteableTypeCgBuilder $_onAlertManagementAlert(Consumer<AlertManagementAlertCgBuilder> selection) {
        return $_on(new AlertManagementAlertCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onAlertManagementAlert(AlertManagementAlertCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onCommit(Consumer<CommitCgBuilder> selection) {
        return $_on(new CommitCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onCommit(CommitCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onProjectComplianceViolation(Consumer<ProjectComplianceViolationCgBuilder> selection) {
        return $_on(new ProjectComplianceViolationCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onProjectComplianceViolation(ProjectComplianceViolationCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onSnippet(Consumer<SnippetCgBuilder> selection) {
        return $_on(new SnippetCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onSnippet(SnippetCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onVulnerability(Consumer<VulnerabilityCgBuilder> selection) {
        return $_on(new VulnerabilityCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onVulnerability(VulnerabilityCgBuilder selection) {
        return $_on(selection);
    }

    public NoteableTypeCgBuilder $_onWikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_on(new WikiPageCgBuilder(), selection);
    }

    public NoteableTypeCgBuilder $_onWikiPage(WikiPageCgBuilder selection) {
        return $_on(selection);
    }
}
