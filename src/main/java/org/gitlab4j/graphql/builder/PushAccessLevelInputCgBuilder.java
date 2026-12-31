package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Defines which user roles, users, deploy keys, or groups can push to a protected branch.
 */
public class PushAccessLevelInputCgBuilder extends CgInputBuilder<PushAccessLevelInputCgBuilder> {

    public PushAccessLevelInputCgBuilder() {
        super("PushAccessLevelInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public PushAccessLevelInputCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("userId");
        $_field("groupId");
        $_field("memberRoleId");
        $_field("deployKeyId");
        return this;
    }

    /**
     * Access level allowed to perform action.
     */
    public PushAccessLevelInputCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * Access level allowed to perform action.
     */
    public PushAccessLevelInputCgBuilder accessLevel(Consumer<CgInputFieldBuilder> options) {
        return $_field("accessLevel", options);
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelInputCgBuilder userId() {
        return $_field("userId");
    }

    /**
     * User associated with the access level.
     */
    public PushAccessLevelInputCgBuilder userId(Consumer<CgInputFieldBuilder> options) {
        return $_field("userId", options);
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelInputCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * Group associated with the access level.
     */
    public PushAccessLevelInputCgBuilder groupId(Consumer<CgInputFieldBuilder> options) {
        return $_field("groupId", options);
    }

    /**
     * Custom member role associated with the access level.
     */
    public PushAccessLevelInputCgBuilder memberRoleId() {
        return $_field("memberRoleId");
    }

    /**
     * Custom member role associated with the access level.
     */
    public PushAccessLevelInputCgBuilder memberRoleId(Consumer<CgInputFieldBuilder> options) {
        return $_field("memberRoleId", options);
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelInputCgBuilder deployKeyId() {
        return $_field("deployKeyId");
    }

    /**
     * Deploy key assigned to the access level.
     */
    public PushAccessLevelInputCgBuilder deployKeyId(Consumer<CgInputFieldBuilder> options) {
        return $_field("deployKeyId", options);
    }
}
