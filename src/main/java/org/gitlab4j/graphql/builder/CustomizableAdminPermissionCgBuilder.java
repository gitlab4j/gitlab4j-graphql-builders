package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomizableAdminPermissionCgBuilder extends CgTypeBuilder<CustomizableAdminPermissionCgBuilder> {

    public CustomizableAdminPermissionCgBuilder() {
        super("CustomizableAdminPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableAdminPermissionCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        $_field("requirements");
        $_field("value");
        return this;
    }

    /**
     * Description of the permission.
     */
    public CustomizableAdminPermissionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the permission.
     */
    public CustomizableAdminPermissionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Localized name of the permission.
     */
    public CustomizableAdminPermissionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Localized name of the permission.
     */
    public CustomizableAdminPermissionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirements of the permission.
     */
    public CustomizableAdminPermissionCgBuilder requirements() {
        return $_field("requirements");
    }

    /**
     * Requirements of the permission.
     */
    public CustomizableAdminPermissionCgBuilder requirements(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirements", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the permission.
     */
    public CustomizableAdminPermissionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the permission.
     */
    public CustomizableAdminPermissionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
