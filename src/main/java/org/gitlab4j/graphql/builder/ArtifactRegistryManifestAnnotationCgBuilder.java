package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * OCI annotation of a container manifest in an Artifact Registry repository.
 */
public class ArtifactRegistryManifestAnnotationCgBuilder extends CgTypeBuilder<ArtifactRegistryManifestAnnotationCgBuilder> {

    public ArtifactRegistryManifestAnnotationCgBuilder() {
        super("ArtifactRegistryManifestAnnotation");
    }

    /**
     * Annotation key. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestAnnotationCgBuilder key() {
        return $_field("key");
    }

    /**
     * Annotation key. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestAnnotationCgBuilder key(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("key", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Annotation value. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestAnnotationCgBuilder value() {
        return $_field("value");
    }

    /**
     * Annotation value. Introduced in GitLab 19.5: Status: Experiment.
     */
    public ArtifactRegistryManifestAnnotationCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
