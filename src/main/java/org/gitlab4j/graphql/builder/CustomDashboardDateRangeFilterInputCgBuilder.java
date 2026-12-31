package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Date range filter configuration for the dashboard.
 */
public class CustomDashboardDateRangeFilterInputCgBuilder extends CgInputBuilder<CustomDashboardDateRangeFilterInputCgBuilder> {

    public CustomDashboardDateRangeFilterInputCgBuilder() {
        super("CustomDashboardDateRangeFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder $_addAllFields() {
        $_field("defaultOption");
        $_field("enabled");
        $_field("numberOfDaysLimit");
        $_field("options");
        return this;
    }

    /**
     * Default selected date range option.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder defaultOption() {
        return $_field("defaultOption");
    }

    /**
     * Default selected date range option.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder defaultOption(Consumer<CgInputFieldBuilder> options) {
        return $_field("defaultOption", options);
    }

    /**
     * Whether the date range filter is enabled.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the date range filter is enabled.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }

    /**
     * Maximum number of days allowed in a custom range.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder numberOfDaysLimit() {
        return $_field("numberOfDaysLimit");
    }

    /**
     * Maximum number of days allowed in a custom range.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder numberOfDaysLimit(Consumer<CgInputFieldBuilder> options) {
        return $_field("numberOfDaysLimit", options);
    }

    /**
     * Preset date range options to display.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder options() {
        return $_field("options");
    }

    /**
     * Preset date range options to display.
     */
    public CustomDashboardDateRangeFilterInputCgBuilder options(Consumer<CgInputFieldBuilder> options) {
        return $_field("options", options);
    }
}
