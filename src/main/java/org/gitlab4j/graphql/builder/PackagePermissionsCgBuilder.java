package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class PackagePermissionsCgBuilder extends CgTypeBuilder<PackagePermissionsCgBuilder> {

    public PackagePermissionsCgBuilder() {
        super("PackagePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackagePermissionsCgBuilder $_addAllFields() {
        $_field("destroyPackage");
        return this;
    }

    /**
     * If `true`, the user can perform `destroy_package` on this resource
     */
    public PackagePermissionsCgBuilder destroyPackage() {
        return $_field("destroyPackage");
    }

    /**
     * If `true`, the user can perform `destroy_package` on this resource
     */
    public PackagePermissionsCgBuilder destroyPackage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("destroyPackage", new CgFieldBuilder.WithoutArgs(), options);
    }
}
