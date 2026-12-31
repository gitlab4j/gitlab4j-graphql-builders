package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Filtered search filter configuration for the dashboard.
 */
public class CustomDashboardFilteredSearchFilterInputCgBuilder extends CgInputBuilder<CustomDashboardFilteredSearchFilterInputCgBuilder> {

    public CustomDashboardFilteredSearchFilterInputCgBuilder() {
        super("CustomDashboardFilteredSearchFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder $_addAllFields() {
        $_field("enabled");
        $_field("options");
        return this;
    }

    /**
     * Whether filtered search is enabled.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether filtered search is enabled.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }

    /**
     * Token options available in the filtered search.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder options() {
        return $_field("options");
    }

    /**
     * Token options available in the filtered search.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder options(Consumer<CustomDashboardFilteredSearchFilterOptionInputCgBuilder> selection) {
        return $_field("options", new CustomDashboardFilteredSearchFilterOptionInputCgBuilder(), selection);
    }

    /**
     * Token options available in the filtered search.
     */
    public CustomDashboardFilteredSearchFilterInputCgBuilder options(Consumer<CustomDashboardFilteredSearchFilterOptionInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("options", new CustomDashboardFilteredSearchFilterOptionInputCgBuilder(), selection, options);
    }
}
