package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Overrides applied to the visualization query at the panel level.
 */
public class CustomDashboardQueryOverridesInputCgBuilder extends CgInputBuilder<CustomDashboardQueryOverridesInputCgBuilder> {

    public CustomDashboardQueryOverridesInputCgBuilder() {
        super("CustomDashboardQueryOverridesInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardQueryOverridesInputCgBuilder $_addAllFields() {
        $_field("filters");
        $_field("namespace");
        $_field("timeDimensions");
        return this;
    }

    /**
     * Query filter overrides.
     */
    public CustomDashboardQueryOverridesInputCgBuilder filters() {
        return $_field("filters");
    }

    /**
     * Query filter overrides.
     */
    public CustomDashboardQueryOverridesInputCgBuilder filters(Consumer<CustomDashboardQueryFiltersInputCgBuilder> selection) {
        return $_field("filters", new CustomDashboardQueryFiltersInputCgBuilder(), selection);
    }

    /**
     * Query filter overrides.
     */
    public CustomDashboardQueryOverridesInputCgBuilder filters(Consumer<CustomDashboardQueryFiltersInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("filters", new CustomDashboardQueryFiltersInputCgBuilder(), selection, options);
    }

    /**
     * Namespace override for the query.
     */
    public CustomDashboardQueryOverridesInputCgBuilder namespace() {
        return $_field("namespace");
    }

    /**
     * Namespace override for the query.
     */
    public CustomDashboardQueryOverridesInputCgBuilder namespace(Consumer<CgInputFieldBuilder> options) {
        return $_field("namespace", options);
    }

    /**
     * Time dimension overrides for the query.
     */
    public CustomDashboardQueryOverridesInputCgBuilder timeDimensions() {
        return $_field("timeDimensions");
    }

    /**
     * Time dimension overrides for the query.
     */
    public CustomDashboardQueryOverridesInputCgBuilder timeDimensions(Consumer<CgInputFieldBuilder> options) {
        return $_field("timeDimensions", options);
    }
}
