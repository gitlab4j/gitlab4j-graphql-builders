package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Permission that belongs to a granular scope.
 */
public class AccessTokenPermissionCgBuilder extends CgTypeBuilder<AccessTokenPermissionCgBuilder> {

    public AccessTokenPermissionCgBuilder() {
        super("AccessTokenPermission");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessTokenPermissionCgBuilder $_addAllFields() {
        $_field("action");
        $_field("boundaries");
        $_field("category");
        $_field("categoryName");
        $_field("description");
        $_field("name");
        $_field("resource");
        $_field("resourceDescription");
        $_field("resourceName");
        return this;
    }

    /**
     * Action of the permission.
     */
    public AccessTokenPermissionCgBuilder action() {
        return $_field("action");
    }

    /**
     * Action of the permission.
     */
    public AccessTokenPermissionCgBuilder action(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("action", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of resource types that the permission can be applied to.
     */
    public AccessTokenPermissionCgBuilder boundaries() {
        return $_field("boundaries");
    }

    /**
     * List of resource types that the permission can be applied to.
     */
    public AccessTokenPermissionCgBuilder boundaries(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("boundaries", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permission category.
     */
    public AccessTokenPermissionCgBuilder category() {
        return $_field("category");
    }

    /**
     * Permission category.
     */
    public AccessTokenPermissionCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the permission category.
     */
    public AccessTokenPermissionCgBuilder categoryName() {
        return $_field("categoryName");
    }

    /**
     * Display name of the permission category.
     */
    public AccessTokenPermissionCgBuilder categoryName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("categoryName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the permission.
     */
    public AccessTokenPermissionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the permission.
     */
    public AccessTokenPermissionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the permission.
     */
    public AccessTokenPermissionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the permission.
     */
    public AccessTokenPermissionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resource of the permission.
     */
    public AccessTokenPermissionCgBuilder resource() {
        return $_field("resource");
    }

    /**
     * Resource of the permission.
     */
    public AccessTokenPermissionCgBuilder resource(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resource", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the resource.
     */
    public AccessTokenPermissionCgBuilder resourceDescription() {
        return $_field("resourceDescription");
    }

    /**
     * Description of the resource.
     */
    public AccessTokenPermissionCgBuilder resourceDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the resource.
     */
    public AccessTokenPermissionCgBuilder resourceName() {
        return $_field("resourceName");
    }

    /**
     * Display name of the resource.
     */
    public AccessTokenPermissionCgBuilder resourceName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resourceName", new CgFieldBuilder.WithoutArgs(), options);
    }
}
