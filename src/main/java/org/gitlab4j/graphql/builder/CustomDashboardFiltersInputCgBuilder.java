package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Filter controls available on the dashboard.
 */
public class CustomDashboardFiltersInputCgBuilder extends CgInputBuilder<CustomDashboardFiltersInputCgBuilder> {

    public CustomDashboardFiltersInputCgBuilder() {
        super("CustomDashboardFiltersInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardFiltersInputCgBuilder $_addAllFields() {
        $_field("dateRange");
        $_field("excludeAnonymousUsers");
        $_field("filteredSearch");
        $_field("projects");
        return this;
    }

    /**
     * Date range filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder dateRange() {
        return $_field("dateRange");
    }

    /**
     * Date range filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder dateRange(Consumer<CustomDashboardDateRangeFilterInputCgBuilder> selection) {
        return $_field("dateRange", new CustomDashboardDateRangeFilterInputCgBuilder(), selection);
    }

    /**
     * Date range filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder dateRange(Consumer<CustomDashboardDateRangeFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("dateRange", new CustomDashboardDateRangeFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filter to exclude anonymous users from metrics.
     */
    public CustomDashboardFiltersInputCgBuilder excludeAnonymousUsers() {
        return $_field("excludeAnonymousUsers");
    }

    /**
     * Filter to exclude anonymous users from metrics.
     */
    public CustomDashboardFiltersInputCgBuilder excludeAnonymousUsers(Consumer<CustomDashboardFilterInputCgBuilder> selection) {
        return $_field("excludeAnonymousUsers", new CustomDashboardFilterInputCgBuilder(), selection);
    }

    /**
     * Filter to exclude anonymous users from metrics.
     */
    public CustomDashboardFiltersInputCgBuilder excludeAnonymousUsers(Consumer<CustomDashboardFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("excludeAnonymousUsers", new CustomDashboardFilterInputCgBuilder(), selection, options);
    }

    /**
     * Filtered search configuration.
     */
    public CustomDashboardFiltersInputCgBuilder filteredSearch() {
        return $_field("filteredSearch");
    }

    /**
     * Filtered search configuration.
     */
    public CustomDashboardFiltersInputCgBuilder filteredSearch(Consumer<CustomDashboardFilteredSearchFilterInputCgBuilder> selection) {
        return $_field("filteredSearch", new CustomDashboardFilteredSearchFilterInputCgBuilder(), selection);
    }

    /**
     * Filtered search configuration.
     */
    public CustomDashboardFiltersInputCgBuilder filteredSearch(Consumer<CustomDashboardFilteredSearchFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("filteredSearch", new CustomDashboardFilteredSearchFilterInputCgBuilder(), selection, options);
    }

    /**
     * Project filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder projects() {
        return $_field("projects");
    }

    /**
     * Project filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder projects(Consumer<CustomDashboardFilterInputCgBuilder> selection) {
        return $_field("projects", new CustomDashboardFilterInputCgBuilder(), selection);
    }

    /**
     * Project filter configuration.
     */
    public CustomDashboardFiltersInputCgBuilder projects(Consumer<CustomDashboardFilterInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("projects", new CustomDashboardFilterInputCgBuilder(), selection, options);
    }
}
