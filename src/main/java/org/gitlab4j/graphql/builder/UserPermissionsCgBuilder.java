package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserPermissionsCgBuilder extends CgTypeBuilder<UserPermissionsCgBuilder> {

    public UserPermissionsCgBuilder() {
        super("UserPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserPermissionsCgBuilder $_addAllFields() {
        $_field("createSnippet");
        return this;
    }

    /**
     * If `true`, the user can perform `create_snippet` on this resource
     */
    public UserPermissionsCgBuilder createSnippet() {
        return $_field("createSnippet");
    }

    /**
     * If `true`, the user can perform `create_snippet` on this resource
     */
    public UserPermissionsCgBuilder createSnippet(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSnippet", new CgFieldBuilder.WithoutArgs(), options);
    }
}
