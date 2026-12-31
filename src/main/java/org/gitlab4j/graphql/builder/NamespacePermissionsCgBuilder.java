package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespacePermissionsCgBuilder extends CgTypeBuilder<NamespacePermissionsCgBuilder> {

    public NamespacePermissionsCgBuilder() {
        super("NamespacePermissions");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespacePermissionsCgBuilder $_addAllFields() {
        $_field("adminIssue");
        $_field("adminLabel");
        $_field("adminProject");
        $_field("bulkAdminEpic");
        $_field("createEpic");
        $_field("createLabel");
        $_field("createProjects");
        $_field("createSavedView");
        $_field("createWorkItem");
        $_field("generateDescription");
        $_field("importIssues");
        $_field("importWorkItems");
        $_field("readCrmContact");
        $_field("readCrmOrganization");
        $_field("readNamespace");
        $_field("setNewWorkItemMetadata");
        return this;
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public NamespacePermissionsCgBuilder adminIssue() {
        return $_field("adminIssue");
    }

    /**
     * If `true`, the user can perform `admin_issue` on this resource
     */
    public NamespacePermissionsCgBuilder adminIssue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminIssue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_label` on this resource
     */
    public NamespacePermissionsCgBuilder adminLabel() {
        return $_field("adminLabel");
    }

    /**
     * If `true`, the user can perform `admin_label` on this resource
     */
    public NamespacePermissionsCgBuilder adminLabel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminLabel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `admin_project` on this resource
     */
    public NamespacePermissionsCgBuilder adminProject() {
        return $_field("adminProject");
    }

    /**
     * If `true`, the user can perform `admin_project` on this resource
     */
    public NamespacePermissionsCgBuilder adminProject(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("adminProject", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `bulk_admin_epic` on this resource
     */
    public NamespacePermissionsCgBuilder bulkAdminEpic() {
        return $_field("bulkAdminEpic");
    }

    /**
     * If `true`, the user can perform `bulk_admin_epic` on this resource
     */
    public NamespacePermissionsCgBuilder bulkAdminEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bulkAdminEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_epic` on this resource
     */
    public NamespacePermissionsCgBuilder createEpic() {
        return $_field("createEpic");
    }

    /**
     * If `true`, the user can perform `create_epic` on this resource
     */
    public NamespacePermissionsCgBuilder createEpic(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createEpic", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_label` on this resource
     */
    public NamespacePermissionsCgBuilder createLabel() {
        return $_field("createLabel");
    }

    /**
     * If `true`, the user can perform `create_label` on this resource
     */
    public NamespacePermissionsCgBuilder createLabel(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createLabel", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public NamespacePermissionsCgBuilder createProjects() {
        return $_field("createProjects");
    }

    /**
     * If `true`, the user can perform `create_projects` on this resource
     */
    public NamespacePermissionsCgBuilder createProjects(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createProjects", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_saved_view` on this resource
     */
    public NamespacePermissionsCgBuilder createSavedView() {
        return $_field("createSavedView");
    }

    /**
     * If `true`, the user can perform `create_saved_view` on this resource
     */
    public NamespacePermissionsCgBuilder createSavedView(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createSavedView", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `create_work_item` on this resource
     */
    public NamespacePermissionsCgBuilder createWorkItem() {
        return $_field("createWorkItem");
    }

    /**
     * If `true`, the user can perform `create_work_item` on this resource
     */
    public NamespacePermissionsCgBuilder createWorkItem(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createWorkItem", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public NamespacePermissionsCgBuilder generateDescription() {
        return $_field("generateDescription");
    }

    /**
     * If `true`, the user can perform `generate_description` on this resource
     */
    public NamespacePermissionsCgBuilder generateDescription(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generateDescription", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `import_issues` on this resource
     */
    public NamespacePermissionsCgBuilder importIssues() {
        return $_field("importIssues");
    }

    /**
     * If `true`, the user can perform `import_issues` on this resource
     */
    public NamespacePermissionsCgBuilder importIssues(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importIssues", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `import_work_items` on this resource
     */
    public NamespacePermissionsCgBuilder importWorkItems() {
        return $_field("importWorkItems");
    }

    /**
     * If `true`, the user can perform `import_work_items` on this resource
     */
    public NamespacePermissionsCgBuilder importWorkItems(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("importWorkItems", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can read CRM contacts.
     */
    public NamespacePermissionsCgBuilder readCrmContact() {
        return $_field("readCrmContact");
    }

    /**
     * If `true`, the user can read CRM contacts.
     */
    public NamespacePermissionsCgBuilder readCrmContact(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmContact", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can read CRM organizations.
     */
    public NamespacePermissionsCgBuilder readCrmOrganization() {
        return $_field("readCrmOrganization");
    }

    /**
     * If `true`, the user can read CRM organizations.
     */
    public NamespacePermissionsCgBuilder readCrmOrganization(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readCrmOrganization", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can perform `read_namespace` on this resource
     */
    public NamespacePermissionsCgBuilder readNamespace() {
        return $_field("readNamespace");
    }

    /**
     * If `true`, the user can perform `read_namespace` on this resource
     */
    public NamespacePermissionsCgBuilder readNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * If `true`, the user can set work item metadata for new work items.
     */
    public NamespacePermissionsCgBuilder setNewWorkItemMetadata() {
        return $_field("setNewWorkItemMetadata");
    }

    /**
     * If `true`, the user can set work item metadata for new work items.
     */
    public NamespacePermissionsCgBuilder setNewWorkItemMetadata(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("setNewWorkItemMetadata", new CgFieldBuilder.WithoutArgs(), options);
    }
}
