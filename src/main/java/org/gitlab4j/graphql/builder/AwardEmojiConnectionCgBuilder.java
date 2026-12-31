package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for AwardEmoji.
 */
public class AwardEmojiConnectionCgBuilder extends CgTypeBuilder<AwardEmojiConnectionCgBuilder> {

    public AwardEmojiConnectionCgBuilder() {
        super("AwardEmojiConnection");
    }

    /**
     * A list of edges.
     */
    public AwardEmojiConnectionCgBuilder edges(Consumer<AwardEmojiEdgeCgBuilder> selection) {
        return $_field("edges", new AwardEmojiEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public AwardEmojiConnectionCgBuilder edges(AwardEmojiEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public AwardEmojiConnectionCgBuilder edges(Consumer<AwardEmojiEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new AwardEmojiEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public AwardEmojiConnectionCgBuilder edges(AwardEmojiEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AwardEmojiConnectionCgBuilder nodes(Consumer<AwardEmojiCgBuilder> selection) {
        return $_field("nodes", new AwardEmojiCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public AwardEmojiConnectionCgBuilder nodes(AwardEmojiCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public AwardEmojiConnectionCgBuilder nodes(Consumer<AwardEmojiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new AwardEmojiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public AwardEmojiConnectionCgBuilder nodes(AwardEmojiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AwardEmojiConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AwardEmojiConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public AwardEmojiConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public AwardEmojiConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
