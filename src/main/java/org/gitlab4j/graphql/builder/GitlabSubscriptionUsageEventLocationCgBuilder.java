package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the location of a subscription usage event.
 */
public class GitlabSubscriptionUsageEventLocationCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageEventLocationCgBuilder> {

    public GitlabSubscriptionUsageEventLocationCgBuilder() {
        super("GitlabSubscriptionUsageEventLocation");
    }

    public GitlabSubscriptionUsageEventLocationCgBuilder $_onGroup(Consumer<GroupCgBuilder> selection) {
        return $_on(new GroupCgBuilder(), selection);
    }

    public GitlabSubscriptionUsageEventLocationCgBuilder $_onGroup(GroupCgBuilder selection) {
        return $_on(selection);
    }

    public GitlabSubscriptionUsageEventLocationCgBuilder $_onProject(Consumer<ProjectCgBuilder> selection) {
        return $_on(new ProjectCgBuilder(), selection);
    }

    public GitlabSubscriptionUsageEventLocationCgBuilder $_onProject(ProjectCgBuilder selection) {
        return $_on(selection);
    }
}
