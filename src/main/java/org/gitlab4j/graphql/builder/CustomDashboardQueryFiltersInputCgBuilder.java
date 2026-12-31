package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Filters applied to the underlying visualization query.
 */
public class CustomDashboardQueryFiltersInputCgBuilder extends CgInputBuilder<CustomDashboardQueryFiltersInputCgBuilder> {

    public CustomDashboardQueryFiltersInputCgBuilder() {
        super("CustomDashboardQueryFiltersInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardQueryFiltersInputCgBuilder $_addAllFields() {
        $_field("excludeMetrics");
        $_field("include");
        $_field("includeMetrics");
        $_field("labels");
        $_field("projectTopics");
        return this;
    }

    /**
     * Metrics to exclude from the query.
     */
    public CustomDashboardQueryFiltersInputCgBuilder excludeMetrics() {
        return $_field("excludeMetrics");
    }

    /**
     * Metrics to exclude from the query.
     */
    public CustomDashboardQueryFiltersInputCgBuilder excludeMetrics(Consumer<CgInputFieldBuilder> options) {
        return $_field("excludeMetrics", options);
    }

    /**
     * Additional include filters.
     */
    public CustomDashboardQueryFiltersInputCgBuilder include() {
        return $_field("include");
    }

    /**
     * Additional include filters.
     */
    public CustomDashboardQueryFiltersInputCgBuilder include(Consumer<CgInputFieldBuilder> options) {
        return $_field("include", options);
    }

    /**
     * Metrics to include in the query.
     */
    public CustomDashboardQueryFiltersInputCgBuilder includeMetrics() {
        return $_field("includeMetrics");
    }

    /**
     * Metrics to include in the query.
     */
    public CustomDashboardQueryFiltersInputCgBuilder includeMetrics(Consumer<CgInputFieldBuilder> options) {
        return $_field("includeMetrics", options);
    }

    /**
     * Labels to filter by.
     */
    public CustomDashboardQueryFiltersInputCgBuilder labels() {
        return $_field("labels");
    }

    /**
     * Labels to filter by.
     */
    public CustomDashboardQueryFiltersInputCgBuilder labels(Consumer<CgInputFieldBuilder> options) {
        return $_field("labels", options);
    }

    /**
     * Project topics to filter by.
     */
    public CustomDashboardQueryFiltersInputCgBuilder projectTopics() {
        return $_field("projectTopics");
    }

    /**
     * Project topics to filter by.
     */
    public CustomDashboardQueryFiltersInputCgBuilder projectTopics(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectTopics", options);
    }
}
