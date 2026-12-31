package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Granular scope applied to an access token.
 */
public class AccessTokenGranularScopeCgBuilder extends CgTypeBuilder<AccessTokenGranularScopeCgBuilder> {

    public AccessTokenGranularScopeCgBuilder() {
        super("AccessTokenGranularScope");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AccessTokenGranularScopeCgBuilder $_addAllFields() {
        $_field("access");
        return this;
    }

    /**
     * Access configured on a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder access() {
        return $_field("access");
    }

    /**
     * Access configured on a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder access(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("access", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the granular scope, when the scope targets a specific group.
     */
    public AccessTokenGranularScopeCgBuilder group(Consumer<GroupCgBuilder> selection) {
        return $_field("group", new GroupCgBuilder(), selection);
    }

    /**
     * Group of the granular scope, when the scope targets a specific group.
     */
    public AccessTokenGranularScopeCgBuilder group(GroupCgBuilder selection) {
        return $_field("group", selection);
    }

    /**
     * Group of the granular scope, when the scope targets a specific group.
     */
    public AccessTokenGranularScopeCgBuilder group(Consumer<GroupCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", new GroupCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Group of the granular scope, when the scope targets a specific group.
     */
    public AccessTokenGranularScopeCgBuilder group(GroupCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("group", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the granular scope.
     */
    public AccessTokenGranularScopeCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace of the granular scope.
     */
    public AccessTokenGranularScopeCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace of the granular scope.
     */
    public AccessTokenGranularScopeCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the granular scope.
     */
    public AccessTokenGranularScopeCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of permissions of a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder permissions(Consumer<AccessTokenPermissionCgBuilder> selection) {
        return $_field("permissions", new AccessTokenPermissionCgBuilder(), selection);
    }

    /**
     * List of permissions of a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder permissions(AccessTokenPermissionCgBuilder selection) {
        return $_field("permissions", selection);
    }

    /**
     * List of permissions of a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder permissions(Consumer<AccessTokenPermissionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permissions", new AccessTokenPermissionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of permissions of a granular scope.
     */
    public AccessTokenGranularScopeCgBuilder permissions(AccessTokenPermissionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("permissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the granular scope, when the scope targets a specific project.
     */
    public AccessTokenGranularScopeCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project of the granular scope, when the scope targets a specific project.
     */
    public AccessTokenGranularScopeCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project of the granular scope, when the scope targets a specific project.
     */
    public AccessTokenGranularScopeCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project of the granular scope, when the scope targets a specific project.
     */
    public AccessTokenGranularScopeCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
