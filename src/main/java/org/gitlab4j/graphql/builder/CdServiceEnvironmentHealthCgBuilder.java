package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Observed health of a continuous deployment service in an environment.
 */
public class CdServiceEnvironmentHealthCgBuilder extends CgTypeBuilder<CdServiceEnvironmentHealthCgBuilder> {

    public CdServiceEnvironmentHealthCgBuilder() {
        super("CdServiceEnvironmentHealth");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdServiceEnvironmentHealthCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("health");
        $_field("id");
        $_field("observedAt");
        return this;
    }

    /**
     * Timestamp of when the service environment health was created.
     */
    public CdServiceEnvironmentHealthCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the service environment health was created.
     */
    public CdServiceEnvironmentHealthCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the service currently deployed in this environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdServiceEnvironmentHealthCgBuilder deployedVersions(Consumer<CdVersionConnectionCgBuilder> selection) {
        return $_field("deployedVersions", new CdVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the service currently deployed in this environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdServiceEnvironmentHealthCgBuilder deployedVersions(CdVersionConnectionCgBuilder selection) {
        return $_field("deployedVersions", selection);
    }

    /**
     * Versions of the service currently deployed in this environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdServiceEnvironmentHealthCgBuilder deployedVersions(Consumer<CdVersionConnectionCgBuilder> selection, Consumer<DeployedVersionsArgs> options) {
        return $_field("deployedVersions", new CdVersionConnectionCgBuilder(), selection, new DeployedVersionsArgs(), options);
    }

    /**
     * Versions of the service currently deployed in this environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdServiceEnvironmentHealthCgBuilder deployedVersions(CdVersionConnectionCgBuilder selection, Consumer<DeployedVersionsArgs> options) {
        return $_field("deployedVersions", selection, new DeployedVersionsArgs(), options);
    }

    /**
     * Environment the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Environment the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder environment(CdEnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder environment(CdEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Observed health of the service in the environment.
     */
    public CdServiceEnvironmentHealthCgBuilder health() {
        return $_field("health");
    }

    /**
     * Observed health of the service in the environment.
     */
    public CdServiceEnvironmentHealthCgBuilder health(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("health", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the service environment health.
     */
    public CdServiceEnvironmentHealthCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the service environment health.
     */
    public CdServiceEnvironmentHealthCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the health was observed.
     */
    public CdServiceEnvironmentHealthCgBuilder observedAt() {
        return $_field("observedAt");
    }

    /**
     * Timestamp of when the health was observed.
     */
    public CdServiceEnvironmentHealthCgBuilder observedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("observedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder service(Consumer<CdServiceCgBuilder> selection) {
        return $_field("service", new CdServiceCgBuilder(), selection);
    }

    /**
     * Service the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder service(CdServiceCgBuilder selection) {
        return $_field("service", selection);
    }

    /**
     * Service the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder service(Consumer<CdServiceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", new CdServiceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the health belongs to.
     */
    public CdServiceEnvironmentHealthCgBuilder service(CdServiceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deployedVersions</code>. The required ones are always parameters of the method.
     */
    public static class DeployedVersionsArgs extends CgFieldBuilder<DeployedVersionsArgs> {

        public DeployedVersionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeployedVersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeployedVersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeployedVersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeployedVersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeployedVersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeployedVersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeployedVersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeployedVersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
