package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DiscussionPermissionsCgBuilder extends CgTypeBuilder<DiscussionPermissionsCgBuilder> {

    public DiscussionPermissionsCgBuilder() {
        super("DiscussionPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DiscussionPermissionsCgBuilder $_addAllFields() {
        $_field("resolveNote");
        return this;
    }

    /**
     * If `true`, the user can perform `resolve_note` on this resource
     */
    public DiscussionPermissionsCgBuilder resolveNote() {
        return $_field("resolveNote");
    }

    /**
     * If `true`, the user can perform `resolve_note` on this resource
     */
    public DiscussionPermissionsCgBuilder resolveNote(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolveNote", new CgFieldBuilder.WithoutArgs(), options);
    }
}
