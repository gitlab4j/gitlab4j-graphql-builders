package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class VulnerabilitiesCountByDayEdgeCgBuilder extends CgTypeBuilder<VulnerabilitiesCountByDayEdgeCgBuilder> {

    public VulnerabilitiesCountByDayEdgeCgBuilder() {
        super("VulnerabilitiesCountByDayEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder node(Consumer<VulnerabilitiesCountByDayCgBuilder> selection) {
        return $_field("node", new VulnerabilitiesCountByDayCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder node(VulnerabilitiesCountByDayCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder node(Consumer<VulnerabilitiesCountByDayCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new VulnerabilitiesCountByDayCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesCountByDayEdgeCgBuilder node(VulnerabilitiesCountByDayCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
