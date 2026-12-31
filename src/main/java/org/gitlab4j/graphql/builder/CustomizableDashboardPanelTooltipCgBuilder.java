package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Tooltip for a customizable dashboard panel.
 */
public class CustomizableDashboardPanelTooltipCgBuilder extends CgTypeBuilder<CustomizableDashboardPanelTooltipCgBuilder> {

    public CustomizableDashboardPanelTooltipCgBuilder() {
        super("CustomizableDashboardPanelTooltip");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardPanelTooltipCgBuilder $_addAllFields() {
        $_field("description");
        $_field("descriptionLink");
        return this;
    }

    /**
     * Popover text content. When `descriptionLink` is provided, must include %{linkStart} and %{linkEnd} placeholders around the link text.
     */
    public CustomizableDashboardPanelTooltipCgBuilder description() {
        return $_field("description");
    }

    /**
     * Popover text content. When `descriptionLink` is provided, must include %{linkStart} and %{linkEnd} placeholders around the link text.
     */
    public CustomizableDashboardPanelTooltipCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Optional URL for link insertion in the `description` between %{linkStart} and %{linkEnd} placeholders.
     */
    public CustomizableDashboardPanelTooltipCgBuilder descriptionLink() {
        return $_field("descriptionLink");
    }

    /**
     * Optional URL for link insertion in the `description` between %{linkStart} and %{linkEnd} placeholders.
     */
    public CustomizableDashboardPanelTooltipCgBuilder descriptionLink(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("descriptionLink", new CgFieldBuilder.WithoutArgs(), options);
    }
}
