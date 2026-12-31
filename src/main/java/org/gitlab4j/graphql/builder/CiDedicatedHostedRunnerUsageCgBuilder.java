package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Compute usage data for hosted runners on GitLab Dedicated.
 */
public class CiDedicatedHostedRunnerUsageCgBuilder extends CgTypeBuilder<CiDedicatedHostedRunnerUsageCgBuilder> {

    public CiDedicatedHostedRunnerUsageCgBuilder() {
        super("CiDedicatedHostedRunnerUsage");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder $_addAllFields() {
        $_field("billingMonth");
        $_field("billingMonthIso8601");
        $_field("computeMinutes");
        $_field("computeMinutesUsage");
        $_field("durationMinutes");
        $_field("durationSeconds");
        return this;
    }

    /**
     * Month of the usage data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder billingMonth() {
        return $_field("billingMonth");
    }

    /**
     * Month of the usage data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder billingMonth(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billingMonth", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the billing month in ISO 8601 format.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder billingMonthIso8601() {
        return $_field("billingMonthIso8601");
    }

    /**
     * Timestamp of the billing month in ISO 8601 format.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder billingMonthIso8601(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("billingMonthIso8601", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total compute minutes used across all namespaces. Values are rounded down to the nearest integer.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder computeMinutes() {
        return $_field("computeMinutes");
    }

    /**
     * Total compute minutes used across all namespaces. Values are rounded down to the nearest integer.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder computeMinutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("computeMinutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total compute minutes used across all namespaces.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder computeMinutesUsage() {
        return $_field("computeMinutesUsage");
    }

    /**
     * Total compute minutes used across all namespaces.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder computeMinutesUsage(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("computeMinutesUsage", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration in minutes of runner usage.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder durationMinutes() {
        return $_field("durationMinutes");
    }

    /**
     * Total duration in minutes of runner usage.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder durationMinutes(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationMinutes", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total duration in seconds of runner usage. Values are rounded down to the nearest integer.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder durationSeconds() {
        return $_field("durationSeconds");
    }

    /**
     * Total duration in seconds of runner usage. Values are rounded down to the nearest integer.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder durationSeconds(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("durationSeconds", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace associated with the usage data. Null for instance aggregate data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder rootNamespace(Consumer<NamespaceUnionCgBuilder> selection) {
        return $_field("rootNamespace", new NamespaceUnionCgBuilder(), selection);
    }

    /**
     * Namespace associated with the usage data. Null for instance aggregate data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder rootNamespace(NamespaceUnionCgBuilder selection) {
        return $_field("rootNamespace", selection);
    }

    /**
     * Namespace associated with the usage data. Null for instance aggregate data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder rootNamespace(Consumer<NamespaceUnionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", new NamespaceUnionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Namespace associated with the usage data. Null for instance aggregate data.
     */
    public CiDedicatedHostedRunnerUsageCgBuilder rootNamespace(NamespaceUnionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rootNamespace", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
