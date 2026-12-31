package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a degradation on the compared codequality report.
 */
public class CodequalityReportsComparerReportDegradationCgBuilder extends CgTypeBuilder<CodequalityReportsComparerReportDegradationCgBuilder> {

    public CodequalityReportsComparerReportDegradationCgBuilder() {
        super("CodequalityReportsComparerReportDegradation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder $_addAllFields() {
        $_field("description");
        $_field("engineName");
        $_field("filePath");
        $_field("fingerprint");
        $_field("line");
        $_field("severity");
        $_field("webUrl");
        return this;
    }

    /**
     * Description of the code quality degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the code quality degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code quality plugin that reported the degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder engineName() {
        return $_field("engineName");
    }

    /**
     * Code quality plugin that reported the degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder engineName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("engineName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the file containing the code quality degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder filePath() {
        return $_field("filePath");
    }

    /**
     * Relative path to the file containing the code quality degradation.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder filePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("filePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique fingerprint to identify the code quality degradation. For example, an MD5 hash.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder fingerprint() {
        return $_field("fingerprint");
    }

    /**
     * Unique fingerprint to identify the code quality degradation. For example, an MD5 hash.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder fingerprint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fingerprint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line on which the code quality degradation occurred.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder line() {
        return $_field("line");
    }

    /**
     * Line on which the code quality degradation occurred.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder line(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("line", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Severity of the code quality degradation (BLOCKER, CRITICAL, MAJOR, MINOR, INFO, UNKNOWN).
     */
    public CodequalityReportsComparerReportDegradationCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Severity of the code quality degradation (BLOCKER, CRITICAL, MAJOR, MINOR, INFO, UNKNOWN).
     */
    public CodequalityReportsComparerReportDegradationCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the file along with line number.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL to the file along with line number.
     */
    public CodequalityReportsComparerReportDegradationCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
