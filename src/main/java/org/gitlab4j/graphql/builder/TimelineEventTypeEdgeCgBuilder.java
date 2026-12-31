package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TimelineEventTypeEdgeCgBuilder extends CgTypeBuilder<TimelineEventTypeEdgeCgBuilder> {

    public TimelineEventTypeEdgeCgBuilder() {
        super("TimelineEventTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelineEventTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TimelineEventTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TimelineEventTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTypeEdgeCgBuilder node(Consumer<TimelineEventTypeCgBuilder> selection) {
        return $_field("node", new TimelineEventTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTypeEdgeCgBuilder node(TimelineEventTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTypeEdgeCgBuilder node(Consumer<TimelineEventTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TimelineEventTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTypeEdgeCgBuilder node(TimelineEventTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
