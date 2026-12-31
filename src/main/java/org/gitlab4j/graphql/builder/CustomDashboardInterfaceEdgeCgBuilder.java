package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CustomDashboardInterfaceEdgeCgBuilder extends CgTypeBuilder<CustomDashboardInterfaceEdgeCgBuilder> {

    public CustomDashboardInterfaceEdgeCgBuilder() {
        super("CustomDashboardInterfaceEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomDashboardInterfaceEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomDashboardInterfaceEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CustomDashboardInterfaceEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomDashboardInterfaceEdgeCgBuilder node(Consumer<CustomDashboardInterfaceCgBuilder> selection) {
        return $_field("node", new CustomDashboardInterfaceCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomDashboardInterfaceEdgeCgBuilder node(CustomDashboardInterfaceCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomDashboardInterfaceEdgeCgBuilder node(Consumer<CustomDashboardInterfaceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CustomDashboardInterfaceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CustomDashboardInterfaceEdgeCgBuilder node(CustomDashboardInterfaceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
