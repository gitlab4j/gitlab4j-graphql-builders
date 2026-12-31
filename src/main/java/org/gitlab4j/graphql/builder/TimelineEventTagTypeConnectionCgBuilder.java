package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for TimelineEventTagType.
 */
public class TimelineEventTagTypeConnectionCgBuilder extends CgTypeBuilder<TimelineEventTagTypeConnectionCgBuilder> {

    public TimelineEventTagTypeConnectionCgBuilder() {
        super("TimelineEventTagTypeConnection");
    }

    /**
     * A list of edges.
     */
    public TimelineEventTagTypeConnectionCgBuilder edges(Consumer<TimelineEventTagTypeEdgeCgBuilder> selection) {
        return $_field("edges", new TimelineEventTagTypeEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTagTypeConnectionCgBuilder edges(TimelineEventTagTypeEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTagTypeConnectionCgBuilder edges(Consumer<TimelineEventTagTypeEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new TimelineEventTagTypeEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public TimelineEventTagTypeConnectionCgBuilder edges(TimelineEventTagTypeEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTagTypeConnectionCgBuilder nodes(Consumer<TimelineEventTagTypeCgBuilder> selection) {
        return $_field("nodes", new TimelineEventTagTypeCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTagTypeConnectionCgBuilder nodes(TimelineEventTagTypeCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTagTypeConnectionCgBuilder nodes(Consumer<TimelineEventTagTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new TimelineEventTagTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public TimelineEventTagTypeConnectionCgBuilder nodes(TimelineEventTagTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTagTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTagTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTagTypeConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public TimelineEventTagTypeConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
