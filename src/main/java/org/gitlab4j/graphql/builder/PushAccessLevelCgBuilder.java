package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Defines which user roles, users, or groups can push to a protected branch.
 */
public class PushAccessLevelCgBuilder extends CgTypeBuilder<PushAccessLevelCgBuilder> {

    public PushAccessLevelCgBuilder() {
        super("PushAccessLevel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PushAccessLevelCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("accessLevelDescription");
        return this;
    }

    /**
     * GitLab::Access level.
     */
    public PushAccessLevelCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * GitLab::Access level.
     */
    public PushAccessLevelCgBuilder accessLevel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Human readable representation for the access level.
     */
    public PushAccessLevelCgBuilder accessLevelDescription() {
        return $_field("accessLevelDescription");
    }

    /**
     * Human readable representation for the access level.
     */
    public PushAccessLevelCgBuilder accessLevelDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("accessLevelDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelCgBuilder deployKey(Consumer<AccessLevelDeployKeyCgBuilder> selection) {
        return $_field("deployKey", new AccessLevelDeployKeyCgBuilder(), selection);
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelCgBuilder deployKey(AccessLevelDeployKeyCgBuilder selection) {
        return $_field("deployKey", selection);
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelCgBuilder deployKey(Consumer<AccessLevelDeployKeyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deployKey", new AccessLevelDeployKeyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelCgBuilder deployKey(AccessLevelDeployKeyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deployKey", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelCgBuilder group(Consumer<AccessLevelGroupCgBuilder> selection) {
        return $_field("group", new AccessLevelGroupCgBuilder(), selection);
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelCgBuilder group(AccessLevelGroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelCgBuilder group(Consumer<AccessLevelGroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new AccessLevelGroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelCgBuilder group(AccessLevelGroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom role associated with the access level.
     */
    public PushAccessLevelCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection);
    }

    /**
     * Custom role associated with the access level.
     */
    public PushAccessLevelCgBuilder memberRole(MemberRoleCgBuilder selection) {
        return $_field("memberRole", selection);
    }

    /**
     * Custom role associated with the access level.
     */
    public PushAccessLevelCgBuilder memberRole(Consumer<MemberRoleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", new MemberRoleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Custom role associated with the access level.
     */
    public PushAccessLevelCgBuilder memberRole(MemberRoleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memberRole", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection);
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelCgBuilder user(AccessLevelUserCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelCgBuilder user(Consumer<AccessLevelUserCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new AccessLevelUserCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelCgBuilder user(AccessLevelUserCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
