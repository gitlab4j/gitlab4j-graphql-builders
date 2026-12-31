package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration input for a custom analytics dashboard.
 */
public class CustomDashboardConfigInputCgBuilder extends CgInputBuilder<CustomDashboardConfigInputCgBuilder> {

    public CustomDashboardConfigInputCgBuilder() {
        super("CustomDashboardConfigInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardConfigInputCgBuilder $_addAllFields() {
        $_field("description");
        $_field("filters");
        $_field("gridHeight");
        $_field("panels");
        $_field("status");
        $_field("title");
        return this;
    }

    /**
     * Description of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * Filter controls available on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder filters() {
        return $_field("filters");
    }

    /**
     * Filter controls available on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder filters(Consumer<CustomDashboardFiltersInputCgBuilder> selection) {
        return $_field("filters", new CustomDashboardFiltersInputCgBuilder(), selection);
    }

    /**
     * Filter controls available on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder filters(Consumer<CustomDashboardFiltersInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("filters", new CustomDashboardFiltersInputCgBuilder(), selection, options);
    }

    /**
     * Grid height display mode.
     */
    public CustomDashboardConfigInputCgBuilder gridHeight() {
        return $_field("gridHeight");
    }

    /**
     * Grid height display mode.
     */
    public CustomDashboardConfigInputCgBuilder gridHeight(Consumer<CgInputFieldBuilder> options) {
        return $_field("gridHeight", options);
    }

    /**
     * Panels to display on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder panels() {
        return $_field("panels");
    }

    /**
     * Panels to display on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder panels(Consumer<CustomDashboardPanelInputCgBuilder> selection) {
        return $_field("panels", new CustomDashboardPanelInputCgBuilder(), selection);
    }

    /**
     * Panels to display on the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder panels(Consumer<CustomDashboardPanelInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("panels", new CustomDashboardPanelInputCgBuilder(), selection, options);
    }

    /**
     * Maturity status of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder status() {
        return $_field("status");
    }

    /**
     * Maturity status of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder status(Consumer<CgInputFieldBuilder> options) {
        return $_field("status", options);
    }

    /**
     * Display title of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display title of the dashboard.
     */
    public CustomDashboardConfigInputCgBuilder title(Consumer<CgInputFieldBuilder> options) {
        return $_field("title", options);
    }
}
