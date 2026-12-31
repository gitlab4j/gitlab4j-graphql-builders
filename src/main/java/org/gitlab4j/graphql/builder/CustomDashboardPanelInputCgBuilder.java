package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Single panel within a custom dashboard.
 */
public class CustomDashboardPanelInputCgBuilder extends CgInputBuilder<CustomDashboardPanelInputCgBuilder> {

    public CustomDashboardPanelInputCgBuilder() {
        super("CustomDashboardPanelInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardPanelInputCgBuilder $_addAllFields() {
        $_field("gridAttributes");
        $_field("options");
        $_field("queryOverrides");
        $_field("title");
        $_field("tooltip");
        $_field("visualization");
        $_field("visualizationConfig");
        return this;
    }

    /**
     * Grid position and size of the panel.
     */
    public CustomDashboardPanelInputCgBuilder gridAttributes() {
        return $_field("gridAttributes");
    }

    /**
     * Grid position and size of the panel.
     */
    public CustomDashboardPanelInputCgBuilder gridAttributes(Consumer<CustomDashboardGridAttributesInputCgBuilder> selection) {
        return $_field("gridAttributes", new CustomDashboardGridAttributesInputCgBuilder(), selection);
    }

    /**
     * Grid position and size of the panel.
     */
    public CustomDashboardPanelInputCgBuilder gridAttributes(Consumer<CustomDashboardGridAttributesInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("gridAttributes", new CustomDashboardGridAttributesInputCgBuilder(), selection, options);
    }

    /**
     * Display options for the panel.
     */
    public CustomDashboardPanelInputCgBuilder options() {
        return $_field("options");
    }

    /**
     * Display options for the panel.
     */
    public CustomDashboardPanelInputCgBuilder options(Consumer<CustomDashboardPanelOptionsInputCgBuilder> selection) {
        return $_field("options", new CustomDashboardPanelOptionsInputCgBuilder(), selection);
    }

    /**
     * Display options for the panel.
     */
    public CustomDashboardPanelInputCgBuilder options(Consumer<CustomDashboardPanelOptionsInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("options", new CustomDashboardPanelOptionsInputCgBuilder(), selection, options);
    }

    /**
     * Query overrides applied to the visualization.
     */
    public CustomDashboardPanelInputCgBuilder queryOverrides() {
        return $_field("queryOverrides");
    }

    /**
     * Query overrides applied to the visualization.
     */
    public CustomDashboardPanelInputCgBuilder queryOverrides(Consumer<CustomDashboardQueryOverridesInputCgBuilder> selection) {
        return $_field("queryOverrides", new CustomDashboardQueryOverridesInputCgBuilder(), selection);
    }

    /**
     * Query overrides applied to the visualization.
     */
    public CustomDashboardPanelInputCgBuilder queryOverrides(Consumer<CustomDashboardQueryOverridesInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("queryOverrides", new CustomDashboardQueryOverridesInputCgBuilder(), selection, options);
    }

    /**
     * Display title of the panel.
     */
    public CustomDashboardPanelInputCgBuilder title() {
        return $_field("title");
    }

    /**
     * Display title of the panel.
     */
    public CustomDashboardPanelInputCgBuilder title(Consumer<CgInputFieldBuilder> options) {
        return $_field("title", options);
    }

    /**
     * Tooltip for the panel.
     */
    public CustomDashboardPanelInputCgBuilder tooltip() {
        return $_field("tooltip");
    }

    /**
     * Tooltip for the panel.
     */
    public CustomDashboardPanelInputCgBuilder tooltip(Consumer<CustomDashboardTooltipInputCgBuilder> selection) {
        return $_field("tooltip", new CustomDashboardTooltipInputCgBuilder(), selection);
    }

    /**
     * Tooltip for the panel.
     */
    public CustomDashboardPanelInputCgBuilder tooltip(Consumer<CustomDashboardTooltipInputCgBuilder> selection, Consumer<CgInputFieldBuilder> options) {
        return $_field("tooltip", new CustomDashboardTooltipInputCgBuilder(), selection, options);
    }

    /**
     * ID of an existing visualization to render.
     */
    public CustomDashboardPanelInputCgBuilder visualization() {
        return $_field("visualization");
    }

    /**
     * ID of an existing visualization to render.
     */
    public CustomDashboardPanelInputCgBuilder visualization(Consumer<CgInputFieldBuilder> options) {
        return $_field("visualization", options);
    }

    /**
     * Inline visualization config object to render.
     */
    public CustomDashboardPanelInputCgBuilder visualizationConfig() {
        return $_field("visualizationConfig");
    }

    /**
     * Inline visualization config object to render.
     */
    public CustomDashboardPanelInputCgBuilder visualizationConfig(Consumer<CgInputFieldBuilder> options) {
        return $_field("visualizationConfig", options);
    }
}
