package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Information about a connected Agent
 */
public class AgentMetadataCgBuilder extends CgTypeBuilder<AgentMetadataCgBuilder> {

    public AgentMetadataCgBuilder() {
        super("AgentMetadata");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AgentMetadataCgBuilder $_addAllFields() {
        $_field("commit");
        $_field("podName");
        $_field("podNamespace");
        $_field("version");
        return this;
    }

    /**
     * Agent version commit.
     */
    public AgentMetadataCgBuilder commit() {
        return $_field("commit");
    }

    /**
     * Agent version commit.
     */
    public AgentMetadataCgBuilder commit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the pod running the Agent.
     */
    public AgentMetadataCgBuilder podName() {
        return $_field("podName");
    }

    /**
     * Name of the pod running the Agent.
     */
    public AgentMetadataCgBuilder podName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("podName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace of the pod running the Agent.
     */
    public AgentMetadataCgBuilder podNamespace() {
        return $_field("podNamespace");
    }

    /**
     * Namespace of the pod running the Agent.
     */
    public AgentMetadataCgBuilder podNamespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("podNamespace", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Agent version tag.
     */
    public AgentMetadataCgBuilder version() {
        return $_field("version");
    }

    /**
     * Agent version tag.
     */
    public AgentMetadataCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
