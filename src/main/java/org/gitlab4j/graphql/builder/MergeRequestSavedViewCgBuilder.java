package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Saved view on the merge request dashboard.
 */
public class MergeRequestSavedViewCgBuilder extends CgTypeBuilder<MergeRequestSavedViewCgBuilder> {

    public MergeRequestSavedViewCgBuilder() {
        super("MergeRequestSavedView");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestSavedViewCgBuilder $_addAllFields() {
        $_field("filters");
        $_field("id");
        $_field("name");
        return this;
    }

    /**
     * Merge request filters stored in the saved view.
     */
    public MergeRequestSavedViewCgBuilder filters() {
        return $_field("filters");
    }

    /**
     * Merge request filters stored in the saved view.
     */
    public MergeRequestSavedViewCgBuilder filters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the saved view.
     */
    public MergeRequestSavedViewCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the saved view.
     */
    public MergeRequestSavedViewCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the saved view.
     */
    public MergeRequestSavedViewCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the saved view.
     */
    public MergeRequestSavedViewCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestSavedViewCgBuilder userPermissions(Consumer<MergeRequestSavedViewPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new MergeRequestSavedViewPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestSavedViewCgBuilder userPermissions(MergeRequestSavedViewPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestSavedViewCgBuilder userPermissions(Consumer<MergeRequestSavedViewPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new MergeRequestSavedViewPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public MergeRequestSavedViewCgBuilder userPermissions(MergeRequestSavedViewPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
