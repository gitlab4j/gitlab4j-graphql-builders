package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Label event on a merge request.
 */
public class MergeRequestResourceLabelEventCgBuilder extends CgTypeBuilder<MergeRequestResourceLabelEventCgBuilder> {

    public MergeRequestResourceLabelEventCgBuilder() {
        super("MergeRequestResourceLabelEvent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestResourceLabelEventCgBuilder $_addAllFields() {
        $_field("action");
        $_field("createdAt");
        $_field("id");
        return this;
    }

    /**
     * Action of the label event.
     */
    public MergeRequestResourceLabelEventCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action of the label event.
     */
    public MergeRequestResourceLabelEventCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the label event was created.
     */
    public MergeRequestResourceLabelEventCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the label event was created.
     */
    public MergeRequestResourceLabelEventCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the label event.
     */
    public MergeRequestResourceLabelEventCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the label event.
     */
    public MergeRequestResourceLabelEventCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with the event. Null if the label was deleted.
     */
    public MergeRequestResourceLabelEventCgBuilder label(Consumer<LabelCgBuilder> selection) {
        return $_field("label", new LabelCgBuilder(), selection);
    }

    /**
     * Label associated with the event. Null if the label was deleted.
     */
    public MergeRequestResourceLabelEventCgBuilder label(LabelCgBuilder selection) {
        return $_field("label", selection);
    }

    /**
     * Label associated with the event. Null if the label was deleted.
     */
    public MergeRequestResourceLabelEventCgBuilder label(Consumer<LabelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new LabelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Label associated with the event. Null if the label was deleted.
     */
    public MergeRequestResourceLabelEventCgBuilder label(LabelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the event.
     */
    public MergeRequestResourceLabelEventCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who triggered the event.
     */
    public MergeRequestResourceLabelEventCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who triggered the event.
     */
    public MergeRequestResourceLabelEventCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who triggered the event.
     */
    public MergeRequestResourceLabelEventCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
