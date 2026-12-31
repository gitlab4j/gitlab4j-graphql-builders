package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A single line of a diff displayed above a diff note.
 */
public class DiffLineCgBuilder extends CgTypeBuilder<DiffLineCgBuilder> {

    public DiffLineCgBuilder() {
        super("DiffLine");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiffLineCgBuilder $_addAllFields() {
        $_field("canReceiveSuggestion");
        $_field("lineCode");
        $_field("newLine");
        $_field("oldLine");
        $_field("richText");
        $_field("text");
        $_field("type");
        return this;
    }

    /**
     * Indicates whether the line can receive a suggestion.
     */
    public DiffLineCgBuilder canReceiveSuggestion() {
        return $_field("canReceiveSuggestion");
    }

    /**
     * Indicates whether the line can receive a suggestion.
     */
    public DiffLineCgBuilder canReceiveSuggestion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canReceiveSuggestion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line code of the diff line.
     */
    public DiffLineCgBuilder lineCode() {
        return $_field("lineCode");
    }

    /**
     * Line code of the diff line.
     */
    public DiffLineCgBuilder lineCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lineCode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number on the HEAD SHA.
     */
    public DiffLineCgBuilder newLine() {
        return $_field("newLine");
    }

    /**
     * Line number on the HEAD SHA.
     */
    public DiffLineCgBuilder newLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("newLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line number on the start SHA.
     */
    public DiffLineCgBuilder oldLine() {
        return $_field("oldLine");
    }

    /**
     * Line number on the start SHA.
     */
    public DiffLineCgBuilder oldLine(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("oldLine", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Syntax-highlighted HTML of the diff line.
     */
    public DiffLineCgBuilder richText() {
        return $_field("richText");
    }

    /**
     * Syntax-highlighted HTML of the diff line.
     */
    public DiffLineCgBuilder richText(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("richText", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Raw text of the diff line, including the leading diff sign.
     */
    public DiffLineCgBuilder text() {
        return $_field("text");
    }

    /**
     * Raw text of the diff line, including the leading diff sign.
     */
    public DiffLineCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the diff line, such as 'new' or 'old'. Null for unchanged context lines.
     */
    public DiffLineCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the diff line, such as 'new' or 'old'. Null for unchanged context lines.
     */
    public DiffLineCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
