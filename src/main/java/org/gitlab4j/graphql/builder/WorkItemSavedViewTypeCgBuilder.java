package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemSavedViewTypeCgBuilder extends CgTypeBuilder<WorkItemSavedViewTypeCgBuilder> {

    public WorkItemSavedViewTypeCgBuilder() {
        super("WorkItemSavedViewType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemSavedViewTypeCgBuilder $_addAllFields() {
        $_field("description");
        $_field("displaySettings");
        $_field("filters");
        $_field("id");
        $_field("isPrivate");
        $_field("name");
        $_field("namespaceId");
        $_field("shareUrl");
        $_field("sort");
        $_field("subscribed");
        $_field("updatedAt");
        return this;
    }

    /**
     * Author of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * Author of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * Author of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Author of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display settings associated with the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder displaySettings() {
        return $_field("displaySettings");
    }

    /**
     * Display settings associated with the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder displaySettings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("displaySettings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the filter values. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filterWarnings(Consumer<WorkItemSavedViewFilterWarningTypeCgBuilder> selection) {
        return $_field("filterWarnings", new WorkItemSavedViewFilterWarningTypeCgBuilder(), selection);
    }

    /**
     * Warnings associated with the filter values. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filterWarnings(WorkItemSavedViewFilterWarningTypeCgBuilder selection) {
        return $_field("filterWarnings", selection);
    }

    /**
     * Warnings associated with the filter values. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filterWarnings(Consumer<WorkItemSavedViewFilterWarningTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filterWarnings", new WorkItemSavedViewFilterWarningTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Warnings associated with the filter values. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filterWarnings(WorkItemSavedViewFilterWarningTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filterWarnings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Filters associated with the saved view. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filters() {
        return $_field("filters");
    }

    /**
     * Filters associated with the saved view. This field can only be resolved for one saved view in any single request.
     */
    public WorkItemSavedViewTypeCgBuilder filters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the saved view is private.
     */
    public WorkItemSavedViewTypeCgBuilder isPrivate() {
        return $_field("isPrivate");
    }

    /**
     * Whether the saved view is private.
     */
    public WorkItemSavedViewTypeCgBuilder isPrivate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isPrivate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last updated the saved view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder lastUpdatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("lastUpdatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last updated the saved view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder lastUpdatedBy(UserCoreCgBuilder selection) {
        return $_field("lastUpdatedBy", selection);
    }

    /**
     * User who last updated the saved view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder lastUpdatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last updated the saved view. Introduced in GitLab 18.10: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder lastUpdatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastUpdatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the namespace of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * ID of the namespace of the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the saved view is private. Deprecated in GitLab 18.10: Replaced by `isPrivate` field.
     *
     * @deprecated Replaced by `isPrivate` field. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public WorkItemSavedViewTypeCgBuilder private_() {
        return $_field("private");
    }

    /**
     * Whether the saved view is private. Deprecated in GitLab 18.10: Replaced by `isPrivate` field.
     *
     * @deprecated Replaced by `isPrivate` field. Deprecated in GitLab 18.10.
     */
    @Deprecated
    public WorkItemSavedViewTypeCgBuilder private_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("private", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to auto subscribe users to the view.
     */
    public WorkItemSavedViewTypeCgBuilder shareUrl() {
        return $_field("shareUrl");
    }

    /**
     * URL to auto subscribe users to the view.
     */
    public WorkItemSavedViewTypeCgBuilder shareUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shareUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sort option associated with the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder sort() {
        return $_field("sort");
    }

    /**
     * Sort option associated with the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder sort(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sort", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the current user is subscribed to the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder subscribed() {
        return $_field("subscribed");
    }

    /**
     * Whether the current user is subscribed to the saved view.
     */
    public WorkItemSavedViewTypeCgBuilder subscribed(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("subscribed", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the saved view was last updated.
     */
    public WorkItemSavedViewTypeCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the saved view was last updated.
     */
    public WorkItemSavedViewTypeCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemSavedViewTypeCgBuilder userPermissions(Consumer<SavedViewPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new SavedViewPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemSavedViewTypeCgBuilder userPermissions(SavedViewPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemSavedViewTypeCgBuilder userPermissions(Consumer<SavedViewPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new SavedViewPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemSavedViewTypeCgBuilder userPermissions(SavedViewPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Work items associated with the saved view. This field can only be resolved for one saved view in any single request. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection);
    }

    /**
     * Work items associated with the saved view. This field can only be resolved for one saved view in any single request. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder workItems(WorkItemConnectionCgBuilder selection) {
        return $_field("workItems", selection);
    }

    /**
     * Work items associated with the saved view. This field can only be resolved for one saved view in any single request. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder workItems(Consumer<WorkItemConnectionCgBuilder> selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", new WorkItemConnectionCgBuilder(), selection, new WorkItemsArgs(), options);
    }

    /**
     * Work items associated with the saved view. This field can only be resolved for one saved view in any single request. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemSavedViewTypeCgBuilder workItems(WorkItemConnectionCgBuilder selection, Consumer<WorkItemsArgs> options) {
        return $_field("workItems", selection, new WorkItemsArgs(), options);
    }

    /**
     * Arguments of <code>workItems</code>. The required ones are always parameters of the method.
     */
    public static class WorkItemsArgs extends CgFieldBuilder<WorkItemsArgs> {

        public WorkItemsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public WorkItemsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public WorkItemsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public WorkItemsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public WorkItemsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
