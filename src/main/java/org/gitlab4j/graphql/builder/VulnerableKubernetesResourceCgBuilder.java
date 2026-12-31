package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerable Kubernetes resource. Used in vulnerability location data
 */
public class VulnerableKubernetesResourceCgBuilder extends CgTypeBuilder<VulnerableKubernetesResourceCgBuilder> {

    public VulnerableKubernetesResourceCgBuilder() {
        super("VulnerableKubernetesResource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerableKubernetesResourceCgBuilder $_addAllFields() {
        $_field("clusterId");
        $_field("containerName");
        $_field("kind");
        $_field("name");
        $_field("namespace");
        return this;
    }

    /**
     * Kubernetes agent that performed the scan.
     */
    public VulnerableKubernetesResourceCgBuilder agent(Consumer<ClusterAgentCgBuilder> selection) {
        return $_field("agent", new ClusterAgentCgBuilder(), selection);
    }

    /**
     * Kubernetes agent that performed the scan.
     */
    public VulnerableKubernetesResourceCgBuilder agent(ClusterAgentCgBuilder selection) {
        return $_field("agent", selection);
    }

    /**
     * Kubernetes agent that performed the scan.
     */
    public VulnerableKubernetesResourceCgBuilder agent(Consumer<ClusterAgentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agent", new ClusterAgentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes agent that performed the scan.
     */
    public VulnerableKubernetesResourceCgBuilder agent(ClusterAgentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("agent", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the cluster integration used to perform the scan.
     */
    public VulnerableKubernetesResourceCgBuilder clusterId() {
        return $_field("clusterId");
    }

    /**
     * ID of the cluster integration used to perform the scan.
     */
    public VulnerableKubernetesResourceCgBuilder clusterId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the container that had its image scanned.
     */
    public VulnerableKubernetesResourceCgBuilder containerName() {
        return $_field("containerName");
    }

    /**
     * Name of the container that had its image scanned.
     */
    public VulnerableKubernetesResourceCgBuilder containerName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kind of the Kubernetes resource.
     */
    public VulnerableKubernetesResourceCgBuilder kind() {
        return $_field("kind");
    }

    /**
     * Kind of the Kubernetes resource.
     */
    public VulnerableKubernetesResourceCgBuilder kind(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("kind", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the Kubernetes resource.
     */
    public VulnerableKubernetesResourceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the Kubernetes resource.
     */
    public VulnerableKubernetesResourceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Kubernetes namespace where the resource resides.
     */
    public VulnerableKubernetesResourceCgBuilder namespace() {
        return $_field("namespace");
    }

    /**
     * Kubernetes namespace where the resource resides.
     */
    public VulnerableKubernetesResourceCgBuilder namespace(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("namespace", new CgFieldBuilder.WithoutArgs(), options);
    }
}
