package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a view that can be selected within a customizable dashboard panel.
 */
public class CustomizableDashboardPanelViewCgBuilder extends CgTypeBuilder<CustomizableDashboardPanelViewCgBuilder> {

    public CustomizableDashboardPanelViewCgBuilder() {
        super("CustomizableDashboardPanelView");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardPanelViewCgBuilder $_addAllFields() {
        $_field("text");
        return this;
    }

    /**
     * Label shown in the segmented control for the view.
     */
    public CustomizableDashboardPanelViewCgBuilder text() {
        return $_field("text");
    }

    /**
     * Label shown in the segmented control for the view.
     */
    public CustomizableDashboardPanelViewCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualization rendered when the view is selected.
     */
    public CustomizableDashboardPanelViewCgBuilder visualization(Consumer<CustomizableDashboardVisualizationCgBuilder> selection) {
        return $_field("visualization", new CustomizableDashboardVisualizationCgBuilder(), selection);
    }

    /**
     * Visualization rendered when the view is selected.
     */
    public CustomizableDashboardPanelViewCgBuilder visualization(CustomizableDashboardVisualizationCgBuilder selection) {
        return $_field("visualization", selection);
    }

    /**
     * Visualization rendered when the view is selected.
     */
    public CustomizableDashboardPanelViewCgBuilder visualization(Consumer<CustomizableDashboardVisualizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visualization", new CustomizableDashboardVisualizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Visualization rendered when the view is selected.
     */
    public CustomizableDashboardPanelViewCgBuilder visualization(CustomizableDashboardVisualizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("visualization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
