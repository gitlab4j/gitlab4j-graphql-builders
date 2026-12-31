package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class LabelInterfaceCgBuilder extends CgTypeBuilder<LabelInterfaceCgBuilder> {

    public LabelInterfaceCgBuilder() {
        super("LabelInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public LabelInterfaceCgBuilder $_addAllFields() {
        $_field("color");
        $_field("createdAt");
        $_field("description");
        $_field("textColor");
        $_field("title");
        $_field("updatedAt");
        return this;
    }

    /**
     * Background color of the label.
     */
    public LabelInterfaceCgBuilder color() {
        return $_field("color");
    }

    /**
     * Background color of the label.
     */
    public LabelInterfaceCgBuilder color(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("color", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the label was created.
     */
    public LabelInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * When the label was created.
     */
    public LabelInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the label (Markdown rendered as HTML for caching).
     */
    public LabelInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the label (Markdown rendered as HTML for caching).
     */
    public LabelInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text color of the label.
     */
    public LabelInterfaceCgBuilder textColor() {
        return $_field("textColor");
    }

    /**
     * Text color of the label.
     */
    public LabelInterfaceCgBuilder textColor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("textColor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the label.
     */
    public LabelInterfaceCgBuilder title() {
        return $_field("title");
    }

    /**
     * Content of the label.
     */
    public LabelInterfaceCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * When the label was last updated.
     */
    public LabelInterfaceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * When the label was last updated.
     */
    public LabelInterfaceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    public LabelInterfaceCgBuilder $_onLabel(Consumer<LabelCgBuilder> selection) {
        return $_on(new LabelCgBuilder(), selection);
    }

    public LabelInterfaceCgBuilder $_onLabel(LabelCgBuilder selection) {
        return $_on(selection);
    }
}
