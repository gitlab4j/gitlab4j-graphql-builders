package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a repository of Google Artifact Registry
 */
public class GoogleCloudArtifactRegistryRepositoryCgBuilder extends CgTypeBuilder<GoogleCloudArtifactRegistryRepositoryCgBuilder> {

    public GoogleCloudArtifactRegistryRepositoryCgBuilder() {
        super("GoogleCloudArtifactRegistryRepository");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder $_addAllFields() {
        $_field("artifactRegistryRepositoryUrl");
        $_field("projectId");
        $_field("repository");
        return this;
    }

    /**
     * Google Cloud URL to access the repository.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifactRegistryRepositoryUrl() {
        return $_field("artifactRegistryRepositoryUrl");
    }

    /**
     * Google Cloud URL to access the repository.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifactRegistryRepositoryUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactRegistryRepositoryUrl", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Google Artifact Registry repository artifacts. Returns `null` if GitLab.com feature is unavailable.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifacts(Consumer<GoogleCloudArtifactRegistryArtifactConnectionCgBuilder> selection) {
        return $_field("artifacts", new GoogleCloudArtifactRegistryArtifactConnectionCgBuilder(), selection);
    }

    /**
     * Google Artifact Registry repository artifacts. Returns `null` if GitLab.com feature is unavailable.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifacts(GoogleCloudArtifactRegistryArtifactConnectionCgBuilder selection) {
        return $_field("artifacts", selection);
    }

    /**
     * Google Artifact Registry repository artifacts. Returns `null` if GitLab.com feature is unavailable.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifacts(Consumer<GoogleCloudArtifactRegistryArtifactConnectionCgBuilder> selection, Consumer<ArtifactsArgs> options) {
        return $_field("artifacts", new GoogleCloudArtifactRegistryArtifactConnectionCgBuilder(), selection, new ArtifactsArgs(), options);
    }

    /**
     * Google Artifact Registry repository artifacts. Returns `null` if GitLab.com feature is unavailable.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder artifacts(GoogleCloudArtifactRegistryArtifactConnectionCgBuilder selection, Consumer<ArtifactsArgs> options) {
        return $_field("artifacts", selection, new ArtifactsArgs(), options);
    }

    /**
     * ID of the Google Cloud project.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder projectId() {
        return $_field("projectId");
    }

    /**
     * ID of the Google Cloud project.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder projectId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("projectId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Repository on the Google Artifact Registry.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder repository() {
        return $_field("repository");
    }

    /**
     * Repository on the Google Artifact Registry.
     */
    public GoogleCloudArtifactRegistryRepositoryCgBuilder repository(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("repository", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>artifacts</code>. The required ones are always parameters of the method.
     */
    public static class ArtifactsArgs extends CgFieldBuilder<ArtifactsArgs> {

        public ArtifactsArgs $_addAllArgs() {
            $_arg("sort");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Criteria to sort artifacts by.
         */
        public ArtifactsArgs sort() {
            return $_arg("sort");
        }

        /**
         * Criteria to sort artifacts by.
         */
        public ArtifactsArgs sort(Consumer<CgArgBuilder> options) {
            return $_arg("sort", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
