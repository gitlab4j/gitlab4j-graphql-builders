package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TimelineEventTagTypeEdgeCgBuilder extends CgTypeBuilder<TimelineEventTagTypeEdgeCgBuilder> {

    public TimelineEventTagTypeEdgeCgBuilder() {
        super("TimelineEventTagTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelineEventTagTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TimelineEventTagTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TimelineEventTagTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTagTypeEdgeCgBuilder node(Consumer<TimelineEventTagTypeCgBuilder> selection) {
        return $_field("node", new TimelineEventTagTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTagTypeEdgeCgBuilder node(TimelineEventTagTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTagTypeEdgeCgBuilder node(Consumer<TimelineEventTagTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TimelineEventTagTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimelineEventTagTypeEdgeCgBuilder node(TimelineEventTagTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
