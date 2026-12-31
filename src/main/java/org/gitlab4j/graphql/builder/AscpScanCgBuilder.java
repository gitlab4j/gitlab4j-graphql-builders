package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An ASCP scan of a project
 */
public class AscpScanCgBuilder extends CgTypeBuilder<AscpScanCgBuilder> {

    public AscpScanCgBuilder() {
        super("AscpScan");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AscpScanCgBuilder $_addAllFields() {
        $_field("baseCommitSha");
        $_field("commitSha");
        $_field("createdAt");
        $_field("id");
        $_field("scanSequence");
        $_field("scanType");
        $_field("updatedAt");
        return this;
    }

    /**
     * Base commit SHA for incremental scans.
     */
    public AscpScanCgBuilder baseCommitSha() {
        return $_field("baseCommitSha");
    }

    /**
     * Base commit SHA for incremental scans.
     */
    public AscpScanCgBuilder baseCommitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseCommitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference to the base scan for incremental scans.
     */
    public AscpScanCgBuilder baseScan(Consumer<AscpScanCgBuilder> selection) {
        return $_field("baseScan", new AscpScanCgBuilder(), selection);
    }

    /**
     * Reference to the base scan for incremental scans.
     */
    public AscpScanCgBuilder baseScan(AscpScanCgBuilder selection) {
        return $_field("baseScan", selection);
    }

    /**
     * Reference to the base scan for incremental scans.
     */
    public AscpScanCgBuilder baseScan(Consumer<AscpScanCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseScan", new AscpScanCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference to the base scan for incremental scans.
     */
    public AscpScanCgBuilder baseScan(AscpScanCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseScan", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Git commit SHA that was scanned.
     */
    public AscpScanCgBuilder commitSha() {
        return $_field("commitSha");
    }

    /**
     * Git commit SHA that was scanned.
     */
    public AscpScanCgBuilder commitSha(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commitSha", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the scan was created.
     */
    public AscpScanCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the scan was created.
     */
    public AscpScanCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the scan.
     */
    public AscpScanCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the scan.
     */
    public AscpScanCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sequence number of the scan within the project.
     */
    public AscpScanCgBuilder scanSequence() {
        return $_field("scanSequence");
    }

    /**
     * Sequence number of the scan within the project.
     */
    public AscpScanCgBuilder scanSequence(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanSequence", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of scan (full or incremental).
     */
    public AscpScanCgBuilder scanType() {
        return $_field("scanType");
    }

    /**
     * Type of scan (full or incremental).
     */
    public AscpScanCgBuilder scanType(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("scanType", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the scan was last updated.
     */
    public AscpScanCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the scan was last updated.
     */
    public AscpScanCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
