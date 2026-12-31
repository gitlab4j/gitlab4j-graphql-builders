package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Types of scans enabled on a merge request
 */
public class EnabledSecurityScansCgBuilder extends CgTypeBuilder<EnabledSecurityScansCgBuilder> {

    public EnabledSecurityScansCgBuilder() {
        super("EnabledSecurityScans");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EnabledSecurityScansCgBuilder $_addAllFields() {
        $_field("apiFuzzing");
        $_field("clusterImageScanning");
        $_field("containerScanning");
        $_field("coverageFuzzing");
        $_field("dast");
        $_field("dependencyScanning");
        $_field("ready");
        $_field("sarif");
        $_field("sast");
        $_field("secretDetection");
        return this;
    }

    /**
     * `true` if there is a Api fuzzing scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder apiFuzzing() {
        return $_field("apiFuzzing");
    }

    /**
     * `true` if there is a Api fuzzing scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder apiFuzzing(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("apiFuzzing", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Cluster image scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder clusterImageScanning() {
        return $_field("clusterImageScanning");
    }

    /**
     * `true` if there is a Cluster image scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder clusterImageScanning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("clusterImageScanning", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Container scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder containerScanning() {
        return $_field("containerScanning");
    }

    /**
     * `true` if there is a Container scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder containerScanning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("containerScanning", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Coverage fuzzing scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder coverageFuzzing() {
        return $_field("coverageFuzzing");
    }

    /**
     * `true` if there is a Coverage fuzzing scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder coverageFuzzing(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("coverageFuzzing", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Dast scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder dast() {
        return $_field("dast");
    }

    /**
     * `true` if there is a Dast scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder dast(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dast", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Dependency scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder dependencyScanning() {
        return $_field("dependencyScanning");
    }

    /**
     * `true` if there is a Dependency scanning scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder dependencyScanning(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencyScanning", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Returns `true` when report processing has been completed.
     */
    public EnabledSecurityScansCgBuilder ready() {
        return $_field("ready");
    }

    /**
     * Returns `true` when report processing has been completed.
     */
    public EnabledSecurityScansCgBuilder ready(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ready", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Sarif scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder sarif() {
        return $_field("sarif");
    }

    /**
     * `true` if there is a Sarif scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder sarif(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sarif", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Sast scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder sast() {
        return $_field("sast");
    }

    /**
     * `true` if there is a Sast scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder sast(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sast", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * `true` if there is a Secret detection scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder secretDetection() {
        return $_field("secretDetection");
    }

    /**
     * `true` if there is a Secret detection scan in the pipeline
     */
    public EnabledSecurityScansCgBuilder secretDetection(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("secretDetection", new CgFieldBuilder.WithoutArgs(), options);
    }
}
