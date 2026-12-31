package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EventableCgBuilder extends CgTypeBuilder<EventableCgBuilder> {

    public EventableCgBuilder() {
        super("Eventable");
    }

    /**
     * List of events associated with the object.
     */
    public EventableCgBuilder events(Consumer<EventConnectionCgBuilder> selection) {
        return $_field("events", new EventConnectionCgBuilder(), selection);
    }

    /**
     * List of events associated with the object.
     */
    public EventableCgBuilder events(EventConnectionCgBuilder selection) {
        return $_field("events", selection);
    }

    /**
     * List of events associated with the object.
     */
    public EventableCgBuilder events(Consumer<EventConnectionCgBuilder> selection, Consumer<EventsArgs> options) {
        return $_field("events", new EventConnectionCgBuilder(), selection, new EventsArgs(), options);
    }

    /**
     * List of events associated with the object.
     */
    public EventableCgBuilder events(EventConnectionCgBuilder selection, Consumer<EventsArgs> options) {
        return $_field("events", selection, new EventsArgs(), options);
    }

    public EventableCgBuilder $_onBoardEpic(Consumer<BoardEpicCgBuilder> selection) {
        return $_on(new BoardEpicCgBuilder(), selection);
    }

    public EventableCgBuilder $_onBoardEpic(BoardEpicCgBuilder selection) {
        return $_on(selection);
    }

    public EventableCgBuilder $_onEpic(Consumer<EpicCgBuilder> selection) {
        return $_on(new EpicCgBuilder(), selection);
    }

    public EventableCgBuilder $_onEpic(EpicCgBuilder selection) {
        return $_on(selection);
    }

    /**
     * Arguments of <code>events</code>. The required ones are always parameters of the method.
     */
    public static class EventsArgs extends CgFieldBuilder<EventsArgs> {

        public EventsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EventsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EventsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EventsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EventsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
