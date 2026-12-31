package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiProjectSubscriptionCgBuilder extends CgTypeBuilder<CiProjectSubscriptionCgBuilder> {

    public CiProjectSubscriptionCgBuilder() {
        super("CiProjectSubscription");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiProjectSubscriptionCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Author of the subscription.
     */
    public CiProjectSubscriptionCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the subscription.
     */
    public CiProjectSubscriptionCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the subscription.
     */
    public CiProjectSubscriptionCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the subscription.
     */
    public CiProjectSubscriptionCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Downstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder downstreamProject(Consumer<CiSubscriptionsProjectDetailsCgBuilder> selection) {
        return $_field("downstreamProject", new CiSubscriptionsProjectDetailsCgBuilder(), selection);
    }

    /**
     * Downstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder downstreamProject(CiSubscriptionsProjectDetailsCgBuilder selection) {
        return $_field("downstreamProject", selection);
    }

    /**
     * Downstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder downstreamProject(Consumer<CiSubscriptionsProjectDetailsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downstreamProject", new CiSubscriptionsProjectDetailsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Downstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder downstreamProject(CiSubscriptionsProjectDetailsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downstreamProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the subscription.
     */
    public CiProjectSubscriptionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the subscription.
     */
    public CiProjectSubscriptionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder upstreamProject(Consumer<CiSubscriptionsProjectDetailsCgBuilder> selection) {
        return $_field("upstreamProject", new CiSubscriptionsProjectDetailsCgBuilder(), selection);
    }

    /**
     * Upstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder upstreamProject(CiSubscriptionsProjectDetailsCgBuilder selection) {
        return $_field("upstreamProject", selection);
    }

    /**
     * Upstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder upstreamProject(Consumer<CiSubscriptionsProjectDetailsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamProject", new CiSubscriptionsProjectDetailsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream project of the subscription.When an upstream project's pipeline completes, a pipeline is triggered in the downstream project.
     */
    public CiProjectSubscriptionCgBuilder upstreamProject(CiSubscriptionsProjectDetailsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
