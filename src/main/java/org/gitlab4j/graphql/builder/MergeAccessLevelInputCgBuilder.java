package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Defines which user roles, users, or groups can merge into a protected branch.
 */
public class MergeAccessLevelInputCgBuilder extends CgInputBuilder<MergeAccessLevelInputCgBuilder> {

    public MergeAccessLevelInputCgBuilder() {
        super("MergeAccessLevelInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public MergeAccessLevelInputCgBuilder $_addAllFields() {
        $_field("accessLevel");
        $_field("userId");
        $_field("groupId");
        $_field("memberRoleId");
        return this;
    }

    /**
     * Access level allowed to perform action.
     */
    public MergeAccessLevelInputCgBuilder accessLevel() {
        return $_field("accessLevel");
    }

    /**
     * Access level allowed to perform action.
     */
    public MergeAccessLevelInputCgBuilder accessLevel(Consumer<CgInputFieldBuilder> options) {
        return $_field("accessLevel", options);
    }

    /**
     * User associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder userId() {
        return $_field("userId");
    }

    /**
     * User associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder userId(Consumer<CgInputFieldBuilder> options) {
        return $_field("userId", options);
    }

    /**
     * Group associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder groupId() {
        return $_field("groupId");
    }

    /**
     * Group associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder groupId(Consumer<CgInputFieldBuilder> options) {
        return $_field("groupId", options);
    }

    /**
     * Custom member role associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder memberRoleId() {
        return $_field("memberRoleId");
    }

    /**
     * Custom member role associated with the access level.
     */
    public MergeAccessLevelInputCgBuilder memberRoleId(Consumer<CgInputFieldBuilder> options) {
        return $_field("memberRoleId", options);
    }
}
