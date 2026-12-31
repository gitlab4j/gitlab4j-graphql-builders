package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment environment.
 */
public class CdEnvironmentCgBuilder extends CgTypeBuilder<CdEnvironmentCgBuilder> {

    public CdEnvironmentCgBuilder() {
        super("CdEnvironment");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdEnvironmentCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("tier");
        $_field("updatedAt");
        return this;
    }

    /**
     * Applications with services in the environment, each with its service count in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applications(Consumer<CdEnvironmentApplicationConnectionCgBuilder> selection) {
        return $_field("applications", new CdEnvironmentApplicationConnectionCgBuilder(), selection);
    }

    /**
     * Applications with services in the environment, each with its service count in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applications(CdEnvironmentApplicationConnectionCgBuilder selection) {
        return $_field("applications", selection);
    }

    /**
     * Applications with services in the environment, each with its service count in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applications(Consumer<CdEnvironmentApplicationConnectionCgBuilder> selection, Consumer<ApplicationsArgs> options) {
        return $_field("applications", new CdEnvironmentApplicationConnectionCgBuilder(), selection, new ApplicationsArgs(), options);
    }

    /**
     * Applications with services in the environment, each with its service count in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applications(CdEnvironmentApplicationConnectionCgBuilder selection, Consumer<ApplicationsArgs> options) {
        return $_field("applications", selection, new ApplicationsArgs(), options);
    }

    /**
     * Number of applications with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applicationsCount() {
        return $_field("applicationsCount");
    }

    /**
     * Number of applications with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder applicationsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("applicationsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the environment was created.
     */
    public CdEnvironmentCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the environment was created.
     */
    public CdEnvironmentCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the environment.
     */
    public CdEnvironmentCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the environment.
     */
    public CdEnvironmentCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Driver bindings of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder environmentDriverBindings(Consumer<CdEnvironmentDriverBindingConnectionCgBuilder> selection) {
        return $_field("environmentDriverBindings", new CdEnvironmentDriverBindingConnectionCgBuilder(), selection);
    }

    /**
     * Driver bindings of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder environmentDriverBindings(CdEnvironmentDriverBindingConnectionCgBuilder selection) {
        return $_field("environmentDriverBindings", selection);
    }

    /**
     * Driver bindings of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder environmentDriverBindings(Consumer<CdEnvironmentDriverBindingConnectionCgBuilder> selection, Consumer<EnvironmentDriverBindingsArgs> options) {
        return $_field("environmentDriverBindings", new CdEnvironmentDriverBindingConnectionCgBuilder(), selection, new EnvironmentDriverBindingsArgs(), options);
    }

    /**
     * Driver bindings of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder environmentDriverBindings(CdEnvironmentDriverBindingConnectionCgBuilder selection, Consumer<EnvironmentDriverBindingsArgs> options) {
        return $_field("environmentDriverBindings", selection, new EnvironmentDriverBindingsArgs(), options);
    }

    /**
     * Worst observed service health across the environment. Null when no service health has been reported. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder healthStatus() {
        return $_field("healthStatus");
    }

    /**
     * Worst observed service health across the environment. Null when no service health has been reported. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder healthStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("healthStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the environment.
     */
    public CdEnvironmentCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the environment.
     */
    public CdEnvironmentCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most recently finished rollout environment for the environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder latestFinishedRolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection) {
        return $_field("latestFinishedRolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection);
    }

    /**
     * Most recently finished rollout environment for the environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder latestFinishedRolloutEnvironment(CdRolloutEnvironmentCgBuilder selection) {
        return $_field("latestFinishedRolloutEnvironment", selection);
    }

    /**
     * Most recently finished rollout environment for the environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder latestFinishedRolloutEnvironment(Consumer<CdRolloutEnvironmentCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestFinishedRolloutEnvironment", new CdRolloutEnvironmentCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Most recently finished rollout environment for the environment. Introduced in GitLab 19.4: Status: Experiment.
     */
    public CdEnvironmentCgBuilder latestFinishedRolloutEnvironment(CdRolloutEnvironmentCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("latestFinishedRolloutEnvironment", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the environment.
     */
    public CdEnvironmentCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the environment.
     */
    public CdEnvironmentCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization the environment belongs to.
     */
    public CdEnvironmentCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Organization the environment belongs to.
     */
    public CdEnvironmentCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization the environment belongs to.
     */
    public CdEnvironmentCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization the environment belongs to.
     */
    public CdEnvironmentCgBuilder organization(OrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollout environments of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder rolloutEnvironments(Consumer<CdRolloutEnvironmentConnectionCgBuilder> selection) {
        return $_field("rolloutEnvironments", new CdRolloutEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Rollout environments of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder rolloutEnvironments(CdRolloutEnvironmentConnectionCgBuilder selection) {
        return $_field("rolloutEnvironments", selection);
    }

    /**
     * Rollout environments of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder rolloutEnvironments(Consumer<CdRolloutEnvironmentConnectionCgBuilder> selection, Consumer<RolloutEnvironmentsArgs> options) {
        return $_field("rolloutEnvironments", new CdRolloutEnvironmentConnectionCgBuilder(), selection, new RolloutEnvironmentsArgs(), options);
    }

    /**
     * Rollout environments of the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder rolloutEnvironments(CdRolloutEnvironmentConnectionCgBuilder selection, Consumer<RolloutEnvironmentsArgs> options) {
        return $_field("rolloutEnvironments", selection, new RolloutEnvironmentsArgs(), options);
    }

    /**
     * Observed service health in the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection);
    }

    /**
     * Observed service health in the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection) {
        return $_field("serviceEnvironmentHealths", selection);
    }

    /**
     * Observed service health in the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Observed service health in the environment. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdEnvironmentCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Number of services with observed health in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder servicesCount() {
        return $_field("servicesCount");
    }

    /**
     * Number of services with observed health in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentCgBuilder servicesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("servicesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Tier of the environment.
     */
    public CdEnvironmentCgBuilder tier() {
        return $_field("tier");
    }

    /**
     * Tier of the environment.
     */
    public CdEnvironmentCgBuilder tier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("tier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the environment was last updated.
     */
    public CdEnvironmentCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the environment was last updated.
     */
    public CdEnvironmentCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>applications</code>. The required ones are always parameters of the method.
     */
    public static class ApplicationsArgs extends CgFieldBuilder<ApplicationsArgs> {

        public ApplicationsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApplicationsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApplicationsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApplicationsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApplicationsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApplicationsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApplicationsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApplicationsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApplicationsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>environmentDriverBindings</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentDriverBindingsArgs extends CgFieldBuilder<EnvironmentDriverBindingsArgs> {

        public EnvironmentDriverBindingsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentDriverBindingsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentDriverBindingsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentDriverBindingsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentDriverBindingsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentDriverBindingsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentDriverBindingsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentDriverBindingsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentDriverBindingsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>rolloutEnvironments</code>. The required ones are always parameters of the method.
     */
    public static class RolloutEnvironmentsArgs extends CgFieldBuilder<RolloutEnvironmentsArgs> {

        public RolloutEnvironmentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutEnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutEnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutEnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutEnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutEnvironmentsArgs last(Consumer<CgArgBuilder> options) {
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
