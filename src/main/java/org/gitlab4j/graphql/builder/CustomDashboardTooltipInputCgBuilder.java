package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Tooltip displayed on a dashboard panel.
 */
public class CustomDashboardTooltipInputCgBuilder extends CgInputBuilder<CustomDashboardTooltipInputCgBuilder> {

    public CustomDashboardTooltipInputCgBuilder() {
        super("CustomDashboardTooltipInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardTooltipInputCgBuilder $_addAllFields() {
        $_field("description");
        $_field("descriptionLink");
        return this;
    }

    /**
     * Tooltip text. Must include %{linkStart} and %{linkEnd} if descriptionLink is set.
     */
    public CustomDashboardTooltipInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Tooltip text. Must include %{linkStart} and %{linkEnd} if descriptionLink is set.
     */
    public CustomDashboardTooltipInputCgBuilder description(Consumer<CgInputFieldBuilder> options) {
        return $_field("description", options);
    }

    /**
     * URI linked from within the tooltip description.
     */
    public CustomDashboardTooltipInputCgBuilder descriptionLink() {
        return $_field("descriptionLink");
    }

    /**
     * URI linked from within the tooltip description.
     */
    public CustomDashboardTooltipInputCgBuilder descriptionLink(Consumer<CgInputFieldBuilder> options) {
        return $_field("descriptionLink", options);
    }
}
