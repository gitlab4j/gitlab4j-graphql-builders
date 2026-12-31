package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Describes a tag on an incident management timeline event.
 */
public class TimelineEventTagTypeCgBuilder extends CgTypeBuilder<TimelineEventTagTypeCgBuilder> {

    public TimelineEventTagTypeCgBuilder() {
        super("TimelineEventTagType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TimelineEventTagTypeCgBuilder $_addAllFields() {
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * ID of the timeline event tag.
     */
    public TimelineEventTagTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the timeline event tag.
     */
    public TimelineEventTagTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the timeline event tag.
     */
    public TimelineEventTagTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the timeline event tag.
     */
    public TimelineEventTagTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
