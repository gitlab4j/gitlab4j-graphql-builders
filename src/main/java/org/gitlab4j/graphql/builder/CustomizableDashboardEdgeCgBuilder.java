package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomizableDashboardEdgeCgBuilder extends CgTypeBuilder<CustomizableDashboardEdgeCgBuilder> {

    public CustomizableDashboardEdgeCgBuilder() {
        super("CustomizableDashboardEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomizableDashboardEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomizableDashboardEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardEdgeCgBuilder node(Consumer<CustomizableDashboardCgBuilder> selection) {
        return $_field("node", new CustomizableDashboardCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardEdgeCgBuilder node(CustomizableDashboardCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardEdgeCgBuilder node(Consumer<CustomizableDashboardCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomizableDashboardCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomizableDashboardEdgeCgBuilder node(CustomizableDashboardCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
