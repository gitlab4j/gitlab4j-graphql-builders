package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomizableStandardPermissionCgBuilder extends CgTypeBuilder<CustomizableStandardPermissionCgBuilder> {

    public CustomizableStandardPermissionCgBuilder() {
        super("CustomizableStandardPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableStandardPermissionCgBuilder $_addAllFields() {
        $_field("availableFor");
        $_field("description");
        $_field("enabledForGroupAccessLevels");
        $_field("enabledForProjectAccessLevels");
        $_field("name");
        $_field("requirements");
        $_field("value");
        return this;
    }

    /**
     * Objects the permission is available for.
     */
    public CustomizableStandardPermissionCgBuilder availableFor() {
        return $_field("availableFor");
    }

    /**
     * Objects the permission is available for.
     */
    public CustomizableStandardPermissionCgBuilder availableFor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableFor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the permission.
     */
    public CustomizableStandardPermissionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the permission.
     */
    public CustomizableStandardPermissionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group access levels from which the permission is allowed.
     */
    public CustomizableStandardPermissionCgBuilder enabledForGroupAccessLevels() {
        return $_field("enabledForGroupAccessLevels");
    }

    /**
     * Group access levels from which the permission is allowed.
     */
    public CustomizableStandardPermissionCgBuilder enabledForGroupAccessLevels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledForGroupAccessLevels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project access levels from which the permission is allowed.
     */
    public CustomizableStandardPermissionCgBuilder enabledForProjectAccessLevels() {
        return $_field("enabledForProjectAccessLevels");
    }

    /**
     * Project access levels from which the permission is allowed.
     */
    public CustomizableStandardPermissionCgBuilder enabledForProjectAccessLevels(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabledForProjectAccessLevels", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Localized name of the permission.
     */
    public CustomizableStandardPermissionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Localized name of the permission.
     */
    public CustomizableStandardPermissionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Requirements of the permission.
     */
    public CustomizableStandardPermissionCgBuilder requirements() {
        return $_field("requirements");
    }

    /**
     * Requirements of the permission.
     */
    public CustomizableStandardPermissionCgBuilder requirements(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("requirements", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the permission.
     */
    public CustomizableStandardPermissionCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the permission.
     */
    public CustomizableStandardPermissionCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
