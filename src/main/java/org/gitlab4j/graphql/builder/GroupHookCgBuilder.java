package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class GroupHookCgBuilder extends CgTypeBuilder<GroupHookCgBuilder> {

    public GroupHookCgBuilder() {
        super("GroupHook");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupHookCgBuilder $_addAllFields() {
        $_field("alertStatus");
        $_field("branchFilterStrategy");
        $_field("confidentialIssuesEvents");
        $_field("confidentialNoteEvents");
        $_field("createdAt");
        $_field("customWebhookTemplate");
        $_field("deploymentEvents");
        $_field("description");
        $_field("disabledUntil");
        $_field("emojiEvents");
        $_field("enableSslVerification");
        $_field("featureFlagEvents");
        $_field("id");
        $_field("issuesEvents");
        $_field("jobEvents");
        $_field("memberEvents");
        $_field("mergeRequestsEvents");
        $_field("milestoneEvents");
        $_field("name");
        $_field("noteEvents");
        $_field("pipelineEvents");
        $_field("projectEvents");
        $_field("pushEvents");
        $_field("pushEventsBranchFilter");
        $_field("releasesEvents");
        $_field("resourceAccessTokenEvents");
        $_field("signingTokenPresent");
        $_field("subgroupEvents");
        $_field("tagPushEvents");
        $_field("tokenPresent");
        $_field("url");
        $_field("vulnerabilityEvents");
        $_field("wikiPageEvents");
        return this;
    }

    /**
     * Auto-disabling status of the webhook.
     */
    public GroupHookCgBuilder alertStatus() {
        return $_field("alertStatus");
    }

    /**
     * Auto-disabling status of the webhook.
     */
    public GroupHookCgBuilder alertStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("alertStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Strategy for filtering push events by branch name.
     */
    public GroupHookCgBuilder branchFilterStrategy() {
        return $_field("branchFilterStrategy");
    }

    /**
     * Strategy for filtering push events by branch name.
     */
    public GroupHookCgBuilder branchFilterStrategy(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("branchFilterStrategy", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on confidential issues events.
     */
    public GroupHookCgBuilder confidentialIssuesEvents() {
        return $_field("confidentialIssuesEvents");
    }

    /**
     * Whether the webhook is triggered on confidential issues events.
     */
    public GroupHookCgBuilder confidentialIssuesEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidentialIssuesEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on confidential note events.
     */
    public GroupHookCgBuilder confidentialNoteEvents() {
        return $_field("confidentialNoteEvents");
    }

    /**
     * Whether the webhook is triggered on confidential note events.
     */
    public GroupHookCgBuilder confidentialNoteEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidentialNoteEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the webhook was created.
     */
    public GroupHookCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the webhook was created.
     */
    public GroupHookCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of custom header names for the webhook.
     */
    public GroupHookCgBuilder customHeaders(Consumer<WebhookCustomHeaderCgBuilder> selection) {
        return $_field("customHeaders", new WebhookCustomHeaderCgBuilder(), selection);
    }

    /**
     * List of custom header names for the webhook.
     */
    public GroupHookCgBuilder customHeaders(WebhookCustomHeaderCgBuilder selection) {
        return $_field("customHeaders", selection);
    }

    /**
     * List of custom header names for the webhook.
     */
    public GroupHookCgBuilder customHeaders(Consumer<WebhookCustomHeaderCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customHeaders", new WebhookCustomHeaderCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of custom header names for the webhook.
     */
    public GroupHookCgBuilder customHeaders(WebhookCustomHeaderCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customHeaders", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom payload template for the webhook request body.
     */
    public GroupHookCgBuilder customWebhookTemplate() {
        return $_field("customWebhookTemplate");
    }

    /**
     * Custom payload template for the webhook request body.
     */
    public GroupHookCgBuilder customWebhookTemplate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("customWebhookTemplate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on deployment events.
     */
    public GroupHookCgBuilder deploymentEvents() {
        return $_field("deploymentEvents");
    }

    /**
     * Whether the webhook is triggered on deployment events.
     */
    public GroupHookCgBuilder deploymentEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploymentEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the webhook.
     */
    public GroupHookCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the webhook.
     */
    public GroupHookCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the webhook will be automatically re-enabled if temporarily disabled.
     */
    public GroupHookCgBuilder disabledUntil() {
        return $_field("disabledUntil");
    }

    /**
     * Timestamp when the webhook will be automatically re-enabled if temporarily disabled.
     */
    public GroupHookCgBuilder disabledUntil(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("disabledUntil", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on emoji events.
     */
    public GroupHookCgBuilder emojiEvents() {
        return $_field("emojiEvents");
    }

    /**
     * Whether the webhook is triggered on emoji events.
     */
    public GroupHookCgBuilder emojiEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("emojiEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether SSL verification is done when triggering the webhook.
     */
    public GroupHookCgBuilder enableSslVerification() {
        return $_field("enableSslVerification");
    }

    /**
     * Whether SSL verification is done when triggering the webhook.
     */
    public GroupHookCgBuilder enableSslVerification(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enableSslVerification", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on feature flag events.
     */
    public GroupHookCgBuilder featureFlagEvents() {
        return $_field("featureFlagEvents");
    }

    /**
     * Whether the webhook is triggered on feature flag events.
     */
    public GroupHookCgBuilder featureFlagEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("featureFlagEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the webhook.
     */
    public GroupHookCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the webhook.
     */
    public GroupHookCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on issues events.
     */
    public GroupHookCgBuilder issuesEvents() {
        return $_field("issuesEvents");
    }

    /**
     * Whether the webhook is triggered on issues events.
     */
    public GroupHookCgBuilder issuesEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("issuesEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on job events.
     */
    public GroupHookCgBuilder jobEvents() {
        return $_field("jobEvents");
    }

    /**
     * Whether the webhook is triggered on job events.
     */
    public GroupHookCgBuilder jobEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on member events.
     */
    public GroupHookCgBuilder memberEvents() {
        return $_field("memberEvents");
    }

    /**
     * Whether the webhook is triggered on member events.
     */
    public GroupHookCgBuilder memberEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on merge request events.
     */
    public GroupHookCgBuilder mergeRequestsEvents() {
        return $_field("mergeRequestsEvents");
    }

    /**
     * Whether the webhook is triggered on merge request events.
     */
    public GroupHookCgBuilder mergeRequestsEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergeRequestsEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on milestone events.
     */
    public GroupHookCgBuilder milestoneEvents() {
        return $_field("milestoneEvents");
    }

    /**
     * Whether the webhook is triggered on milestone events.
     */
    public GroupHookCgBuilder milestoneEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("milestoneEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the webhook.
     */
    public GroupHookCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the webhook.
     */
    public GroupHookCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on note events.
     */
    public GroupHookCgBuilder noteEvents() {
        return $_field("noteEvents");
    }

    /**
     * Whether the webhook is triggered on note events.
     */
    public GroupHookCgBuilder noteEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on pipeline events.
     */
    public GroupHookCgBuilder pipelineEvents() {
        return $_field("pipelineEvents");
    }

    /**
     * Whether the webhook is triggered on pipeline events.
     */
    public GroupHookCgBuilder pipelineEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on project events.
     */
    public GroupHookCgBuilder projectEvents() {
        return $_field("projectEvents");
    }

    /**
     * Whether the webhook is triggered on project events.
     */
    public GroupHookCgBuilder projectEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on push events.
     */
    public GroupHookCgBuilder pushEvents() {
        return $_field("pushEvents");
    }

    /**
     * Whether the webhook is triggered on push events.
     */
    public GroupHookCgBuilder pushEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger hook on push events for matching branches only.
     */
    public GroupHookCgBuilder pushEventsBranchFilter() {
        return $_field("pushEventsBranchFilter");
    }

    /**
     * Trigger hook on push events for matching branches only.
     */
    public GroupHookCgBuilder pushEventsBranchFilter(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pushEventsBranchFilter", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on releases events.
     */
    public GroupHookCgBuilder releasesEvents() {
        return $_field("releasesEvents");
    }

    /**
     * Whether the webhook is triggered on releases events.
     */
    public GroupHookCgBuilder releasesEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasesEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on resource access token events.
     */
    public GroupHookCgBuilder resourceAccessTokenEvents() {
        return $_field("resourceAccessTokenEvents");
    }

    /**
     * Whether the webhook is triggered on resource access token events.
     */
    public GroupHookCgBuilder resourceAccessTokenEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceAccessTokenEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether an HMAC signing token is configured for webhook-signature header generation.
     */
    public GroupHookCgBuilder signingTokenPresent() {
        return $_field("signingTokenPresent");
    }

    /**
     * Whether an HMAC signing token is configured for webhook-signature header generation.
     */
    public GroupHookCgBuilder signingTokenPresent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("signingTokenPresent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on subgroup events.
     */
    public GroupHookCgBuilder subgroupEvents() {
        return $_field("subgroupEvents");
    }

    /**
     * Whether the webhook is triggered on subgroup events.
     */
    public GroupHookCgBuilder subgroupEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subgroupEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on tag push events.
     */
    public GroupHookCgBuilder tagPushEvents() {
        return $_field("tagPushEvents");
    }

    /**
     * Whether the webhook is triggered on tag push events.
     */
    public GroupHookCgBuilder tagPushEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tagPushEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether a secret token is configured for X-Gitlab-Token header validation.
     */
    public GroupHookCgBuilder tokenPresent() {
        return $_field("tokenPresent");
    }

    /**
     * Whether a secret token is configured for X-Gitlab-Token header validation.
     */
    public GroupHookCgBuilder tokenPresent(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tokenPresent", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the webhook.
     */
    public GroupHookCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the webhook.
     */
    public GroupHookCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of URL variable masks to hide sensitive portions of the webhook URL.
     */
    public GroupHookCgBuilder urlVariables(Consumer<WebhookUrlVariableCgBuilder> selection) {
        return $_field("urlVariables", new WebhookUrlVariableCgBuilder(), selection);
    }

    /**
     * List of URL variable masks to hide sensitive portions of the webhook URL.
     */
    public GroupHookCgBuilder urlVariables(WebhookUrlVariableCgBuilder selection) {
        return $_field("urlVariables", selection);
    }

    /**
     * List of URL variable masks to hide sensitive portions of the webhook URL.
     */
    public GroupHookCgBuilder urlVariables(Consumer<WebhookUrlVariableCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("urlVariables", new WebhookUrlVariableCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of URL variable masks to hide sensitive portions of the webhook URL.
     */
    public GroupHookCgBuilder urlVariables(WebhookUrlVariableCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("urlVariables", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the webhook is triggered on vulnerability events.
     */
    public GroupHookCgBuilder vulnerabilityEvents() {
        return $_field("vulnerabilityEvents");
    }

    /**
     * Whether the webhook is triggered on vulnerability events.
     */
    public GroupHookCgBuilder vulnerabilityEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vulnerabilityEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A single webhook event.
     */
    public GroupHookCgBuilder webhookEvent(Consumer<WebhookEventCgBuilder> selection) {
        return $_field("webhookEvent", new WebhookEventCgBuilder(), selection);
    }

    /**
     * A single webhook event.
     */
    public GroupHookCgBuilder webhookEvent(WebhookEventCgBuilder selection) {
        return $_field("webhookEvent", selection);
    }

    /**
     * A single webhook event.
     */
    public GroupHookCgBuilder webhookEvent(Consumer<WebhookEventCgBuilder> selection, Consumer<WebhookEventArgs> options) {
        return $_field("webhookEvent", new WebhookEventCgBuilder(), selection, new WebhookEventArgs(), options);
    }

    /**
     * A single webhook event.
     */
    public GroupHookCgBuilder webhookEvent(WebhookEventCgBuilder selection, Consumer<WebhookEventArgs> options) {
        return $_field("webhookEvent", selection, new WebhookEventArgs(), options);
    }

    /**
     * List of recent webhook events. This field can only be resolved for one webhook in any single request.
     */
    public GroupHookCgBuilder webhookEvents(Consumer<WebhookEventConnectionCgBuilder> selection) {
        return $_field("webhookEvents", new WebhookEventConnectionCgBuilder(), selection);
    }

    /**
     * List of recent webhook events. This field can only be resolved for one webhook in any single request.
     */
    public GroupHookCgBuilder webhookEvents(WebhookEventConnectionCgBuilder selection) {
        return $_field("webhookEvents", selection);
    }

    /**
     * List of recent webhook events. This field can only be resolved for one webhook in any single request.
     */
    public GroupHookCgBuilder webhookEvents(Consumer<WebhookEventConnectionCgBuilder> selection, Consumer<WebhookEventsArgs> options) {
        return $_field("webhookEvents", new WebhookEventConnectionCgBuilder(), selection, new WebhookEventsArgs(), options);
    }

    /**
     * List of recent webhook events. This field can only be resolved for one webhook in any single request.
     */
    public GroupHookCgBuilder webhookEvents(WebhookEventConnectionCgBuilder selection, Consumer<WebhookEventsArgs> options) {
        return $_field("webhookEvents", selection, new WebhookEventsArgs(), options);
    }

    /**
     * Whether the webhook is triggered on wiki page events.
     */
    public GroupHookCgBuilder wikiPageEvents() {
        return $_field("wikiPageEvents");
    }

    /**
     * Whether the webhook is triggered on wiki page events.
     */
    public GroupHookCgBuilder wikiPageEvents(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiPageEvents", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>webhookEvent</code>. The required ones are always parameters of the method.
     */
    public static class WebhookEventArgs extends CgFieldBuilder<WebhookEventArgs> {

        public WebhookEventArgs $_addAllArgs() {
            $_arg("timestampRange");
            $_arg("id");
            return this;
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventArgs timestampRange() {
            return $_arg("timestampRange");
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventArgs timestampRange(Consumer<TimestampRangeCgBuilder> selection) {
            return $_arg("timestampRange", new TimestampRangeCgBuilder(), selection);
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventArgs timestampRange(Consumer<TimestampRangeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timestampRange", new TimestampRangeCgBuilder(), selection, options);
        }

        /**
         * ID of the webhook event.
         */
        public WebhookEventArgs id() {
            return $_arg("id");
        }

        /**
         * ID of the webhook event.
         */
        public WebhookEventArgs id(Consumer<CgArgBuilder> options) {
            return $_arg("id", options);
        }
    }

    /**
     * Arguments of <code>webhookEvents</code>. The required ones are always parameters of the method.
     */
    public static class WebhookEventsArgs extends CgFieldBuilder<WebhookEventsArgs> {

        public WebhookEventsArgs $_addAllArgs() {
            $_arg("timestampRange");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventsArgs timestampRange() {
            return $_arg("timestampRange");
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventsArgs timestampRange(Consumer<TimestampRangeCgBuilder> selection) {
            return $_arg("timestampRange", new TimestampRangeCgBuilder(), selection);
        }

        /**
         * Filter for webhook events within a range of timestamps. Defaults to events within the last seven days.
         */
        public WebhookEventsArgs timestampRange(Consumer<TimestampRangeCgBuilder> selection, Consumer<CgArgBuilder> options) {
            return $_arg("timestampRange", new TimestampRangeCgBuilder(), selection, options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WebhookEventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WebhookEventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WebhookEventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WebhookEventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WebhookEventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WebhookEventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WebhookEventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WebhookEventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
