package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the count of vulnerabilities by severity on a particular day. This data is retained for 365 days
 */
public class VulnerabilitiesCountByDayCgBuilder extends CgTypeBuilder<VulnerabilitiesCountByDayCgBuilder> {

    public VulnerabilitiesCountByDayCgBuilder() {
        super("VulnerabilitiesCountByDay");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesCountByDayCgBuilder $_addAllFields() {
        $_field("critical");
        $_field("date");
        $_field("high");
        $_field("info");
        $_field("low");
        $_field("medium");
        $_field("total");
        $_field("unknown");
        return this;
    }

    /**
     * Total number of vulnerabilities on a particular day with critical severity
     */
    public VulnerabilitiesCountByDayCgBuilder critical() {
        return $_field("critical");
    }

    /**
     * Total number of vulnerabilities on a particular day with critical severity
     */
    public VulnerabilitiesCountByDayCgBuilder critical(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("critical", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date for the count.
     */
    public VulnerabilitiesCountByDayCgBuilder date() {
        return $_field("date");
    }

    /**
     * Date for the count.
     */
    public VulnerabilitiesCountByDayCgBuilder date(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("date", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day with high severity
     */
    public VulnerabilitiesCountByDayCgBuilder high() {
        return $_field("high");
    }

    /**
     * Total number of vulnerabilities on a particular day with high severity
     */
    public VulnerabilitiesCountByDayCgBuilder high(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("high", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day with info severity
     */
    public VulnerabilitiesCountByDayCgBuilder info() {
        return $_field("info");
    }

    /**
     * Total number of vulnerabilities on a particular day with info severity
     */
    public VulnerabilitiesCountByDayCgBuilder info(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("info", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day with low severity
     */
    public VulnerabilitiesCountByDayCgBuilder low() {
        return $_field("low");
    }

    /**
     * Total number of vulnerabilities on a particular day with low severity
     */
    public VulnerabilitiesCountByDayCgBuilder low(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("low", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day with medium severity
     */
    public VulnerabilitiesCountByDayCgBuilder medium() {
        return $_field("medium");
    }

    /**
     * Total number of vulnerabilities on a particular day with medium severity
     */
    public VulnerabilitiesCountByDayCgBuilder medium(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("medium", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day.
     */
    public VulnerabilitiesCountByDayCgBuilder total() {
        return $_field("total");
    }

    /**
     * Total number of vulnerabilities on a particular day.
     */
    public VulnerabilitiesCountByDayCgBuilder total(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("total", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of vulnerabilities on a particular day with unknown severity
     */
    public VulnerabilitiesCountByDayCgBuilder unknown() {
        return $_field("unknown");
    }

    /**
     * Total number of vulnerabilities on a particular day with unknown severity
     */
    public VulnerabilitiesCountByDayCgBuilder unknown(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("unknown", new CgFieldBuilder.WithoutArgs(), options);
    }
}
