package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a file or directory in the project repository that has been locked.
 */
public class PathLockCgBuilder extends CgTypeBuilder<PathLockCgBuilder> {

    public PathLockCgBuilder() {
        super("PathLock");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PathLockCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("path");
        return this;
    }

    /**
     * Timestamp of when the path was locked.
     */
    public PathLockCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the path was locked.
     */
    public PathLockCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the path lock.
     */
    public PathLockCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the path lock.
     */
    public PathLockCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Locked path.
     */
    public PathLockCgBuilder path() {
        return $_field("path");
    }

    /**
     * Locked path.
     */
    public PathLockCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that has locked the path.
     */
    public PathLockCgBuilder user(Consumer<UserCoreCgBuilder> selection) {
        return $_field("user", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that has locked the path.
     */
    public PathLockCgBuilder user(UserCoreCgBuilder selection) {
        return $_field("user", selection);
    }

    /**
     * User that has locked the path.
     */
    public PathLockCgBuilder user(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that has locked the path.
     */
    public PathLockCgBuilder user(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("user", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PathLockCgBuilder userPermissions(Consumer<PathLockPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new PathLockPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PathLockCgBuilder userPermissions(PathLockPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PathLockCgBuilder userPermissions(Consumer<PathLockPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new PathLockPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public PathLockCgBuilder userPermissions(PathLockPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
