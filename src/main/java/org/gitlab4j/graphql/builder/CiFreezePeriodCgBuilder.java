package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a deployment freeze window of a project
 */
public class CiFreezePeriodCgBuilder extends CgTypeBuilder<CiFreezePeriodCgBuilder> {

    public CiFreezePeriodCgBuilder() {
        super("CiFreezePeriod");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiFreezePeriodCgBuilder $_addAllFields() {
        $_field("cronTimezone");
        $_field("endCron");
        $_field("endTime");
        $_field("startCron");
        $_field("startTime");
        $_field("status");
        return this;
    }

    /**
     * Time zone for the cron fields, defaults to UTC if not provided.
     */
    public CiFreezePeriodCgBuilder cronTimezone() {
        return $_field("cronTimezone");
    }

    /**
     * Time zone for the cron fields, defaults to UTC if not provided.
     */
    public CiFreezePeriodCgBuilder cronTimezone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cronTimezone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * End of the freeze period in cron format.
     */
    public CiFreezePeriodCgBuilder endCron() {
        return $_field("endCron");
    }

    /**
     * End of the freeze period in cron format.
     */
    public CiFreezePeriodCgBuilder endCron(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endCron", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp (UTC) of when the current/next active period ends.
     */
    public CiFreezePeriodCgBuilder endTime() {
        return $_field("endTime");
    }

    /**
     * Timestamp (UTC) of when the current/next active period ends.
     */
    public CiFreezePeriodCgBuilder endTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("endTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Start of the freeze period in cron format.
     */
    public CiFreezePeriodCgBuilder startCron() {
        return $_field("startCron");
    }

    /**
     * Start of the freeze period in cron format.
     */
    public CiFreezePeriodCgBuilder startCron(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startCron", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp (UTC) of when the current/next active period starts.
     */
    public CiFreezePeriodCgBuilder startTime() {
        return $_field("startTime");
    }

    /**
     * Timestamp (UTC) of when the current/next active period starts.
     */
    public CiFreezePeriodCgBuilder startTime(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("startTime", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Freeze period status.
     */
    public CiFreezePeriodCgBuilder status() {
        return $_field("status");
    }

    /**
     * Freeze period status.
     */
    public CiFreezePeriodCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }
}
