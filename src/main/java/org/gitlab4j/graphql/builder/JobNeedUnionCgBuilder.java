package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

public class JobNeedUnionCgBuilder extends CgTypeBuilder<JobNeedUnionCgBuilder> {

    public JobNeedUnionCgBuilder() {
        super("JobNeedUnion");
    }

    public JobNeedUnionCgBuilder $_onCiBuildNeed(Consumer<CiBuildNeedCgBuilder> selection) {
        return $_on(new CiBuildNeedCgBuilder(), selection);
    }

    public JobNeedUnionCgBuilder $_onCiBuildNeed(CiBuildNeedCgBuilder selection) {
        return $_on(selection);
    }

    public JobNeedUnionCgBuilder $_onCiJob(Consumer<CiJobCgBuilder> selection) {
        return $_on(new CiJobCgBuilder(), selection);
    }

    public JobNeedUnionCgBuilder $_onCiJob(CiJobCgBuilder selection) {
        return $_on(selection);
    }
}
