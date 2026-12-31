package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for Suggestion.
 */
public class SuggestionConnectionCgBuilder extends CgTypeBuilder<SuggestionConnectionCgBuilder> {

    public SuggestionConnectionCgBuilder() {
        super("SuggestionConnection");
    }

    /**
     * A list of edges.
     */
    public SuggestionConnectionCgBuilder edges(Consumer<SuggestionEdgeCgBuilder> selection) {
        return $_field("edges", new SuggestionEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public SuggestionConnectionCgBuilder edges(SuggestionEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public SuggestionConnectionCgBuilder edges(Consumer<SuggestionEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new SuggestionEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public SuggestionConnectionCgBuilder edges(SuggestionEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SuggestionConnectionCgBuilder nodes(Consumer<SuggestionCgBuilder> selection) {
        return $_field("nodes", new SuggestionCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public SuggestionConnectionCgBuilder nodes(SuggestionCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public SuggestionConnectionCgBuilder nodes(Consumer<SuggestionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new SuggestionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public SuggestionConnectionCgBuilder nodes(SuggestionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SuggestionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SuggestionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public SuggestionConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public SuggestionConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
