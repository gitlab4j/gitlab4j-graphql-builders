package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Link between a GitLab Duo Agent Platform session and a note.
 */
public class DuoWorkflowNoteLinkCgBuilder extends CgTypeBuilder<DuoWorkflowNoteLinkCgBuilder> {

    public DuoWorkflowNoteLinkCgBuilder() {
        super("DuoWorkflowNoteLink");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DuoWorkflowNoteLinkCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("linkType");
        return this;
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowNoteLinkCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the link was created.
     */
    public DuoWorkflowNoteLinkCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * How the note relates to the session.
     */
    public DuoWorkflowNoteLinkCgBuilder linkType() {
        return $_field("linkType");
    }

    /**
     * How the note relates to the session.
     */
    public DuoWorkflowNoteLinkCgBuilder linkType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("linkType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked note.
     */
    public DuoWorkflowNoteLinkCgBuilder note(Consumer<NoteCgBuilder> selection) {
        return $_field("note", new NoteCgBuilder(), selection);
    }

    /**
     * Linked note.
     */
    public DuoWorkflowNoteLinkCgBuilder note(NoteCgBuilder selection) {
        return $_field("note", selection);
    }

    /**
     * Linked note.
     */
    public DuoWorkflowNoteLinkCgBuilder note(Consumer<NoteCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", new NoteCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked note.
     */
    public DuoWorkflowNoteLinkCgBuilder note(NoteCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("note", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowNoteLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowNoteLinkCgBuilder workflow(DuoWorkflowCgBuilder selection) {
        return $_field("workflow", selection);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowNoteLinkCgBuilder workflow(Consumer<DuoWorkflowCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", new DuoWorkflowCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linked GitLab Duo Agent Platform session.
     */
    public DuoWorkflowNoteLinkCgBuilder workflow(DuoWorkflowCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workflow", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
