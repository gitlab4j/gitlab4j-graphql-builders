package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * GitLab built-in analytics dashboard (read-only)
 */
public class CustomSystemDashboardCgBuilder extends CgTypeBuilder<CustomSystemDashboardCgBuilder> {

    public CustomSystemDashboardCgBuilder() {
        super("CustomSystemDashboard");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomSystemDashboardCgBuilder $_addAllFields() {
        $_field("config");
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("slug");
        $_field("system");
        return this;
    }

    /**
     * Dashboard layout and widget configuration.
     */
    public CustomSystemDashboardCgBuilder config() {
        return $_field("config");
    }

    /**
     * Dashboard layout and widget configuration.
     */
    public CustomSystemDashboardCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomSystemDashboardCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomSystemDashboardCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomSystemDashboardCgBuilder description() {
        return $_field("description");
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomSystemDashboardCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the dashboard.
     */
    public CustomSystemDashboardCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the dashboard.
     */
    public CustomSystemDashboardCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the dashboard.
     */
    public CustomSystemDashboardCgBuilder name() {
        return $_field("name");
    }

    /**
     * Display name of the dashboard.
     */
    public CustomSystemDashboardCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dashboard url slug.
     */
    public CustomSystemDashboardCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Dashboard url slug.
     */
    public CustomSystemDashboardCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomSystemDashboardCgBuilder system() {
        return $_field("system");
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomSystemDashboardCgBuilder system(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("system", new CgFieldBuilder.WithoutArgs(), options);
    }
}
