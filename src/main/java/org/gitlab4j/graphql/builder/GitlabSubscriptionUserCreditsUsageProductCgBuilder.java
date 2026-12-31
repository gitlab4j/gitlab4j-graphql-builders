package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A product with its flow types.
 */
public class GitlabSubscriptionUserCreditsUsageProductCgBuilder extends CgTypeBuilder<GitlabSubscriptionUserCreditsUsageProductCgBuilder> {

    public GitlabSubscriptionUserCreditsUsageProductCgBuilder() {
        super("GitlabSubscriptionUserCreditsUsageProduct");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder $_addAllFields() {
        $_field("id");
        $_field("title");
        return this;
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder flowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection) {
        return $_field("flowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder flowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection) {
        return $_field("flowTypes", selection);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder flowTypes(Consumer<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTypes", new GitlabSubscriptionUsageFlowTypeInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Flow types belonging to the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder flowTypes(GitlabSubscriptionUsageFlowTypeInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("flowTypes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier for the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier for the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name for the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display name for the product.
     */
    public GitlabSubscriptionUserCreditsUsageProductCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
