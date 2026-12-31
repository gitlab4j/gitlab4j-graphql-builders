package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Defines which user roles, users, or groups can unprotect a protected branch.
 */
public class UnprotectAccessLevelCgBuilder extends CgTypeBuilder<UnprotectAccessLevelCgBuilder> {

    public UnprotectAccessLevelCgBuilder() {
        super("UnprotectAccessLevel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UnprotectAccessLevelCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("accessLevelDescription");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public UnprotectAccessLevelCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * GitLab::Access level.
     */
    public UnprotectAccessLevelCgBuilder accessLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human readable representation for the access level.
     */
    public UnprotectAccessLevelCgBuilder accessLevelDescription() {
        return $_field("accessLevelDescription");
    }

    /**
     * Human readable representation for the access level.
     */
    public UnprotectAccessLevelCgBuilder accessLevelDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevelDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder group(Consumer<AccessLevelGroupCgBuilder> selection) {
        return $_field("group", new AccessLevelGroupCgBuilder(), selection);
    }

    /**
     * Group associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder group(AccessLevelGroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder group(Consumer<AccessLevelGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new AccessLevelGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder group(AccessLevelGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom role associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Custom role associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder memberRole(MemberRoleCgBuilder selection) {
        return $_field("memberRole", selection);
    }

    /**
     * Custom role associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom role associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder memberRole(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection);
    }

    /**
     * User associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder user(AccessLevelUserCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the access level.
     */
    public UnprotectAccessLevelCgBuilder user(AccessLevelUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
