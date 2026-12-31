package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Status of a scan profile for a project.
 */
public class ScanProfileProjectStatusCgBuilder extends CgTypeBuilder<ScanProfileProjectStatusCgBuilder> {

    public ScanProfileProjectStatusCgBuilder() {
        super("ScanProfileProjectStatus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ScanProfileProjectStatusCgBuilder $_addAllFields() {
        $_field("buildId");
        $_field("consecutiveFailureCount");
        $_field("consecutiveSuccessCount");
        $_field("lastScanAt");
        $_field("status");
        return this;
    }

    /**
     * ID of the last CI job that updated the status.
     */
    public ScanProfileProjectStatusCgBuilder buildId() {
        return $_field("buildId");
    }

    /**
     * ID of the last CI job that updated the status.
     */
    public ScanProfileProjectStatusCgBuilder buildId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("buildId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive failed scans.
     */
    public ScanProfileProjectStatusCgBuilder consecutiveFailureCount() {
        return $_field("consecutiveFailureCount");
    }

    /**
     * Number of consecutive failed scans.
     */
    public ScanProfileProjectStatusCgBuilder consecutiveFailureCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("consecutiveFailureCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of consecutive successful scans.
     */
    public ScanProfileProjectStatusCgBuilder consecutiveSuccessCount() {
        return $_field("consecutiveSuccessCount");
    }

    /**
     * Number of consecutive successful scans.
     */
    public ScanProfileProjectStatusCgBuilder consecutiveSuccessCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("consecutiveSuccessCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of the last profile-triggered scan.
     */
    public ScanProfileProjectStatusCgBuilder lastScanAt() {
        return $_field("lastScanAt");
    }

    /**
     * Timestamp of the last profile-triggered scan.
     */
    public ScanProfileProjectStatusCgBuilder lastScanAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastScanAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan profile associated with the status.
     */
    public ScanProfileProjectStatusCgBuilder scanProfile(Consumer<ScanProfileTypeCgBuilder> selection) {
        return $_field("scanProfile", new ScanProfileTypeCgBuilder(), selection);
    }

    /**
     * Scan profile associated with the status.
     */
    public ScanProfileProjectStatusCgBuilder scanProfile(ScanProfileTypeCgBuilder selection) {
        return $_field("scanProfile", selection);
    }

    /**
     * Scan profile associated with the status.
     */
    public ScanProfileProjectStatusCgBuilder scanProfile(Consumer<ScanProfileTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfile", new ScanProfileTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Scan profile associated with the status.
     */
    public ScanProfileProjectStatusCgBuilder scanProfile(ScanProfileTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanProfile", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Computed display status: NOT_CONFIGURED, PENDING, ACTIVE, WARNING, FAILED, or STALE.
     */
    public ScanProfileProjectStatusCgBuilder status() {
        return $_field("status");
    }

    /**
     * Computed display status: NOT_CONFIGURED, PENDING, ACTIVE, WARNING, FAILED, or STALE.
     */
    public ScanProfileProjectStatusCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
