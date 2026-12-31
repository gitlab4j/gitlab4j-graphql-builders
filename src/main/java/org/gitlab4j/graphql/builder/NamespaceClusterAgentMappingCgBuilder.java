package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a namespace-cluster-agent mapping.
 */
public class NamespaceClusterAgentMappingCgBuilder extends CgTypeBuilder<NamespaceClusterAgentMappingCgBuilder> {

    public NamespaceClusterAgentMappingCgBuilder() {
        super("NamespaceClusterAgentMapping");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceClusterAgentMappingCgBuilder $_addAllFields() {
        $_field("clusterAgentId");
        $_field("createdAt");
        $_field("creatorId");
        $_field("id");
        $_field("namespaceId");
        $_field("updatedAt");
        return this;
    }

    /**
     * Global ID of the cluster agent.
     */
    public NamespaceClusterAgentMappingCgBuilder clusterAgentId() {
        return $_field("clusterAgentId");
    }

    /**
     * Global ID of the cluster agent.
     */
    public NamespaceClusterAgentMappingCgBuilder clusterAgentId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterAgentId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the namespace-cluster-agent mapping was created.
     */
    public NamespaceClusterAgentMappingCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the namespace-cluster-agent mapping was created.
     */
    public NamespaceClusterAgentMappingCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the creator.
     */
    public NamespaceClusterAgentMappingCgBuilder creatorId() {
        return $_field("creatorId");
    }

    /**
     * Global ID of the creator.
     */
    public NamespaceClusterAgentMappingCgBuilder creatorId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("creatorId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the namespace-cluster-agent mapping.
     */
    public NamespaceClusterAgentMappingCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the namespace-cluster-agent mapping.
     */
    public NamespaceClusterAgentMappingCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the namespace.
     */
    public NamespaceClusterAgentMappingCgBuilder namespaceId() {
        return $_field("namespaceId");
    }

    /**
     * Global ID of the namespace.
     */
    public NamespaceClusterAgentMappingCgBuilder namespaceId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespaceId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the namespace-cluster-agent mapping was last updated.
     */
    public NamespaceClusterAgentMappingCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the namespace-cluster-agent mapping was last updated.
     */
    public NamespaceClusterAgentMappingCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
