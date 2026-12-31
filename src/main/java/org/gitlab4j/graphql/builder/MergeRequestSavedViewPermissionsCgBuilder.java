package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Check permissions for the current user on a merge request saved view
 */
public class MergeRequestSavedViewPermissionsCgBuilder extends CgTypeBuilder<MergeRequestSavedViewPermissionsCgBuilder> {

    public MergeRequestSavedViewPermissionsCgBuilder() {
        super("MergeRequestSavedViewPermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public MergeRequestSavedViewPermissionsCgBuilder $_addAllFields() {
        $_field("deleteSavedView");
        $_field("updateSavedView");
        return this;
    }

    /**
     * If `true`, the user can perform `delete_saved_view` on this resource
     */
    public MergeRequestSavedViewPermissionsCgBuilder deleteSavedView() {
        return $_field("deleteSavedView");
    }

    /**
     * If `true`, the user can perform `delete_saved_view` on this resource
     */
    public MergeRequestSavedViewPermissionsCgBuilder deleteSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleteSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `update_saved_view` on this resource
     */
    public MergeRequestSavedViewPermissionsCgBuilder updateSavedView() {
        return $_field("updateSavedView");
    }

    /**
     * If `true`, the user can perform `update_saved_view` on this resource
     */
    public MergeRequestSavedViewPermissionsCgBuilder updateSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updateSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }
}
