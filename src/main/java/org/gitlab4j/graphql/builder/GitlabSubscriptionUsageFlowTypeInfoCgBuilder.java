package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information about a GitLab Credits flow type.
 */
public class GitlabSubscriptionUsageFlowTypeInfoCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageFlowTypeInfoCgBuilder> {

    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder() {
        super("GitlabSubscriptionUsageFlowTypeInfo");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder $_addAllFields() {
        $_field("id");
        $_field("title");
        return this;
    }

    /**
     * Identifier for the flow type, used for filtering.
     */
    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier for the flow type, used for filtering.
     */
    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name for the flow type.
     */
    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display name for the flow type.
     */
    public GitlabSubscriptionUsageFlowTypeInfoCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
