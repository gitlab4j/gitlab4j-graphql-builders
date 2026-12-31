package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TimeTrackingTimelogCategory.
 */
public class TimeTrackingTimelogCategoryConnectionCgBuilder extends CgTypeBuilder<TimeTrackingTimelogCategoryConnectionCgBuilder> {

    public TimeTrackingTimelogCategoryConnectionCgBuilder() {
        super("TimeTrackingTimelogCategoryConnection");
    }

    /**
     * A list of edges.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder edges(Consumer<TimeTrackingTimelogCategoryEdgeCgBuilder> selection) {
        return $_field("edges", new TimeTrackingTimelogCategoryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder edges(TimeTrackingTimelogCategoryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder edges(Consumer<TimeTrackingTimelogCategoryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TimeTrackingTimelogCategoryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder edges(TimeTrackingTimelogCategoryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder nodes(Consumer<TimeTrackingTimelogCategoryCgBuilder> selection) {
        return $_field("nodes", new TimeTrackingTimelogCategoryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder nodes(TimeTrackingTimelogCategoryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder nodes(Consumer<TimeTrackingTimelogCategoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TimeTrackingTimelogCategoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder nodes(TimeTrackingTimelogCategoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimeTrackingTimelogCategoryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
