package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Response for `Deployments` aggregation engine
 */
public class DeploymentsAggregationResponseCgBuilder extends CgTypeBuilder<DeploymentsAggregationResponseCgBuilder> {

    public DeploymentsAggregationResponseCgBuilder() {
        super("DeploymentsAggregationResponse");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DeploymentsAggregationResponseCgBuilder $_addAllFields() {
        $_field("canceledRate");
        $_field("deploymentDurationQuantile");
        $_field("failureRate");
        $_field("successRate");
        $_field("totalCount");
        return this;
    }

    /**
     * Deployment canceled rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder canceledRate() {
        return $_field("canceledRate");
    }

    /**
     * Deployment canceled rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder canceledRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canceledRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment duration quantile in milliseconds
     */
    public DeploymentsAggregationResponseCgBuilder deploymentDurationQuantile() {
        return $_field("deploymentDurationQuantile");
    }

    /**
     * Deployment duration quantile in milliseconds
     */
    public DeploymentsAggregationResponseCgBuilder deploymentDurationQuantile(Consumer<DeploymentDurationQuantileArgs> options) {
        return $_field("deploymentDurationQuantile", new DeploymentDurationQuantileArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DeploymentsAggregationResponseCgBuilder dimensions(Consumer<DeploymentsAggregationResponseDimensionsCgBuilder> selection) {
        return $_field("dimensions", new DeploymentsAggregationResponseDimensionsCgBuilder(), selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DeploymentsAggregationResponseCgBuilder dimensions(DeploymentsAggregationResponseDimensionsCgBuilder selection) {
        return $_field("dimensions", selection);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DeploymentsAggregationResponseCgBuilder dimensions(Consumer<DeploymentsAggregationResponseDimensionsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", new DeploymentsAggregationResponseDimensionsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregation dimensions. Every selected dimension will be used for aggregation.
     */
    public DeploymentsAggregationResponseCgBuilder dimensions(DeploymentsAggregationResponseDimensionsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dimensions", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public DeploymentsAggregationResponseCgBuilder duration(Consumer<DeploymentsAggregationResponseDurationMetricsCgBuilder> selection) {
        return $_field("duration", new DeploymentsAggregationResponseDurationMetricsCgBuilder(), selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public DeploymentsAggregationResponseCgBuilder duration(DeploymentsAggregationResponseDurationMetricsCgBuilder selection) {
        return $_field("duration", selection);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public DeploymentsAggregationResponseCgBuilder duration(Consumer<DeploymentsAggregationResponseDurationMetricsCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", new DeploymentsAggregationResponseDurationMetricsCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated `duration` metrics.
     */
    public DeploymentsAggregationResponseCgBuilder duration(DeploymentsAggregationResponseDurationMetricsCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("duration", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment failure rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder failureRate() {
        return $_field("failureRate");
    }

    /**
     * Deployment failure rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder failureRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("failureRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deployment success rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder successRate() {
        return $_field("successRate");
    }

    /**
     * Deployment success rate (out of finished deployments)
     */
    public DeploymentsAggregationResponseCgBuilder successRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("successRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of deployments
     */
    public DeploymentsAggregationResponseCgBuilder totalCount() {
        return $_field("totalCount");
    }

    /**
     * Total number of deployments
     */
    public DeploymentsAggregationResponseCgBuilder totalCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("totalCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>deploymentDurationQuantile</code>. The required ones are always parameters of the method.
     */
    public static class DeploymentDurationQuantileArgs extends CgFieldBuilder<DeploymentDurationQuantileArgs> {

        public DeploymentDurationQuantileArgs $_addAllArgs() {
            $_arg("quantile");
            return this;
        }

        public DeploymentDurationQuantileArgs quantile() {
            return $_arg("quantile");
        }

        public DeploymentDurationQuantileArgs quantile(Consumer<CgArgBuilder> options) {
            return $_arg("quantile", options);
        }
    }
}
