package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment service.
 */
public class CdServiceCgBuilder extends CgTypeBuilder<CdServiceCgBuilder> {

    public CdServiceCgBuilder() {
        super("CdService");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdServiceCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Application the service belongs to.
     */
    public CdServiceCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application the service belongs to.
     */
    public CdServiceCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application the service belongs to.
     */
    public CdServiceCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application the service belongs to.
     */
    public CdServiceCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact sources of the service. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder artifactSources(Consumer<CdArtifactSourceConnectionCgBuilder> selection) {
        return $_field("artifactSources", new CdArtifactSourceConnectionCgBuilder(), selection);
    }

    /**
     * Artifact sources of the service. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder artifactSources(CdArtifactSourceConnectionCgBuilder selection) {
        return $_field("artifactSources", selection);
    }

    /**
     * Artifact sources of the service. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder artifactSources(Consumer<CdArtifactSourceConnectionCgBuilder> selection, Consumer<ArtifactSourcesArgs> options) {
        return $_field("artifactSources", new CdArtifactSourceConnectionCgBuilder(), selection, new ArtifactSourcesArgs(), options);
    }

    /**
     * Artifact sources of the service. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder artifactSources(CdArtifactSourceConnectionCgBuilder selection, Consumer<ArtifactSourcesArgs> options) {
        return $_field("artifactSources", selection, new ArtifactSourcesArgs(), options);
    }

    /**
     * Timestamp of when the service was created.
     */
    public CdServiceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the service was created.
     */
    public CdServiceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the service.
     */
    public CdServiceCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the service.
     */
    public CdServiceCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the service.
     */
    public CdServiceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the service.
     */
    public CdServiceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the service's most recently finished deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder lastDeployedAt() {
        return $_field("lastDeployedAt");
    }

    /**
     * Timestamp of the service's most recently finished deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder lastDeployedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDeployedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the service.
     */
    public CdServiceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the service.
     */
    public CdServiceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Observed health of the service across environments, ordered from worst to best. Request the first result to get the worst observed health of the service overall. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection);
    }

    /**
     * Observed health of the service across environments, ordered from worst to best. Request the first result to get the worst observed health of the service overall. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection) {
        return $_field("serviceEnvironmentHealths", selection);
    }

    /**
     * Observed health of the service across environments, ordered from worst to best. Request the first result to get the worst observed health of the service overall. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Observed health of the service across environments, ordered from worst to best. Request the first result to get the worst observed health of the service overall. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdServiceCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Timestamp of when the service was last updated.
     */
    public CdServiceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the service was last updated.
     */
    public CdServiceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>artifactSources</code>. The required ones are always parameters of the method.
     */
    public static class ArtifactSourcesArgs extends CgFieldBuilder<ArtifactSourcesArgs> {

        public ArtifactSourcesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactSourcesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ArtifactSourcesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactSourcesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ArtifactSourcesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactSourcesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ArtifactSourcesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactSourcesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ArtifactSourcesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>serviceEnvironmentHealths</code>. The required ones are always parameters of the method.
     */
    public static class ServiceEnvironmentHealthsArgs extends CgFieldBuilder<ServiceEnvironmentHealthsArgs> {

        public ServiceEnvironmentHealthsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServiceEnvironmentHealthsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServiceEnvironmentHealthsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServiceEnvironmentHealthsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServiceEnvironmentHealthsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServiceEnvironmentHealthsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServiceEnvironmentHealthsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServiceEnvironmentHealthsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServiceEnvironmentHealthsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
