package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for WebhookEvent.
 */
public class WebhookEventConnectionCgBuilder extends CgTypeBuilder<WebhookEventConnectionCgBuilder> {

    public WebhookEventConnectionCgBuilder() {
        super("WebhookEventConnection");
    }

    /**
     * A list of edges.
     */
    public WebhookEventConnectionCgBuilder edges(Consumer<WebhookEventEdgeCgBuilder> selection) {
        return $_field("edges", new WebhookEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public WebhookEventConnectionCgBuilder edges(WebhookEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public WebhookEventConnectionCgBuilder edges(Consumer<WebhookEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new WebhookEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public WebhookEventConnectionCgBuilder edges(WebhookEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WebhookEventConnectionCgBuilder nodes(Consumer<WebhookEventCgBuilder> selection) {
        return $_field("nodes", new WebhookEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public WebhookEventConnectionCgBuilder nodes(WebhookEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public WebhookEventConnectionCgBuilder nodes(Consumer<WebhookEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new WebhookEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public WebhookEventConnectionCgBuilder nodes(WebhookEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WebhookEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WebhookEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public WebhookEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public WebhookEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
