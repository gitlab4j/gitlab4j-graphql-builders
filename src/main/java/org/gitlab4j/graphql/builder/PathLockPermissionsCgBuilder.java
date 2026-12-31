package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PathLockPermissionsCgBuilder extends CgTypeBuilder<PathLockPermissionsCgBuilder> {

    public PathLockPermissionsCgBuilder() {
        super("PathLockPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PathLockPermissionsCgBuilder $_addAllFields() {
        $_field("destroyPathLock");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_path_lock` on this resource
     */
    public PathLockPermissionsCgBuilder destroyPathLock() {
        return $_field("destroyPathLock");
    }

    /**
     * If `true`, the user can perform `destroy_path_lock` on this resource
     */
    public PathLockPermissionsCgBuilder destroyPathLock(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyPathLock", new CgFieldBuilder.WithoutArgs(), options);
    }
}
