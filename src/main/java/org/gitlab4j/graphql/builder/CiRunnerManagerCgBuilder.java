package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiRunnerManagerCgBuilder extends CgTypeBuilder<CiRunnerManagerCgBuilder> {

    public CiRunnerManagerCgBuilder() {
        super("CiRunnerManager");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiRunnerManagerCgBuilder $_addAllFields() {
        $_field("architectureName");
        $_field("contactedAt");
        $_field("createdAt");
        $_field("executorName");
        $_field("id");
        $_field("ipAddress");
        $_field("jobExecutionStatus");
        $_field("platformName");
        $_field("revision");
        $_field("status");
        $_field("systemId");
        $_field("upgradeStatus");
        $_field("version");
        return this;
    }

    /**
     * Architecture provided by the runner manager.
     */
    public CiRunnerManagerCgBuilder architectureName() {
        return $_field("architectureName");
    }

    /**
     * Architecture provided by the runner manager.
     */
    public CiRunnerManagerCgBuilder architectureName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("architectureName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of last contact from the runner manager.
     */
    public CiRunnerManagerCgBuilder contactedAt() {
        return $_field("contactedAt");
    }

    /**
     * Timestamp of last contact from the runner manager.
     */
    public CiRunnerManagerCgBuilder contactedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contactedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of creation of the runner manager.
     */
    public CiRunnerManagerCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of creation of the runner manager.
     */
    public CiRunnerManagerCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Executor last advertised by the runner.
     */
    public CiRunnerManagerCgBuilder executorName() {
        return $_field("executorName");
    }

    /**
     * Executor last advertised by the runner.
     */
    public CiRunnerManagerCgBuilder executorName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("executorName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the runner manager.
     */
    public CiRunnerManagerCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the runner manager.
     */
    public CiRunnerManagerCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * IP address of the runner manager.
     */
    public CiRunnerManagerCgBuilder ipAddress() {
        return $_field("ipAddress");
    }

    /**
     * IP address of the runner manager.
     */
    public CiRunnerManagerCgBuilder ipAddress(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ipAddress", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Job execution status of the runner manager.
     */
    public CiRunnerManagerCgBuilder jobExecutionStatus() {
        return $_field("jobExecutionStatus");
    }

    /**
     * Job execution status of the runner manager.
     */
    public CiRunnerManagerCgBuilder jobExecutionStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("jobExecutionStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Platform provided by the runner manager.
     */
    public CiRunnerManagerCgBuilder platformName() {
        return $_field("platformName");
    }

    /**
     * Platform provided by the runner manager.
     */
    public CiRunnerManagerCgBuilder platformName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("platformName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Revision of the runner.
     */
    public CiRunnerManagerCgBuilder revision() {
        return $_field("revision");
    }

    /**
     * Revision of the runner.
     */
    public CiRunnerManagerCgBuilder revision(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("revision", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner configuration for the runner manager.
     */
    public CiRunnerManagerCgBuilder runner(Consumer<CiRunnerCgBuilder> selection) {
        return $_field("runner", new CiRunnerCgBuilder(), selection);
    }

    /**
     * Runner configuration for the runner manager.
     */
    public CiRunnerManagerCgBuilder runner(CiRunnerCgBuilder selection) {
        return $_field("runner", selection);
    }

    /**
     * Runner configuration for the runner manager.
     */
    public CiRunnerManagerCgBuilder runner(Consumer<CiRunnerCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runner", new CiRunnerCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Runner configuration for the runner manager.
     */
    public CiRunnerManagerCgBuilder runner(CiRunnerCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("runner", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the runner manager.
     */
    public CiRunnerManagerCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of the runner manager.
     */
    public CiRunnerManagerCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * System ID associated with the runner manager.
     */
    public CiRunnerManagerCgBuilder systemId() {
        return $_field("systemId");
    }

    /**
     * System ID associated with the runner manager.
     */
    public CiRunnerManagerCgBuilder systemId(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("systemId", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Availability of upgrades for the runner manager.
     */
    public CiRunnerManagerCgBuilder upgradeStatus() {
        return $_field("upgradeStatus");
    }

    /**
     * Availability of upgrades for the runner manager.
     */
    public CiRunnerManagerCgBuilder upgradeStatus(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("upgradeStatus", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the runner.
     */
    public CiRunnerManagerCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the runner.
     */
    public CiRunnerManagerCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
