package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents total number of alerts for the represented categories
 */
public class AlertManagementAlertStatusCountsTypeCgBuilder extends CgTypeBuilder<AlertManagementAlertStatusCountsTypeCgBuilder> {

    public AlertManagementAlertStatusCountsTypeCgBuilder() {
        super("AlertManagementAlertStatusCountsType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder $_addAllFields() {
        $_field("acknowledged");
        $_field("all");
        $_field("ignored");
        $_field("open");
        $_field("resolved");
        $_field("triggered");
        return this;
    }

    /**
     * Number of alerts with status ACKNOWLEDGED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder acknowledged() {
        return $_field("acknowledged");
    }

    /**
     * Number of alerts with status ACKNOWLEDGED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder acknowledged(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acknowledged", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of alerts for the project.
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder all() {
        return $_field("all");
    }

    /**
     * Total number of alerts for the project.
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of alerts with status IGNORED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder ignored() {
        return $_field("ignored");
    }

    /**
     * Number of alerts with status IGNORED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder ignored(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ignored", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of alerts with status TRIGGERED or ACKNOWLEDGED for the project.
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder open() {
        return $_field("open");
    }

    /**
     * Number of alerts with status TRIGGERED or ACKNOWLEDGED for the project.
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder open(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("open", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of alerts with status RESOLVED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder resolved() {
        return $_field("resolved");
    }

    /**
     * Number of alerts with status RESOLVED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder resolved(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resolved", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of alerts with status TRIGGERED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder triggered() {
        return $_field("triggered");
    }

    /**
     * Number of alerts with status TRIGGERED for the project
     */
    public AlertManagementAlertStatusCountsTypeCgBuilder triggered(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("triggered", new CgFieldBuilder.WithoutArgs(), options);
    }
}
