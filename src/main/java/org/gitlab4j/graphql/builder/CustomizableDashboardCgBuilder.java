package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a customizable dashboard.
 */
public class CustomizableDashboardCgBuilder extends CgTypeBuilder<CustomizableDashboardCgBuilder> {

    public CustomizableDashboardCgBuilder() {
        super("CustomizableDashboard");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardCgBuilder $_addAllFields() {
        $_field("category");
        $_field("description");
        $_field("errors");
        $_field("filters");
        $_field("slug");
        $_field("title");
        $_field("userDefined");
        return this;
    }

    /**
     * Category of dashboard.
     */
    public CustomizableDashboardCgBuilder category() {
        return $_field("category");
    }

    /**
     * Category of dashboard.
     */
    public CustomizableDashboardCgBuilder category(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("category", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project which contains the dashboard definition.
     */
    public CustomizableDashboardCgBuilder configurationProject(Consumer<ProjectCgBuilder> selection) {
        return $_field("configurationProject", new ProjectCgBuilder(), selection);
    }

    /**
     * Project which contains the dashboard definition.
     */
    public CustomizableDashboardCgBuilder configurationProject(ProjectCgBuilder selection) {
        return $_field("configurationProject", selection);
    }

    /**
     * Project which contains the dashboard definition.
     */
    public CustomizableDashboardCgBuilder configurationProject(Consumer<ProjectCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configurationProject", new ProjectCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Project which contains the dashboard definition.
     */
    public CustomizableDashboardCgBuilder configurationProject(ProjectCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("configurationProject", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the dashboard.
     */
    public CustomizableDashboardCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the dashboard.
     */
    public CustomizableDashboardCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Errors on yaml definition.
     */
    public CustomizableDashboardCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Errors on yaml definition.
     */
    public CustomizableDashboardCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dashboard global filters.
     */
    public CustomizableDashboardCgBuilder filters() {
        return $_field("filters");
    }

    /**
     * Dashboard global filters.
     */
    public CustomizableDashboardCgBuilder filters(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filters", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Grid cell height of the dashboard. Introduced in GitLab 18.9: Status: Experiment.
     */
    public CustomizableDashboardCgBuilder gridHeight() {
        return $_field("gridHeight");
    }

    /**
     * Grid cell height of the dashboard. Introduced in GitLab 18.9: Status: Experiment.
     */
    public CustomizableDashboardCgBuilder gridHeight(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gridHeight", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Panels shown on the dashboard.
     */
    public CustomizableDashboardCgBuilder panels(Consumer<CustomizableDashboardPanelConnectionCgBuilder> selection) {
        return $_field("panels", new CustomizableDashboardPanelConnectionCgBuilder(), selection);
    }

    /**
     * Panels shown on the dashboard.
     */
    public CustomizableDashboardCgBuilder panels(CustomizableDashboardPanelConnectionCgBuilder selection) {
        return $_field("panels", selection);
    }

    /**
     * Panels shown on the dashboard.
     */
    public CustomizableDashboardCgBuilder panels(Consumer<CustomizableDashboardPanelConnectionCgBuilder> selection, Consumer<PanelsArgs> options) {
        return $_field("panels", new CustomizableDashboardPanelConnectionCgBuilder(), selection, new PanelsArgs(), options);
    }

    /**
     * Panels shown on the dashboard.
     */
    public CustomizableDashboardCgBuilder panels(CustomizableDashboardPanelConnectionCgBuilder selection, Consumer<PanelsArgs> options) {
        return $_field("panels", selection, new PanelsArgs(), options);
    }

    /**
     * Slug of the dashboard.
     */
    public CustomizableDashboardCgBuilder slug() {
        return $_field("slug");
    }

    /**
     * Slug of the dashboard.
     */
    public CustomizableDashboardCgBuilder slug(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("slug", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the dashboard. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CustomizableDashboardCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the dashboard. Introduced in GitLab 17.0: Status: Experiment.
     */
    public CustomizableDashboardCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the dashboard.
     */
    public CustomizableDashboardCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the dashboard.
     */
    public CustomizableDashboardCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the dashboard is user-defined or provided by GitLab.
     */
    public CustomizableDashboardCgBuilder userDefined() {
        return $_field("userDefined");
    }

    /**
     * Indicates whether the dashboard is user-defined or provided by GitLab.
     */
    public CustomizableDashboardCgBuilder userDefined(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userDefined", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>panels</code>. The required ones are always parameters of the method.
     */
    public static class PanelsArgs extends CgFieldBuilder<PanelsArgs> {

        public PanelsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PanelsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PanelsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PanelsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PanelsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PanelsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PanelsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PanelsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PanelsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
