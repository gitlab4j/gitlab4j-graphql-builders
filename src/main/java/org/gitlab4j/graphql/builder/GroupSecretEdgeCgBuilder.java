package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GroupSecretEdgeCgBuilder extends CgTypeBuilder<GroupSecretEdgeCgBuilder> {

    public GroupSecretEdgeCgBuilder() {
        super("GroupSecretEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupSecretEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupSecretEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupSecretEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSecretEdgeCgBuilder node(Consumer<GroupSecretCgBuilder> selection) {
        return $_field("node", new GroupSecretCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSecretEdgeCgBuilder node(GroupSecretCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSecretEdgeCgBuilder node(Consumer<GroupSecretCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GroupSecretCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupSecretEdgeCgBuilder node(GroupSecretCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
