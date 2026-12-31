package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiMinutesProjectMonthlyUsageEdgeCgBuilder extends CgTypeBuilder<CiMinutesProjectMonthlyUsageEdgeCgBuilder> {

    public CiMinutesProjectMonthlyUsageEdgeCgBuilder() {
        super("CiMinutesProjectMonthlyUsageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder node(Consumer<CiMinutesProjectMonthlyUsageCgBuilder> selection) {
        return $_field("node", new CiMinutesProjectMonthlyUsageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder node(CiMinutesProjectMonthlyUsageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder node(Consumer<CiMinutesProjectMonthlyUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiMinutesProjectMonthlyUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiMinutesProjectMonthlyUsageEdgeCgBuilder node(CiMinutesProjectMonthlyUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
