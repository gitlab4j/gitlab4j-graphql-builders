package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WebhookEventCgBuilder extends CgTypeBuilder<WebhookEventCgBuilder> {

    public WebhookEventCgBuilder() {
        super("WebhookEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WebhookEventCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("executionDuration");
        $_field("id");
        $_field("internalErrorMessage");
        $_field("oversize");
        $_field("requestData");
        $_field("responseBody");
        $_field("responseStatus");
        $_field("trigger");
        $_field("url");
        return this;
    }

    /**
     * Webhook request time.
     */
    public WebhookEventCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Webhook request time.
     */
    public WebhookEventCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Webhook execution duration in seconds.
     */
    public WebhookEventCgBuilder executionDuration() {
        return $_field("executionDuration");
    }

    /**
     * Webhook execution duration in seconds.
     */
    public WebhookEventCgBuilder executionDuration(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("executionDuration", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the webhook event.
     */
    public WebhookEventCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the webhook event.
     */
    public WebhookEventCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal error message that occurred while executing the webhook.
     */
    public WebhookEventCgBuilder internalErrorMessage() {
        return $_field("internalErrorMessage");
    }

    /**
     * Internal error message that occurred while executing the webhook.
     */
    public WebhookEventCgBuilder internalErrorMessage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("internalErrorMessage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether request data was too large to be executed.
     */
    public WebhookEventCgBuilder oversize() {
        return $_field("oversize");
    }

    /**
     * Whether request data was too large to be executed.
     */
    public WebhookEventCgBuilder oversize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oversize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Data sent in the webhook request.
     */
    public WebhookEventCgBuilder requestData() {
        return $_field("requestData");
    }

    /**
     * Data sent in the webhook request.
     */
    public WebhookEventCgBuilder requestData(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestData", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP Headers used in the webhook request.
     */
    public WebhookEventCgBuilder requestHeaders(Consumer<WebhookEventHeaderTypeCgBuilder> selection) {
        return $_field("requestHeaders", new WebhookEventHeaderTypeCgBuilder(), selection);
    }

    /**
     * HTTP Headers used in the webhook request.
     */
    public WebhookEventCgBuilder requestHeaders(WebhookEventHeaderTypeCgBuilder selection) {
        return $_field("requestHeaders", selection);
    }

    /**
     * HTTP Headers used in the webhook request.
     */
    public WebhookEventCgBuilder requestHeaders(Consumer<WebhookEventHeaderTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestHeaders", new WebhookEventHeaderTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP Headers used in the webhook request.
     */
    public WebhookEventCgBuilder requestHeaders(WebhookEventHeaderTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requestHeaders", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Body of the webhook response.
     */
    public WebhookEventCgBuilder responseBody() {
        return $_field("responseBody");
    }

    /**
     * Body of the webhook response.
     */
    public WebhookEventCgBuilder responseBody(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("responseBody", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP Headers from the webhook response.
     */
    public WebhookEventCgBuilder responseHeaders(Consumer<WebhookEventHeaderTypeCgBuilder> selection) {
        return $_field("responseHeaders", new WebhookEventHeaderTypeCgBuilder(), selection);
    }

    /**
     * HTTP Headers from the webhook response.
     */
    public WebhookEventCgBuilder responseHeaders(WebhookEventHeaderTypeCgBuilder selection) {
        return $_field("responseHeaders", selection);
    }

    /**
     * HTTP Headers from the webhook response.
     */
    public WebhookEventCgBuilder responseHeaders(Consumer<WebhookEventHeaderTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("responseHeaders", new WebhookEventHeaderTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP Headers from the webhook response.
     */
    public WebhookEventCgBuilder responseHeaders(WebhookEventHeaderTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("responseHeaders", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTTP status of the webhook response.
     */
    public WebhookEventCgBuilder responseStatus() {
        return $_field("responseStatus");
    }

    /**
     * HTTP status of the webhook response.
     */
    public WebhookEventCgBuilder responseStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("responseStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Trigger that caused webhook execution.
     */
    public WebhookEventCgBuilder trigger() {
        return $_field("trigger");
    }

    /**
     * Trigger that caused webhook execution.
     */
    public WebhookEventCgBuilder trigger(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("trigger", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL used in webhook request.
     */
    public WebhookEventCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL used in webhook request.
     */
    public WebhookEventCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
