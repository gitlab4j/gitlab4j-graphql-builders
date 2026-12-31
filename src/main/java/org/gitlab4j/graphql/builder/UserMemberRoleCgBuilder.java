package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class UserMemberRoleCgBuilder extends CgTypeBuilder<UserMemberRoleCgBuilder> {

    public UserMemberRoleCgBuilder() {
        super("UserMemberRole");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UserMemberRoleCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Global ID of the user member role association.
     */
    public UserMemberRoleCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the user member role association.
     */
    public UserMemberRoleCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Member Role to which the user belongs.
     */
    public UserMemberRoleCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Member Role to which the user belongs.
     */
    public UserMemberRoleCgBuilder memberRole(MemberRoleCgBuilder selection) {
        return $_field("memberRole", selection);
    }

    /**
     * Member Role to which the user belongs.
     */
    public UserMemberRoleCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Member Role to which the user belongs.
     */
    public UserMemberRoleCgBuilder memberRole(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to which the member role belongs.
     */
    public UserMemberRoleCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User to which the member role belongs.
     */
    public UserMemberRoleCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User to which the member role belongs.
     */
    public UserMemberRoleCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User to which the member role belongs.
     */
    public UserMemberRoleCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
