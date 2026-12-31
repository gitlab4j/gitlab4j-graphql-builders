package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * MCP user metrics for a user. Requires ClickHouse. Premium and Ultimate with GitLab Duo Enterprise only.
 */
public class mcpUserMetricsCgBuilder extends CgTypeBuilder<mcpUserMetricsCgBuilder> {

    public mcpUserMetricsCgBuilder() {
        super("mcpUserMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public mcpUserMetricsCgBuilder $_addAllFields() {
        $_field("finishMcpToolCallEventCount");
        $_field("lastDuoActivityOn");
        $_field("startMcpToolCallEventCount");
        $_field("totalEventCount");
        return this;
    }

    /**
     * Total count of `finish_mcp_tool_call` event.
     */
    public mcpUserMetricsCgBuilder finishMcpToolCallEventCount() {
        return $_field("finishMcpToolCallEventCount");
    }

    /**
     * Total count of `finish_mcp_tool_call` event.
     */
    public mcpUserMetricsCgBuilder finishMcpToolCallEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishMcpToolCallEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the last MCP activity for the user.
     */
    public mcpUserMetricsCgBuilder lastDuoActivityOn() {
        return $_field("lastDuoActivityOn");
    }

    /**
     * Date of the last MCP activity for the user.
     */
    public mcpUserMetricsCgBuilder lastDuoActivityOn(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDuoActivityOn", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of `start_mcp_tool_call` event.
     */
    public mcpUserMetricsCgBuilder startMcpToolCallEventCount() {
        return $_field("startMcpToolCallEventCount");
    }

    /**
     * Total count of `start_mcp_tool_call` event.
     */
    public mcpUserMetricsCgBuilder startMcpToolCallEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startMcpToolCallEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of all MCP events for the user.
     */
    public mcpUserMetricsCgBuilder totalEventCount() {
        return $_field("totalEventCount");
    }

    /**
     * Total count of all MCP events for the user.
     */
    public mcpUserMetricsCgBuilder totalEventCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalEventCount", new CgFieldBuilder.WithoutArgs(), options);
    }
}
