package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for SubscriptionFutureEntry.
 */
public class SubscriptionFutureEntryConnectionCgBuilder extends CgTypeBuilder<SubscriptionFutureEntryConnectionCgBuilder> {

    public SubscriptionFutureEntryConnectionCgBuilder() {
        super("SubscriptionFutureEntryConnection");
    }

    /**
     * A list of edges.
     */
    public SubscriptionFutureEntryConnectionCgBuilder edges(Consumer<SubscriptionFutureEntryEdgeCgBuilder> selection) {
        return $_field("edges", new SubscriptionFutureEntryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SubscriptionFutureEntryConnectionCgBuilder edges(SubscriptionFutureEntryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SubscriptionFutureEntryConnectionCgBuilder edges(Consumer<SubscriptionFutureEntryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SubscriptionFutureEntryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SubscriptionFutureEntryConnectionCgBuilder edges(SubscriptionFutureEntryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SubscriptionFutureEntryConnectionCgBuilder nodes(Consumer<SubscriptionFutureEntryCgBuilder> selection) {
        return $_field("nodes", new SubscriptionFutureEntryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SubscriptionFutureEntryConnectionCgBuilder nodes(SubscriptionFutureEntryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SubscriptionFutureEntryConnectionCgBuilder nodes(Consumer<SubscriptionFutureEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SubscriptionFutureEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SubscriptionFutureEntryConnectionCgBuilder nodes(SubscriptionFutureEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SubscriptionFutureEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SubscriptionFutureEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SubscriptionFutureEntryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SubscriptionFutureEntryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
