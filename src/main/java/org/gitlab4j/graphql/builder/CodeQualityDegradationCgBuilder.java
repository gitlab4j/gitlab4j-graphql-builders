package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a code quality degradation on the pipeline.
 */
public class CodeQualityDegradationCgBuilder extends CgTypeBuilder<CodeQualityDegradationCgBuilder> {

    public CodeQualityDegradationCgBuilder() {
        super("CodeQualityDegradation");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CodeQualityDegradationCgBuilder $_addAllFields() {
        $_field("description");
        $_field("engineName");
        $_field("fingerprint");
        $_field("line");
        $_field("path");
        $_field("severity");
        $_field("webUrl");
        return this;
    }

    /**
     * Description of the code quality degradation.
     */
    public CodeQualityDegradationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the code quality degradation.
     */
    public CodeQualityDegradationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Code Quality plugin that reported the finding.
     */
    public CodeQualityDegradationCgBuilder engineName() {
        return $_field("engineName");
    }

    /**
     * Code Quality plugin that reported the finding.
     */
    public CodeQualityDegradationCgBuilder engineName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("engineName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Unique fingerprint to identify the code quality degradation. For example, an MD5 hash.
     */
    public CodeQualityDegradationCgBuilder fingerprint() {
        return $_field("fingerprint");
    }

    /**
     * Unique fingerprint to identify the code quality degradation. For example, an MD5 hash.
     */
    public CodeQualityDegradationCgBuilder fingerprint(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("fingerprint", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Line on which the code quality degradation occurred.
     */
    public CodeQualityDegradationCgBuilder line() {
        return $_field("line");
    }

    /**
     * Line on which the code quality degradation occurred.
     */
    public CodeQualityDegradationCgBuilder line(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("line", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative path to the file containing the code quality degradation.
     */
    public CodeQualityDegradationCgBuilder path() {
        return $_field("path");
    }

    /**
     * Relative path to the file containing the code quality degradation.
     */
    public CodeQualityDegradationCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of the degradation (BLOCKER, CRITICAL, MAJOR, MINOR, INFO, UNKNOWN).
     */
    public CodeQualityDegradationCgBuilder severity() {
        return $_field("severity");
    }

    /**
     * Status of the degradation (BLOCKER, CRITICAL, MAJOR, MINOR, INFO, UNKNOWN).
     */
    public CodeQualityDegradationCgBuilder severity(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("severity", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the file along with line number.
     */
    public CodeQualityDegradationCgBuilder webUrl() {
        return $_field("webUrl");
    }

    /**
     * URL to the file along with line number.
     */
    public CodeQualityDegradationCgBuilder webUrl(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("webUrl", new CgFieldBuilder.WithoutArgs(), options);
    }
}
