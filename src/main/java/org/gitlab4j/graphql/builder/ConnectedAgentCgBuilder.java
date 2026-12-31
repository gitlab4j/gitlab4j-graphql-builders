package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Connection details for an Agent
 */
public class ConnectedAgentCgBuilder extends CgTypeBuilder<ConnectedAgentCgBuilder> {

    public ConnectedAgentCgBuilder() {
        super("ConnectedAgent");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ConnectedAgentCgBuilder $_addAllFields() {
        $_field("connectedAt");
        $_field("connectionId");
        return this;
    }

    /**
     * When the connection was established.
     */
    public ConnectedAgentCgBuilder connectedAt() {
        return $_field("connectedAt");
    }

    /**
     * When the connection was established.
     */
    public ConnectedAgentCgBuilder connectedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("connectedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the connection.
     */
    public ConnectedAgentCgBuilder connectionId() {
        return $_field("connectionId");
    }

    /**
     * ID of the connection.
     */
    public ConnectedAgentCgBuilder connectionId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("connectionId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about the Agent.
     */
    public ConnectedAgentCgBuilder metadata(Consumer<AgentMetadataCgBuilder> selection) {
        return $_field("metadata", new AgentMetadataCgBuilder(), selection);
    }

    /**
     * Information about the Agent.
     */
    public ConnectedAgentCgBuilder metadata(AgentMetadataCgBuilder selection) {
        return $_field("metadata", selection);
    }

    /**
     * Information about the Agent.
     */
    public ConnectedAgentCgBuilder metadata(Consumer<AgentMetadataCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", new AgentMetadataCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information about the Agent.
     */
    public ConnectedAgentCgBuilder metadata(AgentMetadataCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadata", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent warnings list.
     */
    public ConnectedAgentCgBuilder warnings(Consumer<AgentWarningCgBuilder> selection) {
        return $_field("warnings", new AgentWarningCgBuilder(), selection);
    }

    /**
     * Agent warnings list.
     */
    public ConnectedAgentCgBuilder warnings(AgentWarningCgBuilder selection) {
        return $_field("warnings", selection);
    }

    /**
     * Agent warnings list.
     */
    public ConnectedAgentCgBuilder warnings(Consumer<AgentWarningCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new AgentWarningCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent warnings list.
     */
    public ConnectedAgentCgBuilder warnings(AgentWarningCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
