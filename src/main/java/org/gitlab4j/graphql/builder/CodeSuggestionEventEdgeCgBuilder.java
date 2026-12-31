package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CodeSuggestionEventEdgeCgBuilder extends CgTypeBuilder<CodeSuggestionEventEdgeCgBuilder> {

    public CodeSuggestionEventEdgeCgBuilder() {
        super("CodeSuggestionEventEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeSuggestionEventEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CodeSuggestionEventEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CodeSuggestionEventEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeSuggestionEventEdgeCgBuilder node(Consumer<CodeSuggestionEventCgBuilder> selection) {
        return $_field("node", new CodeSuggestionEventCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeSuggestionEventEdgeCgBuilder node(CodeSuggestionEventCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeSuggestionEventEdgeCgBuilder node(Consumer<CodeSuggestionEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CodeSuggestionEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CodeSuggestionEventEdgeCgBuilder node(CodeSuggestionEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
