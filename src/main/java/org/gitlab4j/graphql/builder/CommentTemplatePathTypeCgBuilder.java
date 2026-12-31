package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CommentTemplatePathTypeCgBuilder extends CgTypeBuilder<CommentTemplatePathTypeCgBuilder> {

    public CommentTemplatePathTypeCgBuilder() {
        super("CommentTemplatePathType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CommentTemplatePathTypeCgBuilder $_addAllFields() {
        $_field("href");
        $_field("text");
        return this;
    }

    /**
     * Management link to the comment template.
     */
    public CommentTemplatePathTypeCgBuilder href() {
        return $_field("href");
    }

    /**
     * Management link to the comment template.
     */
    public CommentTemplatePathTypeCgBuilder href(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("href", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the comment template scope.
     */
    public CommentTemplatePathTypeCgBuilder text() {
        return $_field("text");
    }

    /**
     * Name of the comment template scope.
     */
    public CommentTemplatePathTypeCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }
}
