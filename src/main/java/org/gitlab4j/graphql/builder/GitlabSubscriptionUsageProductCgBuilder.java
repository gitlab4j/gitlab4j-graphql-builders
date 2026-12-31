package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A product with GitLab Credits usage.
 */
public class GitlabSubscriptionUsageProductCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageProductCgBuilder> {

    public GitlabSubscriptionUsageProductCgBuilder() {
        super("GitlabSubscriptionUsageProduct");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageProductCgBuilder $_addAllFields() {
        $_field("creditsUsed");
        $_field("id");
        $_field("title");
        return this;
    }

    /**
     * Total GitLab Credits consumed for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder creditsUsed() {
        return $_field("creditsUsed");
    }

    /**
     * Total GitLab Credits consumed for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder creditsUsed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creditsUsed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder flowTypes(Consumer<GitlabSubscriptionUsageProductFlowTypeCgBuilder> selection) {
        return $_field("flowTypes", new GitlabSubscriptionUsageProductFlowTypeCgBuilder(), selection);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder flowTypes(GitlabSubscriptionUsageProductFlowTypeCgBuilder selection) {
        return $_field("flowTypes", selection);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder flowTypes(Consumer<GitlabSubscriptionUsageProductFlowTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTypes", new GitlabSubscriptionUsageProductFlowTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder flowTypes(GitlabSubscriptionUsageProductFlowTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display name for the product.
     */
    public GitlabSubscriptionUsageProductCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
