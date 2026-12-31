package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomizableDashboardPanelEdgeCgBuilder extends CgTypeBuilder<CustomizableDashboardPanelEdgeCgBuilder> {

    public CustomizableDashboardPanelEdgeCgBuilder() {
        super("CustomizableDashboardPanelEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardPanelEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardPanelEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardPanelEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardPanelEdgeCgBuilder node(Consumer<CustomizableDashboardPanelCgBuilder> selection) {
        return $_field("node", new CustomizableDashboardPanelCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardPanelEdgeCgBuilder node(CustomizableDashboardPanelCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardPanelEdgeCgBuilder node(Consumer<CustomizableDashboardPanelCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomizableDashboardPanelCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardPanelEdgeCgBuilder node(CustomizableDashboardPanelCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
