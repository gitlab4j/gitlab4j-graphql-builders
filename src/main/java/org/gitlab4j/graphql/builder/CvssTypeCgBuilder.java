package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a vulnerability's CVSS score.
 */
public class CvssTypeCgBuilder extends CgTypeBuilder<CvssTypeCgBuilder> {

    public CvssTypeCgBuilder() {
        super("CvssType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CvssTypeCgBuilder $_addAllFields() {
        $_field("baseScore");
        $_field("overallScore");
        $_field("severity");
        $_field("vector");
        $_field("vendor");
        $_field("version");
        return this;
    }

    /**
     * Base score of the CVSS.
     */
    public CvssTypeCgBuilder baseScore() {
        return $_field("baseScore");
    }

    /**
     * Base score of the CVSS.
     */
    public CvssTypeCgBuilder baseScore(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("baseScore", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Overall score of the CVSS.
     */
    public CvssTypeCgBuilder overallScore() {
        return $_field("overallScore");
    }

    /**
     * Overall score of the CVSS.
     */
    public CvssTypeCgBuilder overallScore(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("overallScore", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity calculated from the overall score.
     */
    public CvssTypeCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity calculated from the overall score.
     */
    public CvssTypeCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CVSS vector string.
     */
    public CvssTypeCgBuilder vector() {
        return $_field("vector");
    }

    /**
     * CVSS vector string.
     */
    public CvssTypeCgBuilder vector(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vector", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vendor who assigned the CVSS score.
     */
    public CvssTypeCgBuilder vendor() {
        return $_field("vendor");
    }

    /**
     * Vendor who assigned the CVSS score.
     */
    public CvssTypeCgBuilder vendor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("vendor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the CVSS.
     */
    public CvssTypeCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the CVSS.
     */
    public CvssTypeCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
