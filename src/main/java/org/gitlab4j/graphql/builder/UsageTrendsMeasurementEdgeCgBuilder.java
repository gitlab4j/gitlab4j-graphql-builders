package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class UsageTrendsMeasurementEdgeCgBuilder extends CgTypeBuilder<UsageTrendsMeasurementEdgeCgBuilder> {

    public UsageTrendsMeasurementEdgeCgBuilder() {
        super("UsageTrendsMeasurementEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public UsageTrendsMeasurementEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public UsageTrendsMeasurementEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public UsageTrendsMeasurementEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UsageTrendsMeasurementEdgeCgBuilder node(Consumer<UsageTrendsMeasurementCgBuilder> selection) {
        return $_field("node", new UsageTrendsMeasurementCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UsageTrendsMeasurementEdgeCgBuilder node(UsageTrendsMeasurementCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public UsageTrendsMeasurementEdgeCgBuilder node(Consumer<UsageTrendsMeasurementCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new UsageTrendsMeasurementCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public UsageTrendsMeasurementEdgeCgBuilder node(UsageTrendsMeasurementCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
