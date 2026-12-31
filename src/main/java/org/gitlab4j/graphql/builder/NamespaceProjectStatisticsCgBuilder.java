package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class NamespaceProjectStatisticsCgBuilder extends CgTypeBuilder<NamespaceProjectStatisticsCgBuilder> {

    public NamespaceProjectStatisticsCgBuilder() {
        super("NamespaceProjectStatistics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public NamespaceProjectStatisticsCgBuilder $_addAllFields() {
        $_field("buildArtifactsSize");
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
    public NamespaceProjectStatisticsCgBuilder buildArtifactsSize() {
        return $_field("buildArtifactsSize");
    }

    /**
     * Build artifacts size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder buildArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Large File Storage (LFS) object size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder lfsObjectsSize() {
        return $_field("lfsObjectsSize");
    }

    /**
     * Large File Storage (LFS) object size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder lfsObjectsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lfsObjectsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Packages size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder packagesSize() {
        return $_field("packagesSize");
    }

    /**
     * Packages size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder packagesSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("packagesSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CI/CD Pipeline artifacts size in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder pipelineArtifactsSize() {
        return $_field("pipelineArtifactsSize");
    }

    /**
     * CI/CD Pipeline artifacts size in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder pipelineArtifactsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pipelineArtifactsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder repositorySize() {
        return $_field("repositorySize");
    }

    /**
     * Repository size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder repositorySize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repositorySize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Snippets size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder snippetsSize() {
        return $_field("snippetsSize");
    }

    /**
     * Snippets size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder snippetsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("snippetsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Storage size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder storageSize() {
        return $_field("storageSize");
    }

    /**
     * Storage size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder storageSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("storageSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Uploads size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder uploadsSize() {
        return $_field("uploadsSize");
    }

    /**
     * Uploads size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder uploadsSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("uploadsSize", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Wiki size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder wikiSize() {
        return $_field("wikiSize");
    }

    /**
     * Wiki size of the project in bytes.
     */
    public NamespaceProjectStatisticsCgBuilder wikiSize(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("wikiSize", new CgFieldBuilder.WithoutArgs(), options);
    }
}
