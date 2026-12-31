package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DoraMetricCgBuilder extends CgTypeBuilder<DoraMetricCgBuilder> {

    public DoraMetricCgBuilder() {
        super("DoraMetric");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DoraMetricCgBuilder $_addAllFields() {
        $_field("changeFailureRate");
        $_field("date");
        $_field("deploymentFrequency");
        $_field("leadTimeForChanges");
        $_field("timeToRestoreService");
        return this;
    }

    /**
     * Percentage of deployments that caused incidents in production.
     */
    public DoraMetricCgBuilder changeFailureRate() {
        return $_field("changeFailureRate");
    }

    /**
     * Percentage of deployments that caused incidents in production.
     */
    public DoraMetricCgBuilder changeFailureRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("changeFailureRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date of the data point.
     */
    public DoraMetricCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date of the data point.
     */
    public DoraMetricCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of deployments per day.
     */
    public DoraMetricCgBuilder deploymentFrequency() {
        return $_field("deploymentFrequency");
    }

    /**
     * Number of deployments per day.
     */
    public DoraMetricCgBuilder deploymentFrequency(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deploymentFrequency", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Median time to deploy a merged merge request.
     */
    public DoraMetricCgBuilder leadTimeForChanges() {
        return $_field("leadTimeForChanges");
    }

    /**
     * Median time to deploy a merged merge request.
     */
    public DoraMetricCgBuilder leadTimeForChanges(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("leadTimeForChanges", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Median time to close an incident.
     */
    public DoraMetricCgBuilder timeToRestoreService() {
        return $_field("timeToRestoreService");
    }

    /**
     * Median time to close an incident.
     */
    public DoraMetricCgBuilder timeToRestoreService(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("timeToRestoreService", new CgFieldBuilder.WithoutArgs(), options);
    }
}
