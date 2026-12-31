package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment rollout environment.
 */
public class CdRolloutEnvironmentCgBuilder extends CgTypeBuilder<CdRolloutEnvironmentCgBuilder> {

    public CdRolloutEnvironmentCgBuilder() {
        super("CdRolloutEnvironment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdRolloutEnvironmentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        $_field("id");
        $_field("position");
        $_field("startedAt");
        $_field("state");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the rollout environment was created.
     */
    public CdRolloutEnvironmentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the rollout environment was created.
     */
    public CdRolloutEnvironmentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployments of the rollout environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutEnvironmentCgBuilder deployments(Consumer<CdDeploymentConnectionCgBuilder> selection) {
        return $_field("deployments", new CdDeploymentConnectionCgBuilder(), selection);
    }

    /**
     * Deployments of the rollout environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutEnvironmentCgBuilder deployments(CdDeploymentConnectionCgBuilder selection) {
        return $_field("deployments", selection);
    }

    /**
     * Deployments of the rollout environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutEnvironmentCgBuilder deployments(Consumer<CdDeploymentConnectionCgBuilder> selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", new CdDeploymentConnectionCgBuilder(), selection, new DeploymentsArgs(), options);
    }

    /**
     * Deployments of the rollout environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdRolloutEnvironmentCgBuilder deployments(CdDeploymentConnectionCgBuilder selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", selection, new DeploymentsArgs(), options);
    }

    /**
     * Environment the rollout environment targets.
     */
    public CdRolloutEnvironmentCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection);
    }

    /**
     * Environment the rollout environment targets.
     */
    public CdRolloutEnvironmentCgBuilder environment(CdEnvironmentCgBuilder selection) {
        return $_field("environment", selection);
    }

    /**
     * Environment the rollout environment targets.
     */
    public CdRolloutEnvironmentCgBuilder environment(Consumer<CdEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", new CdEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Environment the rollout environment targets.
     */
    public CdRolloutEnvironmentCgBuilder environment(CdEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("environment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout environment finished.
     */
    public CdRolloutEnvironmentCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp of when the rollout environment finished.
     */
    public CdRolloutEnvironmentCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the rollout environment.
     */
    public CdRolloutEnvironmentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the rollout environment.
     */
    public CdRolloutEnvironmentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Position of the rollout environment in the rollout sequence.
     */
    public CdRolloutEnvironmentCgBuilder position() {
        return $_field("position");
    }

    /**
     * Position of the rollout environment in the rollout sequence.
     */
    public CdRolloutEnvironmentCgBuilder position(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("position", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout the rollout environment belongs to.
     */
    public CdRolloutEnvironmentCgBuilder rollout(Consumer<CdRolloutCgBuilder> selection) {
        return $_field("rollout", new CdRolloutCgBuilder(), selection);
    }

    /**
     * Rollout the rollout environment belongs to.
     */
    public CdRolloutEnvironmentCgBuilder rollout(CdRolloutCgBuilder selection) {
        return $_field("rollout", selection);
    }

    /**
     * Rollout the rollout environment belongs to.
     */
    public CdRolloutEnvironmentCgBuilder rollout(Consumer<CdRolloutCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollout", new CdRolloutCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout the rollout environment belongs to.
     */
    public CdRolloutEnvironmentCgBuilder rollout(CdRolloutCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rollout", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout environment started.
     */
    public CdRolloutEnvironmentCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp of when the rollout environment started.
     */
    public CdRolloutEnvironmentCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the rollout environment.
     */
    public CdRolloutEnvironmentCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the rollout environment.
     */
    public CdRolloutEnvironmentCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the rollout environment was last updated.
     */
    public CdRolloutEnvironmentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the rollout environment was last updated.
     */
    public CdRolloutEnvironmentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deployments</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentsArgs extends CgFieldBuilder<DeploymentsArgs> {

        public DeploymentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
