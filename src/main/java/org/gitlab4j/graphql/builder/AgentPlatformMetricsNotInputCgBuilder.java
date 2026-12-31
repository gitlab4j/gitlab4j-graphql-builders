package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

public class AgentPlatformMetricsNotInputCgBuilder extends CgInputBuilder<AgentPlatformMetricsNotInputCgBuilder> {

    public AgentPlatformMetricsNotInputCgBuilder() {
        super("AgentPlatformMetricsNotInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public AgentPlatformMetricsNotInputCgBuilder $_addAllFields() {
        $_field("flowTypes");
        return this;
    }

    /**
     * List of flow types to exclude.
     */
    public AgentPlatformMetricsNotInputCgBuilder flowTypes() {
        return $_field("flowTypes");
    }

    /**
     * List of flow types to exclude.
     */
    public AgentPlatformMetricsNotInputCgBuilder flowTypes(Consumer<CgInputFieldBuilder> options) {
        return $_field("flowTypes", options);
    }
}
