package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TimeTrackingTimelogCategoryEdgeCgBuilder extends CgTypeBuilder<TimeTrackingTimelogCategoryEdgeCgBuilder> {

    public TimeTrackingTimelogCategoryEdgeCgBuilder() {
        super("TimeTrackingTimelogCategoryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder node(Consumer<TimeTrackingTimelogCategoryCgBuilder> selection) {
        return $_field("node", new TimeTrackingTimelogCategoryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder node(TimeTrackingTimelogCategoryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder node(Consumer<TimeTrackingTimelogCategoryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TimeTrackingTimelogCategoryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TimeTrackingTimelogCategoryEdgeCgBuilder node(TimeTrackingTimelogCategoryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
