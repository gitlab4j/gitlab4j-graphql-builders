package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Customizable analytics dashboard
 */
public class CustomDashboardCgBuilder extends CgTypeBuilder<CustomDashboardCgBuilder> {

    public CustomDashboardCgBuilder() {
        super("CustomDashboard");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomDashboardCgBuilder $_addAllFields() {
        $_field("config");
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("lockVersion");
        $_field("name");
        $_field("slug");
        $_field("system");
        $_field("updatedAt");
        return this;
    }

    /**
     * Dashboard layout and widget configuration.
     */
    public CustomDashboardCgBuilder config() {
        return $_field("config");
    }

    /**
     * Dashboard layout and widget configuration.
     */
    public CustomDashboardCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomDashboardCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomDashboardCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the dashboard.
     */
    public CustomDashboardCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who created the dashboard.
     */
    public CustomDashboardCgBuilder createdBy(UserCoreCgBuilder selection) {
        return $_field("createdBy", selection);
    }

    /**
     * User who created the dashboard.
     */
    public CustomDashboardCgBuilder createdBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who created the dashboard.
     */
    public CustomDashboardCgBuilder createdBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomDashboardCgBuilder description() {
        return $_field("description");
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomDashboardCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the custom dashboard.
     */
    public CustomDashboardCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the custom dashboard.
     */
    public CustomDashboardCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version used for optimistic concurrency control.
     */
    public CustomDashboardCgBuilder lockVersion() {
        return $_field("lockVersion");
    }

    /**
     * Version used for optimistic concurrency control.
     */
    public CustomDashboardCgBuilder lockVersion(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lockVersion", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the dashboard.
     */
    public CustomDashboardCgBuilder name() {
        return $_field("name");
    }

    /**
     * Display name of the dashboard.
     */
    public CustomDashboardCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder namespace(Consumer<NamespaceCgBuilder> selection) {
        return $_field("namespace", new NamespaceCgBuilder(), selection);
    }

    /**
     * Namespace scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder namespace(NamespaceCgBuilder selection) {
        return $_field("namespace", selection);
    }

    /**
     * Namespace scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder namespace(Consumer<NamespaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new NamespaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder namespace(NamespaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization that owns the dashboard.
     */
    public CustomDashboardCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Organization that owns the dashboard.
     */
    public CustomDashboardCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization that owns the dashboard.
     */
    public CustomDashboardCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization that owns the dashboard.
     */
    public CustomDashboardCgBuilder organization(OrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder project(Consumer<ProjectCgBuilder> selection) {
        return $_field("project", new ProjectCgBuilder(), selection);
    }

    /**
     * Project scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder project(ProjectCgBuilder selection) {
        return $_field("project", selection);
    }

    /**
     * Project scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder project(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project scope of the dashboard, if any.
     */
    public CustomDashboardCgBuilder project(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("project", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dashboard url slug.
     */
    public CustomDashboardCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Dashboard url slug.
     */
    public CustomDashboardCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomDashboardCgBuilder system() {
        return $_field("system");
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomDashboardCgBuilder system(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("system", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the dashboard was last updated.
     */
    public CustomDashboardCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the dashboard was last updated.
     */
    public CustomDashboardCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last updated the dashboard.
     */
    public CustomDashboardCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection);
    }

    /**
     * User who last updated the dashboard.
     */
    public CustomDashboardCgBuilder updatedBy(UserCoreCgBuilder selection) {
        return $_field("updatedBy", selection);
    }

    /**
     * User who last updated the dashboard.
     */
    public CustomDashboardCgBuilder updatedBy(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User who last updated the dashboard.
     */
    public CustomDashboardCgBuilder updatedBy(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedBy", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
