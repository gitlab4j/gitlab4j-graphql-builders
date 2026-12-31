package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomDashboardInterfaceCgBuilder extends CgTypeBuilder<CustomDashboardInterfaceCgBuilder> {

    public CustomDashboardInterfaceCgBuilder() {
        super("CustomDashboardInterface");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomDashboardInterfaceCgBuilder $_addAllFields() {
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
    public CustomDashboardInterfaceCgBuilder config() {
        return $_field("config");
    }

    /**
     * Dashboard layout and widget configuration.
     */
    public CustomDashboardInterfaceCgBuilder config(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("config", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomDashboardInterfaceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the dashboard was created.
     */
    public CustomDashboardInterfaceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Optional summary or purpose of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Display name of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Display name of the dashboard.
     */
    public CustomDashboardInterfaceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dashboard url slug.
     */
    public CustomDashboardInterfaceCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Dashboard url slug.
     */
    public CustomDashboardInterfaceCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomDashboardInterfaceCgBuilder system() {
        return $_field("system");
    }

    /**
     * Whether the dashboard is a built-in GitLab dashboard.
     */
    public CustomDashboardInterfaceCgBuilder system(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("system", new CgFieldBuilder.WithoutArgs(), options);
    }

    public CustomDashboardInterfaceCgBuilder $_onCustomDashboard(Consumer<CustomDashboardCgBuilder> selection) {
        return $_on(new CustomDashboardCgBuilder(), selection);
    }

    public CustomDashboardInterfaceCgBuilder $_onCustomDashboard(CustomDashboardCgBuilder selection) {
        return $_on(selection);
    }

    public CustomDashboardInterfaceCgBuilder $_onCustomSystemDashboard(Consumer<CustomSystemDashboardCgBuilder> selection) {
        return $_on(new CustomSystemDashboardCgBuilder(), selection);
    }

    public CustomDashboardInterfaceCgBuilder $_onCustomSystemDashboard(CustomSystemDashboardCgBuilder selection) {
        return $_on(selection);
    }
}
