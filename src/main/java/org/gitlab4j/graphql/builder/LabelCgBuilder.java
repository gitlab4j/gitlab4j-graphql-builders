package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LabelCgBuilder extends CgTypeBuilder<LabelCgBuilder> {

    public LabelCgBuilder() {
        super("Label");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LabelCgBuilder $_addAllFields() {
        $_field("archived");
        $_field("color");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("id");
        $_field("lockOnMerge");
        $_field("textColor");
        $_field("title");
        $_field("updatedAt");
        return this;
    }

    /**
     * Indicates the label is archived.
     */
    public LabelCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Indicates the label is archived.
     */
    public LabelCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Background color of the label.
     */
    public LabelCgBuilder color() {
        return $_field("color");
    }

    /**
     * Background color of the label.
     */
    public LabelCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the label was created.
     */
    public LabelCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the label was created.
     */
    public LabelCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the label (Markdown rendered as HTML for caching).
     */
    public LabelCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the label (Markdown rendered as HTML for caching).
     */
    public LabelCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public LabelCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public LabelCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the label.
     */
    public LabelCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the label.
     */
    public LabelCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates this label is locked for merge requests that have been merged.
     */
    public LabelCgBuilder lockOnMerge() {
        return $_field("lockOnMerge");
    }

    /**
     * Indicates this label is locked for merge requests that have been merged.
     */
    public LabelCgBuilder lockOnMerge(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockOnMerge", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text color of the label.
     */
    public LabelCgBuilder textColor() {
        return $_field("textColor");
    }

    /**
     * Text color of the label.
     */
    public LabelCgBuilder textColor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("textColor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the label.
     */
    public LabelCgBuilder title() {
        return $_field("title");
    }

    /**
     * Content of the label.
     */
    public LabelCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the label was last updated.
     */
    public LabelCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the label was last updated.
     */
    public LabelCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
