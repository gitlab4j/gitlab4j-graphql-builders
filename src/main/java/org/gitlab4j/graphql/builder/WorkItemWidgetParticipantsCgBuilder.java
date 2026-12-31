package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a participants widget
 */
public class WorkItemWidgetParticipantsCgBuilder extends CgTypeBuilder<WorkItemWidgetParticipantsCgBuilder> {

    public WorkItemWidgetParticipantsCgBuilder() {
        super("WorkItemWidgetParticipants");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemWidgetParticipantsCgBuilder $_addAllFields() {
        $_field("type");
        return this;
    }

    /**
     * Participants in the work item.
     */
    public WorkItemWidgetParticipantsCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection);
    }

    /**
     * Participants in the work item.
     */
    public WorkItemWidgetParticipantsCgBuilder participants(UserCoreConnectionCgBuilder selection) {
        return $_field("participants", selection);
    }

    /**
     * Participants in the work item.
     */
    public WorkItemWidgetParticipantsCgBuilder participants(Consumer<UserCoreConnectionCgBuilder> selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", new UserCoreConnectionCgBuilder(), selection, new ParticipantsArgs(), options);
    }

    /**
     * Participants in the work item.
     */
    public WorkItemWidgetParticipantsCgBuilder participants(UserCoreConnectionCgBuilder selection, Consumer<ParticipantsArgs> options) {
        return $_field("participants", selection, new ParticipantsArgs(), options);
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetParticipantsCgBuilder type() {
        return $_field("type");
    }

    /**
     * Widget type.
     */
    public WorkItemWidgetParticipantsCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>participants</code>. The required ones are always parameters of the method.
     */
    public static class ParticipantsArgs extends CgFieldBuilder<ParticipantsArgs> {

        public ParticipantsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ParticipantsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ParticipantsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ParticipantsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ParticipantsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
