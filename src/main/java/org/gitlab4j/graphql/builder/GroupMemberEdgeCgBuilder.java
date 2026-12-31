package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GroupMemberEdgeCgBuilder extends CgTypeBuilder<GroupMemberEdgeCgBuilder> {

    public GroupMemberEdgeCgBuilder() {
        super("GroupMemberEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupMemberEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupMemberEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupMemberEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupMemberEdgeCgBuilder node(Consumer<GroupMemberCgBuilder> selection) {
        return $_field("node", new GroupMemberCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupMemberEdgeCgBuilder node(GroupMemberCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupMemberEdgeCgBuilder node(Consumer<GroupMemberCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GroupMemberCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupMemberEdgeCgBuilder node(GroupMemberCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
