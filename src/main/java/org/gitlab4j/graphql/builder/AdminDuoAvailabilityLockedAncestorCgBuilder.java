package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The ancestor group that introduced an admin-locked GitLab Duo availability override.
 */
public class AdminDuoAvailabilityLockedAncestorCgBuilder extends CgTypeBuilder<AdminDuoAvailabilityLockedAncestorCgBuilder> {

    public AdminDuoAvailabilityLockedAncestorCgBuilder() {
        super("AdminDuoAvailabilityLockedAncestor");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AdminDuoAvailabilityLockedAncestorCgBuilder $_addAllFields() {
        $_field("fullPath");
        $_field("id");
        return this;
    }

    /**
     * Full path of the locking ancestor group.
     */
    public AdminDuoAvailabilityLockedAncestorCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the locking ancestor group.
     */
    public AdminDuoAvailabilityLockedAncestorCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the locking ancestor group.
     */
    public AdminDuoAvailabilityLockedAncestorCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the locking ancestor group.
     */
    public AdminDuoAvailabilityLockedAncestorCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
