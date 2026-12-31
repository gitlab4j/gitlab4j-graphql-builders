package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A flow type within a product for GitLab Credits usage.
 */
public class GitlabSubscriptionUsageProductFlowTypeCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageProductFlowTypeCgBuilder> {

    public GitlabSubscriptionUsageProductFlowTypeCgBuilder() {
        super("GitlabSubscriptionUsageProductFlowType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageProductFlowTypeCgBuilder $_addAllFields() {
        $_field("id");
        $_field("title");
        return this;
    }

    /**
     * Identifier for the flow type.
     */
    public GitlabSubscriptionUsageProductFlowTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * Identifier for the flow type.
     */
    public GitlabSubscriptionUsageProductFlowTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name for the flow type.
     */
    public GitlabSubscriptionUsageProductFlowTypeCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display name for the flow type.
     */
    public GitlabSubscriptionUsageProductFlowTypeCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }
}
