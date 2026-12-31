package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Model Context Protocol metrics. Requires ClickHouse. Premium and Ultimate only.
 */
public class mcpMetricsCgBuilder extends CgTypeBuilder<mcpMetricsCgBuilder> {

    public mcpMetricsCgBuilder() {
        super("mcpMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public mcpMetricsCgBuilder $_addAllFields() {
        $_field("finishMcpToolCallEventCount");
        $_field("startMcpToolCallEventCount");
        return this;
    }

    /**
     * Total count of `finish_mcp_tool_call` event.
     */
    public mcpMetricsCgBuilder finishMcpToolCallEventCount() {
        return $_field("finishMcpToolCallEventCount");
    }

    /**
     * Total count of `finish_mcp_tool_call` event.
     */
    public mcpMetricsCgBuilder finishMcpToolCallEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishMcpToolCallEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `start_mcp_tool_call` event.
     */
    public mcpMetricsCgBuilder startMcpToolCallEventCount() {
        return $_field("startMcpToolCallEventCount");
    }

    /**
     * Total count of `start_mcp_tool_call` event.
     */
    public mcpMetricsCgBuilder startMcpToolCallEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startMcpToolCallEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
