package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiSubscriptionsProjectCgBuilder extends CgTypeBuilder<CiSubscriptionsProjectCgBuilder> {

    public CiSubscriptionsProjectCgBuilder() {
        super("CiSubscriptionsProject");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiSubscriptionsProjectCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Author of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Downstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder downstreamProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("downstreamProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Downstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder downstreamProject(ProjectCgBuilder selection) {
        return $_field("downstreamProject", selection);
    }

    /**
     * Downstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder downstreamProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downstreamProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Downstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder downstreamProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("downstreamProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder upstreamProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("upstreamProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Upstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder upstreamProject(ProjectCgBuilder selection) {
        return $_field("upstreamProject", selection);
    }

    /**
     * Upstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder upstreamProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Upstream project of the subscription.
     */
    public CiSubscriptionsProjectCgBuilder upstreamProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upstreamProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
