package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommentTemplatePathCgBuilder extends CgTypeBuilder<CommentTemplatePathCgBuilder> {

    public CommentTemplatePathCgBuilder() {
        super("CommentTemplatePath");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommentTemplatePathCgBuilder $_addAllFields() {
        $_field("href");
        $_field("text");
        return this;
    }

    /**
     * Path of the comment template.
     */
    public CommentTemplatePathCgBuilder href() {
        return $_field("href");
    }

    /**
     * Path of the comment template.
     */
    public CommentTemplatePathCgBuilder href(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("href", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Text used on the template path.
     */
    public CommentTemplatePathCgBuilder text() {
        return $_field("text");
    }

    /**
     * Text used on the template path.
     */
    public CommentTemplatePathCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }
}
