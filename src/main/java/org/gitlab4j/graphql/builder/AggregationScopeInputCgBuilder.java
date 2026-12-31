package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AggregationScopeInputCgBuilder extends CgInputBuilder<AggregationScopeInputCgBuilder> {

    public AggregationScopeInputCgBuilder() {
        super("AggregationScopeInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AggregationScopeInputCgBuilder $_addAllFields() {
        $_field("groupFullPaths");
        $_field("projectFullPaths");
        return this;
    }

    /**
     * Full paths of groups to aggregate data for. Combined with `projectFullPaths`, at most 20 sources can be requested.
     */
    public AggregationScopeInputCgBuilder groupFullPaths() {
        return $_field("groupFullPaths");
    }

    /**
     * Full paths of groups to aggregate data for. Combined with `projectFullPaths`, at most 20 sources can be requested.
     */
    public AggregationScopeInputCgBuilder groupFullPaths(Consumer<CgInputFieldBuilder> options) {
        return $_field("groupFullPaths", options);
    }

    /**
     * Full paths of projects to aggregate data for. Combined with `groupFullPaths`, at most 20 sources can be requested.
     */
    public AggregationScopeInputCgBuilder projectFullPaths() {
        return $_field("projectFullPaths");
    }

    /**
     * Full paths of projects to aggregate data for. Combined with `groupFullPaths`, at most 20 sources can be requested.
     */
    public AggregationScopeInputCgBuilder projectFullPaths(Consumer<CgInputFieldBuilder> options) {
        return $_field("projectFullPaths", options);
    }
}
