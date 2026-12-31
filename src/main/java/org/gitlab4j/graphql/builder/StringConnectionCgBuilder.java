package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for String.
 */
public class StringConnectionCgBuilder extends CgTypeBuilder<StringConnectionCgBuilder> {

    public StringConnectionCgBuilder() {
        super("StringConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public StringConnectionCgBuilder $_addAllFields() {
        $_field("nodes");
        return this;
    }

    /**
     * A list of edges.
     */
    public StringConnectionCgBuilder edges(Consumer<StringEdgeCgBuilder> selection) {
        return $_field("edges", new StringEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public StringConnectionCgBuilder edges(StringEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public StringConnectionCgBuilder edges(Consumer<StringEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new StringEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public StringConnectionCgBuilder edges(StringEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public StringConnectionCgBuilder nodes() {
        return $_field("nodes");
    }

    /**
     * A list of nodes.
     */
    public StringConnectionCgBuilder nodes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public StringConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public StringConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public StringConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public StringConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
