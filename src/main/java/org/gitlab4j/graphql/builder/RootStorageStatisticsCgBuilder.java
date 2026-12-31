package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class RootStorageStatisticsCgBuilder extends CgTypeBuilder<RootStorageStatisticsCgBuilder> {

    public RootStorageStatisticsCgBuilder() {
        super("RootStorageStatistics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public RootStorageStatisticsCgBuilder $_addAllFields() {
        $_field("buildArtifactsSize");
        $_field("containerRegistrySize");
        $_field("containerRegistrySizeIsEstimated");
        $_field("dependencyProxySize");
        $_field("lfsObjectsSize");
        $_field("packagesSize");
        $_field("pipelineArtifactsSize");
        $_field("repositorySize");
        $_field("snippetsSize");
        $_field("storageSize");
        $_field("uploadsSize");
        $_field("wikiSize");
        return this;
    }

    /**
     * CI artifacts size in bytes.
     */
    public RootStorageStatisticsCgBuilder buildArtifactsSize() {
        return $_field("buildArtifactsSize");
    }

    /**
     * CI artifacts size in bytes.
     */
    public RootStorageStatisticsCgBuilder buildArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container registry size in bytes.
     */
    public RootStorageStatisticsCgBuilder containerRegistrySize() {
        return $_field("containerRegistrySize");
    }

    /**
     * Container registry size in bytes.
     */
    public RootStorageStatisticsCgBuilder containerRegistrySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRegistrySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the deduplicated container registry size for the namespace is an estimated value or not.
     */
    public RootStorageStatisticsCgBuilder containerRegistrySizeIsEstimated() {
        return $_field("containerRegistrySizeIsEstimated");
    }

    /**
     * Indicates whether the deduplicated container registry size for the namespace is an estimated value or not.
     */
    public RootStorageStatisticsCgBuilder containerRegistrySizeIsEstimated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRegistrySizeIsEstimated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total storage in bytes with any applicable cost factor for forks applied. This will equal storage_size if there is no applicable cost factor. Introduced in GitLab 16.2: Status: Experiment.
     */
    public RootStorageStatisticsCgBuilder costFactoredStorageSize() {
        return $_field("costFactoredStorageSize");
    }

    /**
     * Total storage in bytes with any applicable cost factor for forks applied. This will equal storage_size if there is no applicable cost factor. Introduced in GitLab 16.2: Status: Experiment.
     */
    public RootStorageStatisticsCgBuilder costFactoredStorageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredStorageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependency Proxy sizes in bytes.
     */
    public RootStorageStatisticsCgBuilder dependencyProxySize() {
        return $_field("dependencyProxySize");
    }

    /**
     * Dependency Proxy sizes in bytes.
     */
    public RootStorageStatisticsCgBuilder dependencyProxySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyProxySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LFS objects size in bytes.
     */
    public RootStorageStatisticsCgBuilder lfsObjectsSize() {
        return $_field("lfsObjectsSize");
    }

    /**
     * LFS objects size in bytes.
     */
    public RootStorageStatisticsCgBuilder lfsObjectsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsObjectsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages size in bytes.
     */
    public RootStorageStatisticsCgBuilder packagesSize() {
        return $_field("packagesSize");
    }

    /**
     * Packages size in bytes.
     */
    public RootStorageStatisticsCgBuilder packagesSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI pipeline artifacts size in bytes.
     */
    public RootStorageStatisticsCgBuilder pipelineArtifactsSize() {
        return $_field("pipelineArtifactsSize");
    }

    /**
     * CI pipeline artifacts size in bytes.
     */
    public RootStorageStatisticsCgBuilder pipelineArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether the deduplicated container registry size for the namespace is an estimated value or not. Deprecated in GitLab 16.2: Use `container_registry_size_is_estimated`.
     *
     * @deprecated Use `container_registry_size_is_estimated`. Deprecated in GitLab 16.2.
     */
    @Deprecated
    public RootStorageStatisticsCgBuilder registrySizeEstimated() {
        return $_field("registrySizeEstimated");
    }

    /**
     * Indicates whether the deduplicated container registry size for the namespace is an estimated value or not. Deprecated in GitLab 16.2: Use `container_registry_size_is_estimated`.
     *
     * @deprecated Use `container_registry_size_is_estimated`. Deprecated in GitLab 16.2.
     */
    @Deprecated
    public RootStorageStatisticsCgBuilder registrySizeEstimated(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registrySizeEstimated", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git repository size in bytes.
     */
    public RootStorageStatisticsCgBuilder repositorySize() {
        return $_field("repositorySize");
    }

    /**
     * Git repository size in bytes.
     */
    public RootStorageStatisticsCgBuilder repositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippets size in bytes.
     */
    public RootStorageStatisticsCgBuilder snippetsSize() {
        return $_field("snippetsSize");
    }

    /**
     * Snippets size in bytes.
     */
    public RootStorageStatisticsCgBuilder snippetsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippetsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total storage in bytes.
     */
    public RootStorageStatisticsCgBuilder storageSize() {
        return $_field("storageSize");
    }

    /**
     * Total storage in bytes.
     */
    public RootStorageStatisticsCgBuilder storageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Uploads size in bytes.
     */
    public RootStorageStatisticsCgBuilder uploadsSize() {
        return $_field("uploadsSize");
    }

    /**
     * Uploads size in bytes.
     */
    public RootStorageStatisticsCgBuilder uploadsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Wiki size in bytes.
     */
    public RootStorageStatisticsCgBuilder wikiSize() {
        return $_field("wikiSize");
    }

    /**
     * Wiki size in bytes.
     */
    public RootStorageStatisticsCgBuilder wikiSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}
