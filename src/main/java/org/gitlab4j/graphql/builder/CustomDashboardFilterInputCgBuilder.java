package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Toggleable dashboard-level filter.
 */
public class CustomDashboardFilterInputCgBuilder extends CgInputBuilder<CustomDashboardFilterInputCgBuilder> {

    public CustomDashboardFilterInputCgBuilder() {
        super("CustomDashboardFilterInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardFilterInputCgBuilder $_addAllFields() {
        $_field("enabled");
        return this;
    }

    /**
     * Whether the filter is enabled.
     */
    public CustomDashboardFilterInputCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Whether the filter is enabled.
     */
    public CustomDashboardFilterInputCgBuilder enabled(Consumer<CgInputFieldBuilder> options) {
        return $_field("enabled", options);
    }
}
