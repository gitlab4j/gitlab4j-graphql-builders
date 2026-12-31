package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class VulnerabilitiesOverTimeEdgeCgBuilder extends CgTypeBuilder<VulnerabilitiesOverTimeEdgeCgBuilder> {

    public VulnerabilitiesOverTimeEdgeCgBuilder() {
        super("VulnerabilitiesOverTimeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder node(Consumer<VulnerabilitiesOverTimeCgBuilder> selection) {
        return $_field("node", new VulnerabilitiesOverTimeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder node(VulnerabilitiesOverTimeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder node(Consumer<VulnerabilitiesOverTimeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new VulnerabilitiesOverTimeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public VulnerabilitiesOverTimeEdgeCgBuilder node(VulnerabilitiesOverTimeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
