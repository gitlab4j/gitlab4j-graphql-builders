package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiMinutesNamespaceMonthlyUsageEdgeCgBuilder extends CgTypeBuilder<CiMinutesNamespaceMonthlyUsageEdgeCgBuilder> {

    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder() {
        super("CiMinutesNamespaceMonthlyUsageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder node(Consumer<CiMinutesNamespaceMonthlyUsageCgBuilder> selection) {
        return $_field("node", new CiMinutesNamespaceMonthlyUsageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder node(CiMinutesNamespaceMonthlyUsageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder node(Consumer<CiMinutesNamespaceMonthlyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiMinutesNamespaceMonthlyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesNamespaceMonthlyUsageEdgeCgBuilder node(CiMinutesNamespaceMonthlyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
