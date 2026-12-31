package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DeletedNoteCgBuilder extends CgTypeBuilder<DeletedNoteCgBuilder> {

    public DeletedNoteCgBuilder() {
        super("DeletedNote");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeletedNoteCgBuilder $_addAllFields() {
        $_field("discussionId");
        $_field("id");
        $_field("lastDiscussionNote");
        return this;
    }

    /**
     * ID of the discussion for the deleted note.
     */
    public DeletedNoteCgBuilder discussionId() {
        return $_field("discussionId");
    }

    /**
     * ID of the discussion for the deleted note.
     */
    public DeletedNoteCgBuilder discussionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("discussionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the deleted note.
     */
    public DeletedNoteCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the deleted note.
     */
    public DeletedNoteCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether deleted note is the last note in the discussion.
     */
    public DeletedNoteCgBuilder lastDiscussionNote() {
        return $_field("lastDiscussionNote");
    }

    /**
     * Whether deleted note is the last note in the discussion.
     */
    public DeletedNoteCgBuilder lastDiscussionNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDiscussionNote", new CgFieldBuilder.WithoutArgs(), options);
    }
}
