package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomEmojiEdgeCgBuilder extends CgTypeBuilder<CustomEmojiEdgeCgBuilder> {

    public CustomEmojiEdgeCgBuilder() {
        super("CustomEmojiEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomEmojiEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomEmojiEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomEmojiEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomEmojiEdgeCgBuilder node(Consumer<CustomEmojiCgBuilder> selection) {
        return $_field("node", new CustomEmojiCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomEmojiEdgeCgBuilder node(CustomEmojiCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomEmojiEdgeCgBuilder node(Consumer<CustomEmojiCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomEmojiCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomEmojiEdgeCgBuilder node(CustomEmojiCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
