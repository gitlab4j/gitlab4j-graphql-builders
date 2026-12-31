package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment application.
 */
public class CdApplicationCgBuilder extends CgTypeBuilder<CdApplicationCgBuilder> {

    public CdApplicationCgBuilder() {
        super("CdApplication");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdApplicationCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * Flow definitions of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder applicationFlowDefinitions(Consumer<CdApplicationFlowDefinitionConnectionCgBuilder> selection) {
        return $_field("applicationFlowDefinitions", new CdApplicationFlowDefinitionConnectionCgBuilder(), selection);
    }

    /**
     * Flow definitions of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder applicationFlowDefinitions(CdApplicationFlowDefinitionConnectionCgBuilder selection) {
        return $_field("applicationFlowDefinitions", selection);
    }

    /**
     * Flow definitions of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder applicationFlowDefinitions(Consumer<CdApplicationFlowDefinitionConnectionCgBuilder> selection, Consumer<ApplicationFlowDefinitionsArgs> options) {
        return $_field("applicationFlowDefinitions", new CdApplicationFlowDefinitionConnectionCgBuilder(), selection, new ApplicationFlowDefinitionsArgs(), options);
    }

    /**
     * Flow definitions of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder applicationFlowDefinitions(CdApplicationFlowDefinitionConnectionCgBuilder selection, Consumer<ApplicationFlowDefinitionsArgs> options) {
        return $_field("applicationFlowDefinitions", selection, new ApplicationFlowDefinitionsArgs(), options);
    }

    /**
     * Timestamp of when the application was created.
     */
    public CdApplicationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the application was created.
     */
    public CdApplicationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployments actuated by the application, across its most recent rollouts and environments. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder deployments(Consumer<CdDeploymentConnectionCgBuilder> selection) {
        return $_field("deployments", new CdDeploymentConnectionCgBuilder(), selection);
    }

    /**
     * Deployments actuated by the application, across its most recent rollouts and environments. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder deployments(CdDeploymentConnectionCgBuilder selection) {
        return $_field("deployments", selection);
    }

    /**
     * Deployments actuated by the application, across its most recent rollouts and environments. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder deployments(Consumer<CdDeploymentConnectionCgBuilder> selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", new CdDeploymentConnectionCgBuilder(), selection, new DeploymentsArgs(), options);
    }

    /**
     * Deployments actuated by the application, across its most recent rollouts and environments. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder deployments(CdDeploymentConnectionCgBuilder selection, Consumer<DeploymentsArgs> options) {
        return $_field("deployments", selection, new DeploymentsArgs(), options);
    }

    /**
     * Description of the application.
     */
    public CdApplicationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the application.
     */
    public CdApplicationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Distinct environments the application has been rolled out to, based on the application's most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder environments(Consumer<CdEnvironmentConnectionCgBuilder> selection) {
        return $_field("environments", new CdEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Distinct environments the application has been rolled out to, based on the application's most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder environments(CdEnvironmentConnectionCgBuilder selection) {
        return $_field("environments", selection);
    }

    /**
     * Distinct environments the application has been rolled out to, based on the application's most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder environments(Consumer<CdEnvironmentConnectionCgBuilder> selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", new CdEnvironmentConnectionCgBuilder(), selection, new EnvironmentsArgs(), options);
    }

    /**
     * Distinct environments the application has been rolled out to, based on the application's most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder environments(CdEnvironmentConnectionCgBuilder selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", selection, new EnvironmentsArgs(), options);
    }

    /**
     * Worst health reported across the application's services, or null when no health has been reported. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder health() {
        return $_field("health");
    }

    /**
     * Worst health reported across the application's services, or null when no health has been reported. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder health(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("health", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the application.
     */
    public CdApplicationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the application.
     */
    public CdApplicationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the application's most recently finished deployment, among its most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder lastDeployedAt() {
        return $_field("lastDeployedAt");
    }

