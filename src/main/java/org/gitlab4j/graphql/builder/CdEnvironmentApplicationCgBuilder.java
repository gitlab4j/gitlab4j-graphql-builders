package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An application with services in a continuous deployment environment.
 */
public class CdEnvironmentApplicationCgBuilder extends CgTypeBuilder<CdEnvironmentApplicationCgBuilder> {

    public CdEnvironmentApplicationCgBuilder() {
        super("CdEnvironmentApplication");
    }

    /**
     * Application with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder application(Consumer<CdApplicationCgBuilder> selection) {
        return $_field("application", new CdApplicationCgBuilder(), selection);
    }

    /**
     * Application with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder application(CdApplicationCgBuilder selection) {
        return $_field("application", selection);
    }

    /**
     * Application with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder application(Consumer<CdApplicationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", new CdApplicationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Application with services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder application(CdApplicationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("application", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Observed health of the application's services in the environment, each with the versions currently deployed there. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection);
    }

    /**
     * Observed health of the application's services in the environment, each with the versions currently deployed there. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection) {
        return $_field("serviceEnvironmentHealths", selection);
    }

    /**
     * Observed health of the application's services in the environment, each with the versions currently deployed there. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder serviceEnvironmentHealths(Consumer<CdServiceEnvironmentHealthConnectionCgBuilder> selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", new CdServiceEnvironmentHealthConnectionCgBuilder(), selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Observed health of the application's services in the environment, each with the versions currently deployed there. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder serviceEnvironmentHealths(CdServiceEnvironmentHealthConnectionCgBuilder selection, Consumer<ServiceEnvironmentHealthsArgs> options) {
        return $_field("serviceEnvironmentHealths", selection, new ServiceEnvironmentHealthsArgs(), options);
    }

    /**
     * Number of the application's services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder servicesCount() {
        return $_field("servicesCount");
    }

    /**
     * Number of the application's services in the environment. Introduced in GitLab 19.3: Status: Experiment.
     */
    public CdEnvironmentApplicationCgBuilder servicesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("servicesCount", new CgFieldBuilder.WithoutArgs(), options);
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
