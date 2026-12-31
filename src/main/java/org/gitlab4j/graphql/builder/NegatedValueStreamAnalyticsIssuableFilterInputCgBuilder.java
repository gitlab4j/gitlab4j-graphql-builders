package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder extends CgInputBuilder<NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder> {

    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder() {
        super("NegatedValueStreamAnalyticsIssuableFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder $_addAllFields() {
        $_field("assigneeUsernames");
        $_field("authorUsername");
        $_field("milestoneTitle");
        $_field("labelNames");
        $_field("epicId");
        $_field("iterationId");
        $_field("weight");
        $_field("myReactionEmoji");
        return this;
    }

    /**
     * Usernames of users not assigned to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder assigneeUsernames() {
        return $_field("assigneeUsernames");
    }

    /**
     * Usernames of users not assigned to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder assigneeUsernames(Consumer<CgInputFieldBuilder> options) {
        return $_field("assigneeUsernames", options);
    }

    /**
     * Username of a user who didn't author the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder authorUsername() {
        return $_field("authorUsername");
    }

    /**
     * Username of a user who didn't author the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder authorUsername(Consumer<CgInputFieldBuilder> options) {
        return $_field("authorUsername", options);
    }

    /**
     * Milestone not applied to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder milestoneTitle() {
        return $_field("milestoneTitle");
    }

    /**
     * Milestone not applied to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder milestoneTitle(Consumer<CgInputFieldBuilder> options) {
        return $_field("milestoneTitle", options);
    }

    /**
     * Labels not applied to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder labelNames() {
        return $_field("labelNames");
    }

    /**
     * Labels not applied to the issue or merge request.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder labelNames(Consumer<CgInputFieldBuilder> options) {
        return $_field("labelNames", options);
    }

    /**
     * ID of an epic not associated with the issues.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder epicId() {
        return $_field("epicId");
    }

    /**
     * ID of an epic not associated with the issues.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder epicId(Consumer<CgInputFieldBuilder> options) {
        return $_field("epicId", options);
    }

    /**
     * List of iteration Global IDs not applied to the issue.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder iterationId() {
        return $_field("iterationId");
    }

    /**
     * List of iteration Global IDs not applied to the issue.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder iterationId(Consumer<CgInputFieldBuilder> options) {
        return $_field("iterationId", options);
    }

    /**
     * Weight not applied to the issue.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder weight() {
        return $_field("weight");
    }

    /**
     * Weight not applied to the issue.         Using the filter is not supported for stages based on merge requests.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder weight(Consumer<CgInputFieldBuilder> options) {
        return $_field("weight", options);
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder myReactionEmoji() {
        return $_field("myReactionEmoji");
    }

    /**
     * Filter by reaction emoji applied by the current user.
     */
    public NegatedValueStreamAnalyticsIssuableFilterInputCgBuilder myReactionEmoji(Consumer<CgInputFieldBuilder> options) {
        return $_field("myReactionEmoji", options);
    }
}
