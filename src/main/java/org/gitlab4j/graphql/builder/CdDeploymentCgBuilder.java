package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment deployment.
 */
public class CdDeploymentCgBuilder extends CgTypeBuilder<CdDeploymentCgBuilder> {

    public CdDeploymentCgBuilder() {
        super("CdDeployment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdDeploymentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("finishedAt");
        $_field("id");
        $_field("startedAt");
        $_field("state");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the deployment was created.
     */
    public CdDeploymentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the deployment was created.
     */
    public CdDeploymentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Transition journal of the deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdDeploymentCgBuilder deploymentTransitions(Consumer<CdDeploymentTransitionConnectionCgBuilder> selection) {
        return $_field("deploymentTransitions", new CdDeploymentTransitionConnectionCgBuilder(), selection);
    }

    /**
     * Transition journal of the deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdDeploymentCgBuilder deploymentTransitions(CdDeploymentTransitionConnectionCgBuilder selection) {
        return $_field("deploymentTransitions", selection);
    }

    /**
     * Transition journal of the deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdDeploymentCgBuilder deploymentTransitions(Consumer<CdDeploymentTransitionConnectionCgBuilder> selection, Consumer<DeploymentTransitionsArgs> options) {
        return $_field("deploymentTransitions", new CdDeploymentTransitionConnectionCgBuilder(), selection, new DeploymentTransitionsArgs(), options);
    }

    /**
     * Transition journal of the deployment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdDeploymentCgBuilder deploymentTransitions(CdDeploymentTransitionConnectionCgBuilder selection, Consumer<DeploymentTransitionsArgs> options) {
        return $_field("deploymentTransitions", selection, new DeploymentTransitionsArgs(), options);
    }

    /**
     * Timestamp of when the deployment finished.
     */
    public CdDeploymentCgBuilder finishedAt() {
        return $_field("finishedAt");
    }

    /**
     * Timestamp of when the deployment finished.
     */
    public CdDeploymentCgBuilder finishedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("finishedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the deployment.
     */
    public CdDeploymentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the deployment.
     */
    public CdDeploymentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environment the deployment belongs to.
     */
    public CdDeploymentCgBuilder rolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection) {
        return $_field("rolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection);
    }

    /**
     * Rollout environment the deployment belongs to.
     */
    public CdDeploymentCgBuilder rolloutEnvironment(CdRolloutEnvironmentCgBuilder selection) {
        return $_field("rolloutEnvironment", selection);
    }

    /**
     * Rollout environment the deployment belongs to.
     */
    public CdDeploymentCgBuilder rolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environment the deployment belongs to.
     */
    public CdDeploymentCgBuilder rolloutEnvironment(CdRolloutEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rolloutEnvironment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service being deployed.
     */
    public CdDeploymentCgBuilder service(Consumer<CdServiceCgBuilder> selection) {
        return $_field("service", new CdServiceCgBuilder(), selection);
    }

    /**
     * Service being deployed.
     */
    public CdDeploymentCgBuilder service(CdServiceCgBuilder selection) {
        return $_field("service", selection);
    }

    /**
     * Service being deployed.
     */
    public CdDeploymentCgBuilder service(Consumer<CdServiceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", new CdServiceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service being deployed.
     */
    public CdDeploymentCgBuilder service(CdServiceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the deployment started.
     */
    public CdDeploymentCgBuilder startedAt() {
        return $_field("startedAt");
    }

    /**
     * Timestamp of when the deployment started.
     */
    public CdDeploymentCgBuilder startedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * State of the deployment.
     */
    public CdDeploymentCgBuilder state() {
        return $_field("state");
    }

    /**
     * State of the deployment.
     */
    public CdDeploymentCgBuilder state(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("state", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the deployment was last updated.
     */
    public CdDeploymentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the deployment was last updated.
     */
    public CdDeploymentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deploymentTransitions</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentTransitionsArgs extends CgFieldBuilder<DeploymentTransitionsArgs> {

        public DeploymentTransitionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentTransitionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public DeploymentTransitionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentTransitionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public DeploymentTransitionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentTransitionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public DeploymentTransitionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentTransitionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public DeploymentTransitionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
