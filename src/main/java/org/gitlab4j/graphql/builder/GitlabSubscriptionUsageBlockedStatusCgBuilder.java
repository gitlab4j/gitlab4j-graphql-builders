package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes the blocked status of a user under the subscription budget cap
 */
public class GitlabSubscriptionUsageBlockedStatusCgBuilder extends CgTypeBuilder<GitlabSubscriptionUsageBlockedStatusCgBuilder> {

    public GitlabSubscriptionUsageBlockedStatusCgBuilder() {
        super("GitlabSubscriptionUsageBlockedStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GitlabSubscriptionUsageBlockedStatusCgBuilder $_addAllFields() {
        $_field("blocked");
        $_field("capType");
        return this;
    }

    /**
     * Whether the user is blocked from using credits due to reaching their cap.
     */
    public GitlabSubscriptionUsageBlockedStatusCgBuilder blocked() {
        return $_field("blocked");
    }

    /**
     * Whether the user is blocked from using credits due to reaching their cap.
     */
    public GitlabSubscriptionUsageBlockedStatusCgBuilder blocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("blocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of cap that caused the block. Null when not blocked.
     */
    public GitlabSubscriptionUsageBlockedStatusCgBuilder capType() {
        return $_field("capType");
    }

    /**
     * Type of cap that caused the block. Null when not blocked.
     */
    public GitlabSubscriptionUsageBlockedStatusCgBuilder capType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("capType", new CgFieldBuilder.WithoutArgs(), options);
    }
}
