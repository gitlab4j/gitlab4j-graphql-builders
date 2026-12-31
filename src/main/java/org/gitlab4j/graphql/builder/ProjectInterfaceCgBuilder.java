package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectInterfaceCgBuilder extends CgTypeBuilder<ProjectInterfaceCgBuilder> {

    public ProjectInterfaceCgBuilder() {
        super("ProjectInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectInterfaceCgBuilder $_addAllFields() {
        $_field("avatarUrl");
        $_field("description");
        $_field("fullPath");
        $_field("id");
        $_field("name");
        $_field("nameWithNamespace");
        $_field("webUrl");
        return this;
    }

    /**
     * Avatar URL of the project.
     */
    public ProjectInterfaceCgBuilder avatarUrl() {
        return $_field("avatarUrl");
    }

    /**
     * Avatar URL of the project.
     */
    public ProjectInterfaceCgBuilder avatarUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("avatarUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Short description of the project.
     */
    public ProjectInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Short description of the project.
     */
    public ProjectInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Full path of the project.
     */
    public ProjectInterfaceCgBuilder fullPath() {
        return $_field("fullPath");
    }

    /**
     * Full path of the project.
     */
    public ProjectInterfaceCgBuilder fullPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fullPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the project.
     */
    public ProjectInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the project.
     */
    public ProjectInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project without the namespace.
     */
    public ProjectInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the project without the namespace.
     */
    public ProjectInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the project including the namespace.
     */
    public ProjectInterfaceCgBuilder nameWithNamespace() {
        return $_field("nameWithNamespace");
    }

    /**
     * Name of the project including the namespace.
     */
    public ProjectInterfaceCgBuilder nameWithNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nameWithNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the project.
     */
    public ProjectInterfaceCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the project.
     */
    public ProjectInterfaceCgBuilder userPermissions(ProjectPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the project.
     */
    public ProjectInterfaceCgBuilder userPermissions(Consumer<ProjectPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new ProjectPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the project.
     */
    public ProjectInterfaceCgBuilder userPermissions(ProjectPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web URL of the project.
     */
    public ProjectInterfaceCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * Web URL of the project.
     */
    public ProjectInterfaceCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    public ProjectInterfaceCgBuilder $_onProject(Consumer<ProjectCgBuilder> selection) {
        return $_on(new ProjectCgBuilder(), selection);
    }

    public ProjectInterfaceCgBuilder $_onProject(ProjectCgBuilder selection) {
        return $_on(selection);
    }

    public ProjectInterfaceCgBuilder $_onProjectMinimalAccess(Consumer<ProjectMinimalAccessCgBuilder> selection) {
        return $_on(new ProjectMinimalAccessCgBuilder(), selection);
    }

    public ProjectInterfaceCgBuilder $_onProjectMinimalAccess(ProjectMinimalAccessCgBuilder selection) {
        return $_on(selection);
    }
}
