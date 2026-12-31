package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * A group with its resolved GitLab Duo availability, for the admin override list.
 */
public class AdminDuoAvailabilityNamespaceCgBuilder extends CgTypeBuilder<AdminDuoAvailabilityNamespaceCgBuilder> {

    public AdminDuoAvailabilityNamespaceCgBuilder() {
        super("AdminDuoAvailabilityNamespace");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder $_addAllFields() {
        $_field("adminLocked");
        $_field("duoAvailability");
        $_field("fullPath");
        $_field("id");
        $_field("inheritedValue");
        $_field("name");
        return this;
    }

    /**
     * Whether this group is the introducer of an admin-locked override. False on descendants that merely inherit a locking value.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder adminLocked() {
        return $_field("adminLocked");
    }

    /**
     * Whether this group is the introducer of an admin-locked override. False on descendants that merely inherit a locking value.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder adminLocked(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminLocked", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Effective GitLab Duo availability: the group own override if set, otherwise the inherited value.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder duoAvailability() {
        return $_field("duoAvailability");
    }

    /**
     * Effective GitLab Duo availability: the group own override if set, otherwise the inherited value.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder duoAvailability(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duoAvailability", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo availability the group resolves to from its nearest ancestor override, or the instance default, ignoring the group own override.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder inheritedValue() {
        return $_field("inheritedValue");
    }

    /**
     * GitLab Duo availability the group resolves to from its nearest ancestor override, or the instance default, ignoring the group own override.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder inheritedValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inheritedValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nearest strict ancestor that introduced an admin lock, or null when the group is not locked by an ancestor.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder lockedByAncestor(Consumer<AdminDuoAvailabilityLockedAncestorCgBuilder> selection) {
        return $_field("lockedByAncestor", new AdminDuoAvailabilityLockedAncestorCgBuilder(), selection);
    }

    /**
     * Nearest strict ancestor that introduced an admin lock, or null when the group is not locked by an ancestor.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder lockedByAncestor(AdminDuoAvailabilityLockedAncestorCgBuilder selection) {
        return $_field("lockedByAncestor", selection);
    }

    /**
     * Nearest strict ancestor that introduced an admin lock, or null when the group is not locked by an ancestor.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder lockedByAncestor(Consumer<AdminDuoAvailabilityLockedAncestorCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockedByAncestor", new AdminDuoAvailabilityLockedAncestorCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Nearest strict ancestor that introduced an admin lock, or null when the group is not locked by an ancestor.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder lockedByAncestor(AdminDuoAvailabilityLockedAncestorCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockedByAncestor", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the group.
     */
    public AdminDuoAvailabilityNamespaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
