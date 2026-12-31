package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class ProjectStatisticsCgBuilder extends CgTypeBuilder<ProjectStatisticsCgBuilder> {

    public ProjectStatisticsCgBuilder() {
        super("ProjectStatistics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ProjectStatisticsCgBuilder $_addAllFields() {
        $_field("buildArtifactsSize");
        $_field("commitCount");
        $_field("containerRegistrySize");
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
     * Build artifacts size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder buildArtifactsSize() {
        return $_field("buildArtifactsSize");
    }

    /**
     * Build artifacts size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder buildArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit count of the project.
     */
    public ProjectStatisticsCgBuilder commitCount() {
        return $_field("commitCount");
    }

    /**
     * Commit count of the project.
     */
    public ProjectStatisticsCgBuilder commitCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Container registry size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder containerRegistrySize() {
        return $_field("containerRegistrySize");
    }

    /**
     * Container registry size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder containerRegistrySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerRegistrySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Build artifacts size in bytes with any applicable cost factor for forks applied. This will equal build_artifacts_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredBuildArtifactsSize() {
        return $_field("costFactoredBuildArtifactsSize");
    }

    /**
     * Build artifacts size in bytes with any applicable cost factor for forks applied. This will equal build_artifacts_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredBuildArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredBuildArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * LFS objects size in bytes with any applicable cost factor for forks applied. This will equal lfs_objects_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredLfsObjectsSize() {
        return $_field("costFactoredLfsObjectsSize");
    }

    /**
     * LFS objects size in bytes with any applicable cost factor for forks applied. This will equal lfs_objects_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredLfsObjectsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredLfsObjectsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages size in bytes with any applicable cost factor for forks applied. This will equal packages_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredPackagesSize() {
        return $_field("costFactoredPackagesSize");
    }

    /**
     * Packages size in bytes with any applicable cost factor for forks applied. This will equal packages_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredPackagesSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredPackagesSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository size in bytes with any applicable cost factor for forks applied. This will equal repository_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredRepositorySize() {
        return $_field("costFactoredRepositorySize");
    }

    /**
     * Repository size in bytes with any applicable cost factor for forks applied. This will equal repository_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredRepositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredRepositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippets size in bytes with any applicable cost factor for forks applied. This will equal snippets_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredSnippetsSize() {
        return $_field("costFactoredSnippetsSize");
    }

    /**
     * Snippets size in bytes with any applicable cost factor for forks applied. This will equal snippets_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredSnippetsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredSnippetsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage size in bytes with any applicable cost factor for forks applied. This will equal storage_size if there is no applicable cost factor. Introduced in GitLab 16.2: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredStorageSize() {
        return $_field("costFactoredStorageSize");
    }

    /**
     * Storage size in bytes with any applicable cost factor for forks applied. This will equal storage_size if there is no applicable cost factor. Introduced in GitLab 16.2: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredStorageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredStorageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Wiki size in bytes with any applicable cost factor for forks applied. This will equal wiki_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredWikiSize() {
        return $_field("costFactoredWikiSize");
    }

    /**
     * Wiki size in bytes with any applicable cost factor for forks applied. This will equal wiki_size if there is no applicable cost factor. Introduced in GitLab 16.6: Status: Experiment.
     */
    public ProjectStatisticsCgBuilder costFactoredWikiSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("costFactoredWikiSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Large File Storage (LFS) object size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder lfsObjectsSize() {
        return $_field("lfsObjectsSize");
    }

    /**
     * Large File Storage (LFS) object size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder lfsObjectsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsObjectsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder packagesSize() {
        return $_field("packagesSize");
    }

    /**
     * Packages size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder packagesSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI Pipeline artifacts size in bytes.
     */
    public ProjectStatisticsCgBuilder pipelineArtifactsSize() {
        return $_field("pipelineArtifactsSize");
    }

    /**
     * CI Pipeline artifacts size in bytes.
     */
    public ProjectStatisticsCgBuilder pipelineArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder repositorySize() {
        return $_field("repositorySize");
    }

    /**
     * Repository size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder repositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippets size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder snippetsSize() {
        return $_field("snippetsSize");
    }

    /**
     * Snippets size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder snippetsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippetsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder storageSize() {
        return $_field("storageSize");
    }

    /**
     * Storage size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder storageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Uploads size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder uploadsSize() {
        return $_field("uploadsSize");
    }

    /**
     * Uploads size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder uploadsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Wiki size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder wikiSize() {
        return $_field("wikiSize");
    }

    /**
     * Wiki size of the project in bytes.
     */
    public ProjectStatisticsCgBuilder wikiSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}
