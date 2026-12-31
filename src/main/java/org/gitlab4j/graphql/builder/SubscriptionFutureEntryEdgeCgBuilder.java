package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class SubscriptionFutureEntryEdgeCgBuilder extends CgTypeBuilder<SubscriptionFutureEntryEdgeCgBuilder> {

    public SubscriptionFutureEntryEdgeCgBuilder() {
        super("SubscriptionFutureEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SubscriptionFutureEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public SubscriptionFutureEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public SubscriptionFutureEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SubscriptionFutureEntryEdgeCgBuilder node(Consumer<SubscriptionFutureEntryCgBuilder> selection) {
        return $_field("node", new SubscriptionFutureEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SubscriptionFutureEntryEdgeCgBuilder node(SubscriptionFutureEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public SubscriptionFutureEntryEdgeCgBuilder node(Consumer<SubscriptionFutureEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new SubscriptionFutureEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public SubscriptionFutureEntryEdgeCgBuilder node(SubscriptionFutureEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
