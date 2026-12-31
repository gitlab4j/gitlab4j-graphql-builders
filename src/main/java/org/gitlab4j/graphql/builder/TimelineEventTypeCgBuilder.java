package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes an incident management timeline event
 */
public class TimelineEventTypeCgBuilder extends CgTypeBuilder<TimelineEventTypeCgBuilder> {

    public TimelineEventTypeCgBuilder() {
        super("TimelineEventType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelineEventTypeCgBuilder $_addAllFields() {
        $_field("action");
        $_field("createdAt");
        $_field("editable");
        $_field("id");
        $_field("note");
        $_field("noteHtml");
        $_field("occurredAt");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates the timeline event icon.
     */
    public TimelineEventTypeCgBuilder action() {
        return $_field("action");
    }

    /**
     * Indicates the timeline event icon.
     */
    public TimelineEventTypeCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the timeline event.
     */
    public TimelineEventTypeCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the timeline event.
     */
    public TimelineEventTypeCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the timeline event.
     */
    public TimelineEventTypeCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the timeline event.
     */
    public TimelineEventTypeCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the event created.
     */
    public TimelineEventTypeCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the event created.
     */
    public TimelineEventTypeCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the timeline event is editable.
     */
    public TimelineEventTypeCgBuilder editable() {
        return $_field("editable");
    }

    /**
     * Indicates the timeline event is editable.
     */
    public TimelineEventTypeCgBuilder editable(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("editable", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the timeline event.
     */
    public TimelineEventTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the timeline event.
     */
    public TimelineEventTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident of the timeline event.
     */
    public TimelineEventTypeCgBuilder incident(Consumer<IssueCgBuilder> selection) {
        return $_field("incident", new IssueCgBuilder(), selection);
    }

    /**
     * Incident of the timeline event.
     */
    public TimelineEventTypeCgBuilder incident(IssueCgBuilder selection) {
        return $_field("incident", selection);
    }

    /**
     * Incident of the timeline event.
     */
    public TimelineEventTypeCgBuilder incident(Consumer<IssueCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incident", new IssueCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Incident of the timeline event.
     */
    public TimelineEventTypeCgBuilder incident(IssueCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("incident", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text note of the timeline event.
     */
    public TimelineEventTypeCgBuilder note() {
        return $_field("note");
    }

    /**
     * Text note of the timeline event.
     */
    public TimelineEventTypeCgBuilder note(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML note of the timeline event.
     */
    public TimelineEventTypeCgBuilder noteHtml() {
        return $_field("noteHtml");
    }

    /**
     * HTML note of the timeline event.
     */
    public TimelineEventTypeCgBuilder noteHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("noteHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the event occurred.
     */
    public TimelineEventTypeCgBuilder occurredAt() {
        return $_field("occurredAt");
    }

    /**
     * Timestamp when the event occurred.
     */
    public TimelineEventTypeCgBuilder occurredAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("occurredAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note from which the timeline event was created.
     */
    public TimelineEventTypeCgBuilder promotedFromNote(Consumer<NoteCgBuilder> selection) {
        return $_field("promotedFromNote", new NoteCgBuilder(), selection);
    }

    /**
     * Note from which the timeline event was created.
     */
    public TimelineEventTypeCgBuilder promotedFromNote(NoteCgBuilder selection) {
        return $_field("promotedFromNote", selection);
    }

    /**
     * Note from which the timeline event was created.
     */
    public TimelineEventTypeCgBuilder promotedFromNote(Consumer<NoteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("promotedFromNote", new NoteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Note from which the timeline event was created.
     */
    public TimelineEventTypeCgBuilder promotedFromNote(NoteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("promotedFromNote", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tags for the incident timeline event.
     */
    public TimelineEventTypeCgBuilder timelineEventTags(Consumer<TimelineEventTagTypeConnectionCgBuilder> selection) {
        return $_field("timelineEventTags", new TimelineEventTagTypeConnectionCgBuilder(), selection);
    }

    /**
     * Tags for the incident timeline event.
     */
    public TimelineEventTypeCgBuilder timelineEventTags(TimelineEventTagTypeConnectionCgBuilder selection) {
        return $_field("timelineEventTags", selection);
    }

    /**
     * Tags for the incident timeline event.
     */
    public TimelineEventTypeCgBuilder timelineEventTags(Consumer<TimelineEventTagTypeConnectionCgBuilder> selection, Consumer<TimelineEventTagsArgs> options) {
        return $_field("timelineEventTags", new TimelineEventTagTypeConnectionCgBuilder(), selection, new TimelineEventTagsArgs(), options);
    }

    /**
     * Tags for the incident timeline event.
     */
    public TimelineEventTypeCgBuilder timelineEventTags(TimelineEventTagTypeConnectionCgBuilder selection, Consumer<TimelineEventTagsArgs> options) {
        return $_field("timelineEventTags", selection, new TimelineEventTagsArgs(), options);
    }

    /**
     * Timestamp when the event updated.
     */
    public TimelineEventTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the event updated.
     */
    public TimelineEventTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that updated the timeline event.
     */
    public TimelineEventTypeCgBuilder updatedByUser(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedByUser", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that updated the timeline event.
     */
    public TimelineEventTypeCgBuilder updatedByUser(UserCoreCgBuilder selection) {
        return $_field("updatedByUser", selection);
    }

    /**
     * User that updated the timeline event.
     */
    public TimelineEventTypeCgBuilder updatedByUser(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedByUser", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that updated the timeline event.
     */
    public TimelineEventTypeCgBuilder updatedByUser(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedByUser", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>timelineEventTags</code>. The required ones are always parameters of the method.
     */
    public static class TimelineEventTagsArgs extends CgFieldBuilder<TimelineEventTagsArgs> {

        public TimelineEventTagsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelineEventTagsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public TimelineEventTagsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelineEventTagsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public TimelineEventTagsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelineEventTagsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public TimelineEventTagsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelineEventTagsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public TimelineEventTagsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
