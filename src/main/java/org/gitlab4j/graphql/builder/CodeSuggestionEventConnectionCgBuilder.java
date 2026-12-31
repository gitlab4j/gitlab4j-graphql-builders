package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for CodeSuggestionEvent.
 */
public class CodeSuggestionEventConnectionCgBuilder extends CgTypeBuilder<CodeSuggestionEventConnectionCgBuilder> {

    public CodeSuggestionEventConnectionCgBuilder() {
        super("CodeSuggestionEventConnection");
    }

    /**
     * A list of edges.
     */
    public CodeSuggestionEventConnectionCgBuilder edges(Consumer<CodeSuggestionEventEdgeCgBuilder> selection) {
        return $_field("edges", new CodeSuggestionEventEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public CodeSuggestionEventConnectionCgBuilder edges(CodeSuggestionEventEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public CodeSuggestionEventConnectionCgBuilder edges(Consumer<CodeSuggestionEventEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new CodeSuggestionEventEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public CodeSuggestionEventConnectionCgBuilder edges(CodeSuggestionEventEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CodeSuggestionEventConnectionCgBuilder nodes(Consumer<CodeSuggestionEventCgBuilder> selection) {
        return $_field("nodes", new CodeSuggestionEventCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public CodeSuggestionEventConnectionCgBuilder nodes(CodeSuggestionEventCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public CodeSuggestionEventConnectionCgBuilder nodes(Consumer<CodeSuggestionEventCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CodeSuggestionEventCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public CodeSuggestionEventConnectionCgBuilder nodes(CodeSuggestionEventCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeSuggestionEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeSuggestionEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeSuggestionEventConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public CodeSuggestionEventConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
