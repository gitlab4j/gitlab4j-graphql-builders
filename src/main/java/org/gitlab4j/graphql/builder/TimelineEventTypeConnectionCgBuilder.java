package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TimelineEventType.
 */
public class TimelineEventTypeConnectionCgBuilder extends CgTypeBuilder<TimelineEventTypeConnectionCgBuilder> {

    public TimelineEventTypeConnectionCgBuilder() {
        super("TimelineEventTypeConnection");
    }

    /**
     * A list of edges.
     */
    public TimelineEventTypeConnectionCgBuilder edges(Consumer<TimelineEventTypeEdgeCgBuilder> selection) {
        return $_field("edges", new TimelineEventTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTypeConnectionCgBuilder edges(TimelineEventTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTypeConnectionCgBuilder edges(Consumer<TimelineEventTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TimelineEventTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTypeConnectionCgBuilder edges(TimelineEventTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTypeConnectionCgBuilder nodes(Consumer<TimelineEventTypeCgBuilder> selection) {
        return $_field("nodes", new TimelineEventTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTypeConnectionCgBuilder nodes(TimelineEventTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTypeConnectionCgBuilder nodes(Consumer<TimelineEventTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TimelineEventTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTypeConnectionCgBuilder nodes(TimelineEventTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
