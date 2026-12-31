package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a saved view
 */
public class SavedViewPermissionsCgBuilder extends CgTypeBuilder<SavedViewPermissionsCgBuilder> {

    public SavedViewPermissionsCgBuilder() {
        super("SavedViewPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SavedViewPermissionsCgBuilder $_addAllFields() {
        $_field("deleteSavedView");
        $_field("readSavedView");
        $_field("updateSavedView");
        $_field("updateSavedViewVisibility");
        return this;
    }

    /**
     * If `true`, the user can perform `delete_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder deleteSavedView() {
        return $_field("deleteSavedView");
    }

    /**
     * If `true`, the user can perform `delete_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder deleteSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder readSavedView() {
        return $_field("readSavedView");
    }

    /**
     * If `true`, the user can perform `read_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder readSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder updateSavedView() {
        return $_field("updateSavedView");
    }

    /**
     * If `true`, the user can perform `update_saved_view` on this resource
     */
    public SavedViewPermissionsCgBuilder updateSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_saved_view_visibility` on this resource
     */
    public SavedViewPermissionsCgBuilder updateSavedViewVisibility() {
        return $_field("updateSavedViewVisibility");
    }

    /**
     * If `true`, the user can perform `update_saved_view_visibility` on this resource
     */
    public SavedViewPermissionsCgBuilder updateSavedViewVisibility(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSavedViewVisibility", new CgFieldBuilder.WithoutArgs(), options);
    }
}
