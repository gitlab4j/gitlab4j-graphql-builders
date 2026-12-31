package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability counts grouped by severity level
 */
public class VulnerabilitiesPerSeverityCgBuilder extends CgTypeBuilder<VulnerabilitiesPerSeverityCgBuilder> {

    public VulnerabilitiesPerSeverityCgBuilder() {
        super("VulnerabilitiesPerSeverity");
    }

    /**
     * Number of CRITICAL severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder critical(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("critical", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of CRITICAL severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder critical(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("critical", selection);
    }

    /**
     * Number of CRITICAL severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder critical(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("critical", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of CRITICAL severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder critical(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("critical", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of HIGH severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder high(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("high", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of HIGH severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder high(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("high", selection);
    }

    /**
     * Number of HIGH severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder high(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("high", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of HIGH severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder high(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("high", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of INFO severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder info(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("info", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of INFO severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder info(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("info", selection);
    }

    /**
     * Number of INFO severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder info(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("info", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of INFO severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder info(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("info", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of LOW severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder low(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("low", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of LOW severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder low(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("low", selection);
    }

    /**
     * Number of LOW severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder low(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("low", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of LOW severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder low(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("low", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of MEDIUM severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder medium(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("medium", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of MEDIUM severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder medium(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("medium", selection);
    }

    /**
     * Number of MEDIUM severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder medium(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("medium", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of MEDIUM severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder medium(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("medium", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of UNKNOWN severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder unknown(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("unknown", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Number of UNKNOWN severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder unknown(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("unknown", selection);
    }

    /**
     * Number of UNKNOWN severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder unknown(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unknown", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of UNKNOWN severity vulnerabilities.
     */
    public VulnerabilitiesPerSeverityCgBuilder unknown(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unknown", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