    /**
     * Timestamp of the application's most recently finished deployment, among its most recent rollouts. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder lastDeployedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastDeployedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Links belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder links(Consumer<CdApplicationLinkConnectionCgBuilder> selection) {
        return $_field("links", new CdApplicationLinkConnectionCgBuilder(), selection);
    }

    /**
     * Links belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder links(CdApplicationLinkConnectionCgBuilder selection) {
        return $_field("links", selection);
    }

    /**
     * Links belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder links(Consumer<CdApplicationLinkConnectionCgBuilder> selection, Consumer<LinksArgs> options) {
        return $_field("links", new CdApplicationLinkConnectionCgBuilder(), selection, new LinksArgs(), options);
    }

    /**
     * Links belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder links(CdApplicationLinkConnectionCgBuilder selection, Consumer<LinksArgs> options) {
        return $_field("links", selection, new LinksArgs(), options);
    }

    /**
     * Name of the application.
     */
    public CdApplicationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the application.
     */
    public CdApplicationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization the application belongs to.
     */
    public CdApplicationCgBuilder organization(Consumer<OrganizationCgBuilder> selection) {
        return $_field("organization", new OrganizationCgBuilder(), selection);
    }

    /**
     * Organization the application belongs to.
     */
    public CdApplicationCgBuilder organization(OrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization the application belongs to.
     */
    public CdApplicationCgBuilder organization(Consumer<OrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new OrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization the application belongs to.
     */
    public CdApplicationCgBuilder organization(OrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Rollouts of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder rollouts(Consumer<CdRolloutConnectionCgBuilder> selection) {
        return $_field("rollouts", new CdRolloutConnectionCgBuilder(), selection);
    }

    /**
     * Rollouts of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder rollouts(CdRolloutConnectionCgBuilder selection) {
        return $_field("rollouts", selection);
    }

    /**
     * Rollouts of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder rollouts(Consumer<CdRolloutConnectionCgBuilder> selection, Consumer<RolloutsArgs> options) {
        return $_field("rollouts", new CdRolloutConnectionCgBuilder(), selection, new RolloutsArgs(), options);
    }

    /**
     * Rollouts of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder rollouts(CdRolloutConnectionCgBuilder selection, Consumer<RolloutsArgs> options) {
        return $_field("rollouts", selection, new RolloutsArgs(), options);
    }

    /**
     * Services belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder services(Consumer<CdServiceConnectionCgBuilder> selection) {
        return $_field("services", new CdServiceConnectionCgBuilder(), selection);
    }

    /**
     * Services belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder services(CdServiceConnectionCgBuilder selection) {
        return $_field("services", selection);
    }

    /**
     * Services belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder services(Consumer<CdServiceConnectionCgBuilder> selection, Consumer<ServicesArgs> options) {
        return $_field("services", new CdServiceConnectionCgBuilder(), selection, new ServicesArgs(), options);
    }

    /**
     * Services belonging to the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder services(CdServiceConnectionCgBuilder selection, Consumer<ServicesArgs> options) {
        return $_field("services", selection, new ServicesArgs(), options);
    }

    /**
     * Current status of the application, derived from its services' worst health and whether it has a rollout in progress, or null when neither applies. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationCgBuilder status() {
        return $_field("status");
    }

    /**
     * Current status of the application, derived from its services' worst health and whether it has a rollout in progress, or null when neither applies. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdApplicationCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the application was last updated.
     */
    public CdApplicationCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the application was last updated.
     */
    public CdApplicationCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions of the current user for the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder userPermissions(Consumer<CdApplicationPermissionsCgBuilder> selection) {
        return $_field("userPermissions", new CdApplicationPermissionsCgBuilder(), selection);
    }

    /**
     * Permissions of the current user for the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder userPermissions(CdApplicationPermissionsCgBuilder selection) {
        return $_field("userPermissions", selection);
    }

    /**
     * Permissions of the current user for the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder userPermissions(Consumer<CdApplicationPermissionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", new CdApplicationPermissionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Permissions of the current user for the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder userPermissions(CdApplicationPermissionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("userPermissions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version sets of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder versionSets(Consumer<CdVersionSetConnectionCgBuilder> selection) {
        return $_field("versionSets", new CdVersionSetConnectionCgBuilder(), selection);
    }

    /**
     * Version sets of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder versionSets(CdVersionSetConnectionCgBuilder selection) {
        return $_field("versionSets", selection);
    }

    /**
     * Version sets of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder versionSets(Consumer<CdVersionSetConnectionCgBuilder> selection, Consumer<VersionSetsArgs> options) {
        return $_field("versionSets", new CdVersionSetConnectionCgBuilder(), selection, new VersionSetsArgs(), options);
    }

    /**
     * Version sets of the application. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdApplicationCgBuilder versionSets(CdVersionSetConnectionCgBuilder selection, Consumer<VersionSetsArgs> options) {
        return $_field("versionSets", selection, new VersionSetsArgs(), options);
    }

    /**
     * Arguments of <code>applicationFlowDefinitions</code>. The required ones are always parameters of the method.
     */
    public static class ApplicationFlowDefinitionsArgs extends CgFieldBuilder<ApplicationFlowDefinitionsArgs> {

        public ApplicationFlowDefinitionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApplicationFlowDefinitionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ApplicationFlowDefinitionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApplicationFlowDefinitionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ApplicationFlowDefinitionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApplicationFlowDefinitionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ApplicationFlowDefinitionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApplicationFlowDefinitionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ApplicationFlowDefinitionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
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

    /**
     * Arguments of <code>environments</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentsArgs extends CgFieldBuilder<EnvironmentsArgs> {

        public EnvironmentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>links</code>. The required ones are always parameters of the method.
     */
    public static class LinksArgs extends CgFieldBuilder<LinksArgs> {

        public LinksArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinksArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public LinksArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinksArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public LinksArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinksArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public LinksArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinksArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public LinksArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>rollouts</code>. The required ones are always parameters of the method.
     */
    public static class RolloutsArgs extends CgFieldBuilder<RolloutsArgs> {

        public RolloutsArgs $_addAllArgs() {
            $_arg("statuses");
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Filter rollouts by status.
         */
        public RolloutsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter rollouts by status.
         */
        public RolloutsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Search rollouts by ID (IID).
         */
        public RolloutsArgs search() {
            return $_arg("search");
        }

        /**
         * Search rollouts by ID (IID).
         */
        public RolloutsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public RolloutsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public RolloutsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public RolloutsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public RolloutsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>services</code>. The required ones are always parameters of the method.
     */
    public static class ServicesArgs extends CgFieldBuilder<ServicesArgs> {

        public ServicesArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search services by name or description.
         */
        public ServicesArgs search() {
            return $_arg("search");
        }

        /**
         * Search services by name or description.
         */
        public ServicesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServicesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ServicesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServicesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ServicesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServicesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ServicesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServicesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ServicesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>versionSets</code>. The required ones are always parameters of the method.
     */
    public static class VersionSetsArgs extends CgFieldBuilder<VersionSetsArgs> {

        public VersionSetsArgs $_addAllArgs() {
            $_arg("search");
            $_arg("statuses");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search version sets by name or description.
         */
        public VersionSetsArgs search() {
            return $_arg("search");
        }

        /**
         * Search version sets by name or description.
         */
        public VersionSetsArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Filter releases by status.
         */
        public VersionSetsArgs statuses() {
            return $_arg("statuses");
        }

        /**
         * Filter releases by status.
         */
        public VersionSetsArgs statuses(Consumer<CgArgBuilder> options) {
            return $_arg("statuses", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionSetsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionSetsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionSetsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionSetsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionSetsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionSetsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionSetsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionSetsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
