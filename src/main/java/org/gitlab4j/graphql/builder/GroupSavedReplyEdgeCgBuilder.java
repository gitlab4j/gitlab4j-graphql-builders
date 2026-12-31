package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GroupSavedReplyEdgeCgBuilder extends CgTypeBuilder<GroupSavedReplyEdgeCgBuilder> {

    public GroupSavedReplyEdgeCgBuilder() {
        super("GroupSavedReplyEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSavedReplyEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupSavedReplyEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupSavedReplyEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSavedReplyEdgeCgBuilder node(Consumer<GroupSavedReplyCgBuilder> selection) {
        return $_field("node", new GroupSavedReplyCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSavedReplyEdgeCgBuilder node(GroupSavedReplyCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSavedReplyEdgeCgBuilder node(Consumer<GroupSavedReplyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GroupSavedReplyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSavedReplyEdgeCgBuilder node(GroupSavedReplyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
