package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a customizable dashboard panel.
 */
public class CustomizableDashboardPanelCgBuilder extends CgTypeBuilder<CustomizableDashboardPanelCgBuilder> {

    public CustomizableDashboardPanelCgBuilder() {
        super("CustomizableDashboardPanel");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardPanelCgBuilder $_addAllFields() {
        $_field("gridAttributes");
        $_field("queryOverrides");
        $_field("title");
        $_field("titleIcon");
        return this;
    }

    /**
     * Description of the position and size of the panel.
     */
    public CustomizableDashboardPanelCgBuilder gridAttributes() {
        return $_field("gridAttributes");
    }

    /**
     * Description of the position and size of the panel.
     */
    public CustomizableDashboardPanelCgBuilder gridAttributes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("gridAttributes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overrides for the visualization query object.
     */
    public CustomizableDashboardPanelCgBuilder queryOverrides() {
        return $_field("queryOverrides");
    }

    /**
     * Overrides for the visualization query object.
     */
    public CustomizableDashboardPanelCgBuilder queryOverrides(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("queryOverrides", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the panel.
     */
    public CustomizableDashboardPanelCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the panel.
     */
    public CustomizableDashboardPanelCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Icon displayed next to the title of the panel.
     */
    public CustomizableDashboardPanelCgBuilder titleIcon() {
        return $_field("titleIcon");
    }

    /**
     * Icon displayed next to the title of the panel.
     */
    public CustomizableDashboardPanelCgBuilder titleIcon(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("titleIcon", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tooltip for the panel containing descriptive text and an optional link.
     */
    public CustomizableDashboardPanelCgBuilder tooltip(Consumer<CustomizableDashboardPanelTooltipCgBuilder> selection) {
        return $_field("tooltip", new CustomizableDashboardPanelTooltipCgBuilder(), selection);
    }

    /**
     * Tooltip for the panel containing descriptive text and an optional link.
     */
    public CustomizableDashboardPanelCgBuilder tooltip(CustomizableDashboardPanelTooltipCgBuilder selection) {
        return $_field("tooltip", selection);
    }

    /**
     * Tooltip for the panel containing descriptive text and an optional link.
     */
    public CustomizableDashboardPanelCgBuilder tooltip(Consumer<CustomizableDashboardPanelTooltipCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tooltip", new CustomizableDashboardPanelTooltipCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tooltip for the panel containing descriptive text and an optional link.
     */
    public CustomizableDashboardPanelCgBuilder tooltip(CustomizableDashboardPanelTooltipCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tooltip", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualizations the user can switch between within the panel.
     */
    public CustomizableDashboardPanelCgBuilder views(Consumer<CustomizableDashboardPanelViewCgBuilder> selection) {
        return $_field("views", new CustomizableDashboardPanelViewCgBuilder(), selection);
    }

    /**
     * Visualizations the user can switch between within the panel.
     */
    public CustomizableDashboardPanelCgBuilder views(CustomizableDashboardPanelViewCgBuilder selection) {
        return $_field("views", selection);
    }

    /**
     * Visualizations the user can switch between within the panel.
     */
    public CustomizableDashboardPanelCgBuilder views(Consumer<CustomizableDashboardPanelViewCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("views", new CustomizableDashboardPanelViewCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualizations the user can switch between within the panel.
     */
    public CustomizableDashboardPanelCgBuilder views(CustomizableDashboardPanelViewCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("views", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualization of the panel.
     */
    public CustomizableDashboardPanelCgBuilder visualization(Consumer<CustomizableDashboardVisualizationCgBuilder> selection) {
        return $_field("visualization", new CustomizableDashboardVisualizationCgBuilder(), selection);
    }

    /**
     * Visualization of the panel.
     */
    public CustomizableDashboardPanelCgBuilder visualization(CustomizableDashboardVisualizationCgBuilder selection) {
        return $_field("visualization", selection);
    }

    /**
     * Visualization of the panel.
     */
    public CustomizableDashboardPanelCgBuilder visualization(Consumer<CustomizableDashboardVisualizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visualization", new CustomizableDashboardVisualizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualization of the panel.
     */
    public CustomizableDashboardPanelCgBuilder visualization(CustomizableDashboardVisualizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visualization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
