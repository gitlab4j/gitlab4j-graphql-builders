package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RecentlyViewedItemCgBuilder extends CgTypeBuilder<RecentlyViewedItemCgBuilder> {

    public RecentlyViewedItemCgBuilder() {
        super("RecentlyViewedItem");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RecentlyViewedItemCgBuilder $_addAllFields() {
        $_field("viewedAt");
        return this;
    }

    /**
     * Recently viewed item.
     */
    public RecentlyViewedItemCgBuilder item(Consumer<RecentlyViewedItemUnionCgBuilder> selection) {
        return $_field("item", new RecentlyViewedItemUnionCgBuilder(), selection);
    }

    /**
     * Recently viewed item.
     */
    public RecentlyViewedItemCgBuilder item(RecentlyViewedItemUnionCgBuilder selection) {
        return $_field("item", selection);
    }

    /**
     * Recently viewed item.
     */
    public RecentlyViewedItemCgBuilder item(Consumer<RecentlyViewedItemUnionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", new RecentlyViewedItemUnionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Recently viewed item.
     */
    public RecentlyViewedItemCgBuilder item(RecentlyViewedItemUnionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("item", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the item was last viewed.
     */
    public RecentlyViewedItemCgBuilder viewedAt() {
        return $_field("viewedAt");
    }

    /**
     * When the item was last viewed.
     */
    public RecentlyViewedItemCgBuilder viewedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("viewedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
