package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Position and size of a panel within the dashboard grid.
 */
public class CustomDashboardGridAttributesInputCgBuilder extends CgInputBuilder<CustomDashboardGridAttributesInputCgBuilder> {

    public CustomDashboardGridAttributesInputCgBuilder() {
        super("CustomDashboardGridAttributesInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardGridAttributesInputCgBuilder $_addAllFields() {
        $_field("height");
        $_field("maxHeight");
        $_field("maxWidth");
        $_field("minHeight");
        $_field("minWidth");
        $_field("width");
        $_field("xPos");
        $_field("yPos");
        return this;
    }

    /**
     * Number of grid rows the panel spans.
     */
    public CustomDashboardGridAttributesInputCgBuilder height() {
        return $_field("height");
    }

    /**
     * Number of grid rows the panel spans.
     */
    public CustomDashboardGridAttributesInputCgBuilder height(Consumer<CgInputFieldBuilder> options) {
        return $_field("height", options);
    }

    /**
     * Maximum height the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder maxHeight() {
        return $_field("maxHeight");
    }

    /**
     * Maximum height the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder maxHeight(Consumer<CgInputFieldBuilder> options) {
        return $_field("maxHeight", options);
    }

    /**
     * Maximum width the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder maxWidth() {
        return $_field("maxWidth");
    }

    /**
     * Maximum width the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder maxWidth(Consumer<CgInputFieldBuilder> options) {
        return $_field("maxWidth", options);
    }

    /**
     * Minimum height the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder minHeight() {
        return $_field("minHeight");
    }

    /**
     * Minimum height the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder minHeight(Consumer<CgInputFieldBuilder> options) {
        return $_field("minHeight", options);
    }

    /**
     * Minimum width the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder minWidth() {
        return $_field("minWidth");
    }

    /**
     * Minimum width the panel can be resized to.
     */
    public CustomDashboardGridAttributesInputCgBuilder minWidth(Consumer<CgInputFieldBuilder> options) {
        return $_field("minWidth", options);
    }

    /**
     * Number of grid columns the panel spans.
     */
    public CustomDashboardGridAttributesInputCgBuilder width() {
        return $_field("width");
    }

    /**
     * Number of grid columns the panel spans.
     */
    public CustomDashboardGridAttributesInputCgBuilder width(Consumer<CgInputFieldBuilder> options) {
        return $_field("width", options);
    }

    /**
     * Horizontal grid position of the panel.
     */
    public CustomDashboardGridAttributesInputCgBuilder xPos() {
        return $_field("xPos");
    }

    /**
     * Horizontal grid position of the panel.
     */
    public CustomDashboardGridAttributesInputCgBuilder xPos(Consumer<CgInputFieldBuilder> options) {
        return $_field("xPos", options);
    }

    /**
     * Vertical grid position of the panel.
     */
    public CustomDashboardGridAttributesInputCgBuilder yPos() {
        return $_field("yPos");
    }

    /**
     * Vertical grid position of the panel.
     */
    public CustomDashboardGridAttributesInputCgBuilder yPos(Consumer<CgInputFieldBuilder> options) {
        return $_field("yPos", options);
    }
}
