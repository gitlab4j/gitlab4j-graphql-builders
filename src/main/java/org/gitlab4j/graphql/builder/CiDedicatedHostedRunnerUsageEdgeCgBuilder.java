package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiDedicatedHostedRunnerUsageEdgeCgBuilder extends CgTypeBuilder<CiDedicatedHostedRunnerUsageEdgeCgBuilder> {

    public CiDedicatedHostedRunnerUsageEdgeCgBuilder() {
        super("CiDedicatedHostedRunnerUsageEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder node(Consumer<CiDedicatedHostedRunnerUsageCgBuilder> selection) {
        return $_field("node", new CiDedicatedHostedRunnerUsageCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder node(CiDedicatedHostedRunnerUsageCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder node(Consumer<CiDedicatedHostedRunnerUsageCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiDedicatedHostedRunnerUsageCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiDedicatedHostedRunnerUsageEdgeCgBuilder node(CiDedicatedHostedRunnerUsageCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
