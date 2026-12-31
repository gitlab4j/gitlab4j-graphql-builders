package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Display options for a dashboard panel.
 */
public class CustomDashboardPanelOptionsInputCgBuilder extends CgInputBuilder<CustomDashboardPanelOptionsInputCgBuilder> {

    public CustomDashboardPanelOptionsInputCgBuilder() {
        super("CustomDashboardPanelOptionsInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardPanelOptionsInputCgBuilder $_addAllFields() {
        $_field("decimalPlaces");
        return this;
    }

    /**
     * Number of decimal places to display for numeric values.
     */
    public CustomDashboardPanelOptionsInputCgBuilder decimalPlaces() {
        return $_field("decimalPlaces");
    }

    /**
     * Number of decimal places to display for numeric values.
     */
    public CustomDashboardPanelOptionsInputCgBuilder decimalPlaces(Consumer<CgInputFieldBuilder> options) {
        return $_field("decimalPlaces", options);
    }
}
