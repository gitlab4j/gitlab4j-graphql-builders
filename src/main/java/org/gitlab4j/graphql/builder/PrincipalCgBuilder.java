package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Representation of who is provided access to. For eg: User/Role/MemberRole.
 */
public class PrincipalCgBuilder extends CgTypeBuilder<PrincipalCgBuilder> {

    public PrincipalCgBuilder() {
        super("Principal");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PrincipalCgBuilder $_addAllFields() {
        $_field("id");
        $_field("type");
        $_field("userRoleId");
        return this;
    }

    /**
     * ID of the principal (User, MemberRole, Role).
     */
    public PrincipalCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the principal (User, MemberRole, Role).
     */
    public PrincipalCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the principal (User, MemberRole, Role).
     */
    public PrincipalCgBuilder type() {
        return $_field("type");
    }

    /**
     * Name of the principal (User, MemberRole, Role).
     */
    public PrincipalCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who is provided access to.
     */
    public PrincipalCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who is provided access to.
     */
    public PrincipalCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User who is provided access to.
     */
    public PrincipalCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who is provided access to.
     */
    public PrincipalCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * RoleID of the user.
     */
    public PrincipalCgBuilder userRoleId() {
        return $_field("userRoleId");
    }

    /**
     * RoleID of the user.
     */
    public PrincipalCgBuilder userRoleId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userRoleId", new CgFieldBuilder.WithoutArgs(), options);
    }
}
