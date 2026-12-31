package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * A closed, inclusive range of two timestamps
 */
public class TimestampRangeCgBuilder extends CgInputBuilder<TimestampRangeCgBuilder> {

    public TimestampRangeCgBuilder() {
        super("TimestampRange");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public TimestampRangeCgBuilder $_addAllFields() {
        $_field("start");
        $_field("end");
        return this;
    }

    /**
     * Start of the range.
     */
    public TimestampRangeCgBuilder start() {
        return $_field("start");
    }

    /**
     * Start of the range.
     */
    public TimestampRangeCgBuilder start(Consumer<CgInputFieldBuilder> options) {
        return $_field("start", options);
    }

    /**
     * End of the range.
     */
    public TimestampRangeCgBuilder end() {
        return $_field("end");
    }

    /**
     * End of the range.
     */
    public TimestampRangeCgBuilder end(Consumer<CgInputFieldBuilder> options) {
        return $_field("end", options);
    }
}
