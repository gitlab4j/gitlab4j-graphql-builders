package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents summary of a security report
 */
public class SecurityReportSummaryCgBuilder extends CgTypeBuilder<SecurityReportSummaryCgBuilder> {

    public SecurityReportSummaryCgBuilder() {
        super("SecurityReportSummary");
    }

    /**
     * Aggregated counts for the `api_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder apiFuzzing(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("apiFuzzing", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `api_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder apiFuzzing(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("apiFuzzing", selection);
    }

    /**
     * Aggregated counts for the `api_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder apiFuzzing(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiFuzzing", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `api_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder apiFuzzing(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiFuzzing", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `cluster_image_scanning` scan
     */
    public SecurityReportSummaryCgBuilder clusterImageScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("clusterImageScanning", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `cluster_image_scanning` scan
     */
    public SecurityReportSummaryCgBuilder clusterImageScanning(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("clusterImageScanning", selection);
    }

    /**
     * Aggregated counts for the `cluster_image_scanning` scan
     */
    public SecurityReportSummaryCgBuilder clusterImageScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterImageScanning", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `cluster_image_scanning` scan
     */
    public SecurityReportSummaryCgBuilder clusterImageScanning(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterImageScanning", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `container_scanning` scan
     */
    public SecurityReportSummaryCgBuilder containerScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("containerScanning", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `container_scanning` scan
     */
    public SecurityReportSummaryCgBuilder containerScanning(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("containerScanning", selection);
    }

    /**
     * Aggregated counts for the `container_scanning` scan
     */
    public SecurityReportSummaryCgBuilder containerScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanning", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `container_scanning` scan
     */
    public SecurityReportSummaryCgBuilder containerScanning(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanning", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `container_scanning_for_registry` scan
     */
    public SecurityReportSummaryCgBuilder containerScanningForRegistry(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("containerScanningForRegistry", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `container_scanning_for_registry` scan
     */
    public SecurityReportSummaryCgBuilder containerScanningForRegistry(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("containerScanningForRegistry", selection);
    }

    /**
     * Aggregated counts for the `container_scanning_for_registry` scan
     */
    public SecurityReportSummaryCgBuilder containerScanningForRegistry(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanningForRegistry", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `container_scanning_for_registry` scan
     */
    public SecurityReportSummaryCgBuilder containerScanningForRegistry(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanningForRegistry", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `coverage_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder coverageFuzzing(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("coverageFuzzing", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `coverage_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder coverageFuzzing(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("coverageFuzzing", selection);
    }

    /**
     * Aggregated counts for the `coverage_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder coverageFuzzing(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageFuzzing", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `coverage_fuzzing` scan
     */
    public SecurityReportSummaryCgBuilder coverageFuzzing(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageFuzzing", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `dast` scan
     */
    public SecurityReportSummaryCgBuilder dast(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("dast", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `dast` scan
     */
    public SecurityReportSummaryCgBuilder dast(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("dast", selection);
    }

    /**
     * Aggregated counts for the `dast` scan
     */
    public SecurityReportSummaryCgBuilder dast(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dast", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `dast` scan
     */
    public SecurityReportSummaryCgBuilder dast(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dast", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `dependency_scanning` scan
     */
    public SecurityReportSummaryCgBuilder dependencyScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("dependencyScanning", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `dependency_scanning` scan
     */
    public SecurityReportSummaryCgBuilder dependencyScanning(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("dependencyScanning", selection);
    }

    /**
     * Aggregated counts for the `dependency_scanning` scan
     */
    public SecurityReportSummaryCgBuilder dependencyScanning(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyScanning", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `dependency_scanning` scan
     */
    public SecurityReportSummaryCgBuilder dependencyScanning(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyScanning", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `generic` scan
     */
    public SecurityReportSummaryCgBuilder generic(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("generic", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `generic` scan
     */
    public SecurityReportSummaryCgBuilder generic(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("generic", selection);
    }

    /**
     * Aggregated counts for the `generic` scan
     */
    public SecurityReportSummaryCgBuilder generic(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generic", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `generic` scan
     */
    public SecurityReportSummaryCgBuilder generic(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("generic", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `sarif` scan
     */
    public SecurityReportSummaryCgBuilder sarif(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("sarif", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `sarif` scan
     */
    public SecurityReportSummaryCgBuilder sarif(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("sarif", selection);
    }

    /**
     * Aggregated counts for the `sarif` scan
     */
    public SecurityReportSummaryCgBuilder sarif(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sarif", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `sarif` scan
     */
    public SecurityReportSummaryCgBuilder sarif(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sarif", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `sast` scan
     */
    public SecurityReportSummaryCgBuilder sast(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("sast", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `sast` scan
     */
    public SecurityReportSummaryCgBuilder sast(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("sast", selection);
    }

    /**
     * Aggregated counts for the `sast` scan
     */
    public SecurityReportSummaryCgBuilder sast(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sast", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `sast` scan
     */
    public SecurityReportSummaryCgBuilder sast(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sast", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `secret_detection` scan
     */
    public SecurityReportSummaryCgBuilder secretDetection(Consumer<SecurityReportSummarySectionCgBuilder> selection) {
        return $_field("secretDetection", new SecurityReportSummarySectionCgBuilder(), selection);
    }

    /**
     * Aggregated counts for the `secret_detection` scan
     */
    public SecurityReportSummaryCgBuilder secretDetection(SecurityReportSummarySectionCgBuilder selection) {
        return $_field("secretDetection", selection);
    }

    /**
     * Aggregated counts for the `secret_detection` scan
     */
    public SecurityReportSummaryCgBuilder secretDetection(Consumer<SecurityReportSummarySectionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretDetection", new SecurityReportSummarySectionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Aggregated counts for the `secret_detection` scan
     */
    public SecurityReportSummaryCgBuilder secretDetection(SecurityReportSummarySectionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretDetection", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
