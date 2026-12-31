package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RecentlyViewedItemUnionCgBuilder extends CgTypeBuilder<RecentlyViewedItemUnionCgBuilder> {

    public RecentlyViewedItemUnionCgBuilder() {
        super("RecentlyViewedItemUnion");
    }

    public RecentlyViewedItemUnionCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onIssue(Consumer<IssueCgBuilder> selection) {
        return $_on(new IssueCgBuilder(), selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onIssue(IssueCgBuilder selection) {
        return $_on(selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onMergeRequest(Consumer<MergeRequestCgBuilder> selection) {
        return $_on(new MergeRequestCgBuilder(), selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onMergeRequest(MergeRequestCgBuilder selection) {
        return $_on(selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onWikiPage(Consumer<WikiPageCgBuilder> selection) {
        return $_on(new WikiPageCgBuilder(), selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onWikiPage(WikiPageCgBuilder selection) {
        return $_on(selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onWorkItem(Consumer<WorkItemCgBuilder> selection) {
        return $_on(new WorkItemCgBuilder(), selection);
    }

    public RecentlyViewedItemUnionCgBuilder $_onWorkItem(WorkItemCgBuilder selection) {
        return $_on(selection);
    }
}
