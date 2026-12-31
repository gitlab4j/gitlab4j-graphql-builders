package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class WorkItemCgBuilder extends CgTypeBuilder<WorkItemCgBuilder> {

    public WorkItemCgBuilder() {
        super("WorkItem");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public WorkItemCgBuilder $_addAllFields() {
        $_field("closedAt");
        $_field("confidential");
        $_field("createNoteEmail");
        $_field("createdAt");
        $_field("description");
        $_field("descriptionHtml");
        $_field("duplicatedToWorkItemUrl");
        $_field("hidden");
        $_field("id");
        $_field("iid");
        $_field("imported");
        $_field("lockVersion");
        $_field("movedToWorkItemUrl");
        $_field("name");
        $_field("promotedToEpicUrl");
        $_field("reference");
        $_field("state");
        $_field("title");
        $_field("titleHtml");
        $_field("updatedAt");
        $_field("userDiscussionsCount");
        $_field("webPath");
        $_field("webUrl");
        return this;
    }

    /**
     * Whether the work item belongs to an archived project or group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public WorkItemCgBuilder archived() {
        return $_field("archived");
    }

    /**
     * Whether the work item belongs to an archived project or group. Introduced in GitLab 16.5: Status: Experiment.
     */
    public WorkItemCgBuilder archived(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("archived", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the work item. Introduced in GitLab 15.9: Status: Experiment.
     */
    public WorkItemCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the work item. Introduced in GitLab 15.9: Status: Experiment.
     */
    public WorkItemCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the work item. Introduced in GitLab 15.9: Status: Experiment.
     */
    public WorkItemCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the work item. Introduced in GitLab 15.9: Status: Experiment.
     */
    public WorkItemCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the work item.
     */
    public WorkItemCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection);
    }

    /**
     * Quick actions available to the current user on the work item.
     */
    public WorkItemCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection) {
        return $_field("availableQuickActions", selection);
    }

    /**
     * Quick actions available to the current user on the work item.
     */
    public WorkItemCgBuilder availableQuickActions(Consumer<QuickActionCommandCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", new QuickActionCommandCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Quick actions available to the current user on the work item.
     */
    public WorkItemCgBuilder availableQuickActions(QuickActionCommandCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("availableQuickActions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the work item was closed.
     */
    public WorkItemCgBuilder closedAt() {
        return $_field("closedAt");
    }

    /**
     * Timestamp of when the work item was closed.
     */
    public WorkItemCgBuilder closedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("closedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paths of the comment templates.
     */
    public WorkItemCgBuilder commentTemplatesPaths(Consumer<CommentTemplatePathTypeCgBuilder> selection) {
        return $_field("commentTemplatesPaths", new CommentTemplatePathTypeCgBuilder(), selection);
    }

    /**
     * Paths of the comment templates.
     */
    public WorkItemCgBuilder commentTemplatesPaths(CommentTemplatePathTypeCgBuilder selection) {
        return $_field("commentTemplatesPaths", selection);
    }

    /**
     * Paths of the comment templates.
     */
    public WorkItemCgBuilder commentTemplatesPaths(Consumer<CommentTemplatePathTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commentTemplatesPaths", new CommentTemplatePathTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Paths of the comment templates.
     */
    public WorkItemCgBuilder commentTemplatesPaths(CommentTemplatePathTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commentTemplatesPaths", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the work item is confidential.
     */
    public WorkItemCgBuilder confidential() {
        return $_field("confidential");
    }

    /**
     * Indicates the work item is confidential.
     */
    public WorkItemCgBuilder confidential(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("confidential", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User specific email address for the work item.
     */
    public WorkItemCgBuilder createNoteEmail() {
        return $_field("createNoteEmail");
    }

    /**
     * User specific email address for the work item.
     */
    public WorkItemCgBuilder createNoteEmail(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createNoteEmail", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the work item was created.
     */
    public WorkItemCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the work item was created.
     */
    public WorkItemCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the work item.
     */
    public WorkItemCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the work item.
     */
    public WorkItemCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public WorkItemCgBuilder descriptionHtml() {
        return $_field("descriptionHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `description`
     */
    public WorkItemCgBuilder descriptionHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the work item.
     */
    public WorkItemCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowWorkItemLinkConnectionCgBuilder> selection) {
        return $_field("duoWorkflowLinks", new DuoWorkflowWorkItemLinkConnectionCgBuilder(), selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the work item.
     */
    public WorkItemCgBuilder duoWorkflowLinks(DuoWorkflowWorkItemLinkConnectionCgBuilder selection) {
        return $_field("duoWorkflowLinks", selection);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the work item.
     */
    public WorkItemCgBuilder duoWorkflowLinks(Consumer<DuoWorkflowWorkItemLinkConnectionCgBuilder> selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", new DuoWorkflowWorkItemLinkConnectionCgBuilder(), selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * GitLab Duo Agent Platform sessions linked to the work item.
     */
    public WorkItemCgBuilder duoWorkflowLinks(DuoWorkflowWorkItemLinkConnectionCgBuilder selection, Consumer<DuoWorkflowLinksArgs> options) {
        return $_field("duoWorkflowLinks", selection, new DuoWorkflowLinksArgs(), options);
    }

    /**
     * URL of the work item that the work item is marked as a duplicate of.
     */
    public WorkItemCgBuilder duplicatedToWorkItemUrl() {
        return $_field("duplicatedToWorkItemUrl");
    }

    /**
     * URL of the work item that the work item is marked as a duplicate of.
     */
    public WorkItemCgBuilder duplicatedToWorkItemUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duplicatedToWorkItemUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemCgBuilder externalAuthor() {
        return $_field("externalAuthor");
    }

    /**
     * Email address of non-GitLab user reporting the issue. For guests, the email address is obfuscated. Introduced in GitLab 18.8: Status: Experiment.
     */
    public WorkItemCgBuilder externalAuthor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("externalAuthor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Features of the work item. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemCgBuilder features(Consumer<WorkItemFeaturesCgBuilder> selection) {
        return $_field("features", new WorkItemFeaturesCgBuilder(), selection);
    }

    /**
     * Features of the work item. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemCgBuilder features(WorkItemFeaturesCgBuilder selection) {
        return $_field("features", selection);
    }

    /**
     * Features of the work item. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemCgBuilder features(Consumer<WorkItemFeaturesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("features", new WorkItemFeaturesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Features of the work item. Introduced in GitLab 18.9: Status: Experiment.
     */
    public WorkItemCgBuilder features(WorkItemFeaturesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("features", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the work item is hidden because the author has been banned.
     */
    public WorkItemCgBuilder hidden() {
        return $_field("hidden");
    }

    /**
     * Indicates the work item is hidden because the author has been banned.
     */
    public WorkItemCgBuilder hidden(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("hidden", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the work item.
     */
    public WorkItemCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the work item.
     */
    public WorkItemCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the work item.
     */
    public WorkItemCgBuilder iid() {
        return $_field("iid");
    }

    /**
     * Internal ID of the work item.
     */
    public WorkItemCgBuilder iid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("iid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the work item was imported.
     */
    public WorkItemCgBuilder imported() {
        return $_field("imported");
    }

    /**
     * Indicates whether the work item was imported.
     */
    public WorkItemCgBuilder imported(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("imported", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Lock version of the work item. Incremented each time the work item is updated.
     */
    public WorkItemCgBuilder lockVersion() {
        return $_field("lockVersion");
    }

    /**
     * Lock version of the work item. Incremented each time the work item is updated.
     */
    public WorkItemCgBuilder lockVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the work item that the work item was moved to.
     */
    public WorkItemCgBuilder movedToWorkItemUrl() {
        return $_field("movedToWorkItemUrl");
    }

    /**
     * URL of the work item that the work item was moved to.
     */
    public WorkItemCgBuilder movedToWorkItemUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("movedToWorkItemUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name or title of the object.
     */
    public WorkItemCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name or title of the object.
     */
    public WorkItemCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the work item belongs to. Introduced in GitLab 15.10: Status: Experiment.
     */
    public WorkItemCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace the work item belongs to. Introduced in GitLab 15.10: Status: Experiment.
     */
    public WorkItemCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace the work item belongs to. Introduced in GitLab 15.10: Status: Experiment.
     */
    public WorkItemCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace the work item belongs to. Introduced in GitLab 15.10: Status: Experiment.
     */
    public WorkItemCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the work item belongs to. Introduced in GitLab 15.3: Status: Experiment.
     */
    public WorkItemCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project the work item belongs to. Introduced in GitLab 15.3: Status: Experiment.
     */
    public WorkItemCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project the work item belongs to. Introduced in GitLab 15.3: Status: Experiment.
     */
    public WorkItemCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project the work item belongs to. Introduced in GitLab 15.3: Status: Experiment.
     */
    public WorkItemCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the epic that the work item has been promoted to.
     */
    public WorkItemCgBuilder promotedToEpicUrl() {
        return $_field("promotedToEpicUrl");
    }

    /**
     * URL of the epic that the work item has been promoted to.
     */
    public WorkItemCgBuilder promotedToEpicUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("promotedToEpicUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal reference of the work item. Returned in shortened format by default.
     */
    public WorkItemCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Internal reference of the work item. Returned in shortened format by default.
     */
    public WorkItemCgBuilder reference(Consumer<ReferenceArgs> options) {
        return $_field("reference", new ReferenceArgs(), options);
    }

    /**
     * Whether to show the promotional message for the work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemCgBuilder showPlanUpgradePromotion() {
        return $_field("showPlanUpgradePromotion");
    }

    /**
     * Whether to show the promotional message for the work item. Introduced in GitLab 17.11: Status: Experiment.
     */
    public WorkItemCgBuilder showPlanUpgradePromotion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("showPlanUpgradePromotion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the work item.
     */
    public WorkItemCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the work item.
     */
    public WorkItemCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the work item.
     */
    public WorkItemCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the work item.
     */
    public WorkItemCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * HTML rendering of `title`
     */
    public WorkItemCgBuilder titleHtml() {
        return $_field("titleHtml");
    }

    /**
     * HTML rendering of `title`
     */
    public WorkItemCgBuilder titleHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the work item was last updated.
     */
    public WorkItemCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the work item was last updated.
     */
    public WorkItemCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of user discussions in the work item.
     */
    public WorkItemCgBuilder userDiscussionsCount() {
        return $_field("userDiscussionsCount");
    }

    /**
     * Number of user discussions in the work item.
     */
    public WorkItemCgBuilder userDiscussionsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDiscussionsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemCgBuilder userPermissions(Consumer<WorkItemPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new WorkItemPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemCgBuilder userPermissions(WorkItemPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemCgBuilder userPermissions(Consumer<WorkItemPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new WorkItemPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions for the current user on the resource
     */
    public WorkItemCgBuilder userPermissions(WorkItemPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path of the object.
     */
    public WorkItemCgBuilder webPath() {
        return $_field("webPath");
    }

    /**
     * Web path of the object.
     */
    public WorkItemCgBuilder webPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the object.
     */
    public WorkItemCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL of the object.
     */
    public WorkItemCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Collection of widgets that belong to the work item.
     */
    public WorkItemCgBuilder widgets(Consumer<WorkItemWidgetCgBuilder> selection) {
        return $_field("widgets", new WorkItemWidgetCgBuilder(), selection);
    }

    /**
     * Collection of widgets that belong to the work item.
     */
    public WorkItemCgBuilder widgets(WorkItemWidgetCgBuilder selection) {
        return $_field("widgets", selection);
    }

    /**
     * Collection of widgets that belong to the work item.
     */
    public WorkItemCgBuilder widgets(Consumer<WorkItemWidgetCgBuilder> selection, Consumer<WidgetsArgs> options) {
        return $_field("widgets", new WorkItemWidgetCgBuilder(), selection, new WidgetsArgs(), options);
    }

    /**
     * Collection of widgets that belong to the work item.
     */
    public WorkItemCgBuilder widgets(WorkItemWidgetCgBuilder selection, Consumer<WidgetsArgs> options) {
        return $_field("widgets", selection, new WidgetsArgs(), options);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemCgBuilder workItemType(WorkItemTypeCgBuilder selection) {
        return $_field("workItemType", selection);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemCgBuilder workItemType(Consumer<WorkItemTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", new WorkItemTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type assigned to the work item.
     */
    public WorkItemCgBuilder workItemType(WorkItemTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("workItemType", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>duoWorkflowLinks</code>. The required ones are always parameters of the method.
     */
    public static class DuoWorkflowLinksArgs extends CgFieldBuilder<DuoWorkflowLinksArgs> {

        public DuoWorkflowLinksArgs $_addAllArgs() {
            $_arg("linkType");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType() {
            return $_arg("linkType");
        }

        /**
         * Filter links by their link type.
         */
        public DuoWorkflowLinksArgs linkType(Consumer<CgArgBuilder> options) {
            return $_arg("linkType", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DuoWorkflowLinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DuoWorkflowLinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DuoWorkflowLinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>reference</code>. The required ones are always parameters of the method.
     */
    public static class ReferenceArgs extends CgFieldBuilder<ReferenceArgs> {

        public ReferenceArgs $_addAllArgs() {
            $_arg("full");
            return this;
        }

        /**
         * Boolean option specifying whether the reference should be returned in full.
         */
        public ReferenceArgs full() {
            return $_arg("full");
        }

        /**
         * Boolean option specifying whether the reference should be returned in full.
         */
        public ReferenceArgs full(Consumer<CgArgBuilder> options) {
            return $_arg("full", options);
        }
    }

    /**
     * Arguments of <code>widgets</code>. The required ones are always parameters of the method.
     */
    public static class WidgetsArgs extends CgFieldBuilder<WidgetsArgs> {

        public WidgetsArgs $_addAllArgs() {
            $_arg("exceptTypes");
            $_arg("onlyTypes");
            return this;
        }

        /**
         * Except widgets of the given types.
         */
        public WidgetsArgs exceptTypes() {
            return $_arg("exceptTypes");
        }

        /**
         * Except widgets of the given types.
         */
        public WidgetsArgs exceptTypes(Consumer<CgArgBuilder> options) {
            return $_arg("exceptTypes", options);
        }

        /**
         * Only widgets of the given types.
         */
        public WidgetsArgs onlyTypes() {
            return $_arg("onlyTypes");
        }

        /**
         * Only widgets of the given types.
         */
        public WidgetsArgs onlyTypes(Consumer<CgArgBuilder> options) {
            return $_arg("onlyTypes", options);
        }
    }
}
