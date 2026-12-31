package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an object that can be the subject of an event.
 */
public class EventTargetTypeCgBuilder extends CgTypeBuilder<EventTargetTypeCgBuilder> {

    public EventTargetTypeCgBuilder() {
        super("EventTargetType");
    }

    public EventTargetTypeCgBuilder $_onDesign(Consumer<DesignCgBuilder> selection) {
        return $_on(new DesignCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onDesign(DesignCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onMilestone(Consumer<MilestoneCgBuilder> selection) {
        return $_on(new MilestoneCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onMilestone(MilestoneCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onNote(Consumer<NoteCgBuilder> selection) {
        return $_on(new NoteCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onNote(NoteCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onProject(Consumer<ProjectCgBuilder> selection) {
        return $_on(new ProjectCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onProject(ProjectCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onSnippet(Consumer<SnippetCgBuilder> selection) {
        return $_on(new SnippetCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onSnippet(SnippetCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onUserCore(Consumer<UserCoreCgBuilder> selection) {
        return $_on(new UserCoreCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onUserCore(UserCoreCgBuilder selection) {
        return $_on(selection);
    }

    public EventTargetTypeCgBuilder $_onWikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_on(new WikiPageCgBuilder(), selection);
    }

    public EventTargetTypeCgBuilder $_onWikiPage(WikiPageCgBuilder selection) {
        return $_on(selection);
    }
}
