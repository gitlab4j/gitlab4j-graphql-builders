package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an issuable.
 */
public class IssuableCgBuilder extends CgTypeBuilder<IssuableCgBuilder> {

    public IssuableCgBuilder() {
        super("Issuable");
    }

    public IssuableCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public IssuableCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public IssuableCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public IssuableCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public IssuableCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public IssuableCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public IssuableCgBuilder $_onWorkItem(Consumer<WorkItemCgBuilder> selection) {
        return $_on(new WorkItemCgBuilder(), selection);
    }

    public IssuableCgBuilder $_onWorkItem(WorkItemCgBuilder selection) {
        return $_on(selection);
    }
}
