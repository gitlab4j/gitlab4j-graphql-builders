package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * A time-frame defined as a closed inclusive range of two dates
 */
public class TimeframeCgBuilder extends CgInputBuilder<TimeframeCgBuilder> {

    public TimeframeCgBuilder() {
        super("Timeframe");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public TimeframeCgBuilder $_addAllFields() {
        $_field("start");
        $_field("end");
        return this;
    }

    /**
     * Start of the range.
     */
    public TimeframeCgBuilder start() {
        return $_field("start");
    }

    /**
     * Start of the range.
     */
    public TimeframeCgBuilder start(Consumer<CgInputFieldBuilder> options) {
        return $_field("start", options);
    }

    /**
     * End of the range.
     */
    public TimeframeCgBuilder end() {
        return $_field("end");
    }

    /**
     * End of the range.
     */
    public TimeframeCgBuilder end(Consumer<CgInputFieldBuilder> options) {
        return $_field("end", options);
    }
}
