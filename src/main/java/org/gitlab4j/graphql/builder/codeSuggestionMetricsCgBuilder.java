package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Requires ClickHouse. Premium and Ultimate only.
 */
public class codeSuggestionMetricsCgBuilder extends CgTypeBuilder<codeSuggestionMetricsCgBuilder> {

    public codeSuggestionMetricsCgBuilder() {
        super("codeSuggestionMetrics");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public codeSuggestionMetricsCgBuilder $_addAllFields() {
        $_field("acceptedCount");
        $_field("acceptedLinesOfCode");
        $_field("contributorsCount");
        $_field("ideNames");
        $_field("languages");
        $_field("shownCount");
        $_field("shownLinesOfCode");
        return this;
    }

    /**
     * Total count of code suggestions accepted.
     */
    public codeSuggestionMetricsCgBuilder acceptedCount() {
        return $_field("acceptedCount");
    }

    /**
     * Total count of code suggestions accepted.
     */
    public codeSuggestionMetricsCgBuilder acceptedCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptedCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sum of lines of code from code suggestions accepted.
     */
    public codeSuggestionMetricsCgBuilder acceptedLinesOfCode() {
        return $_field("acceptedLinesOfCode");
    }

    /**
     * Sum of lines of code from code suggestions accepted.
     */
    public codeSuggestionMetricsCgBuilder acceptedLinesOfCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("acceptedLinesOfCode", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of code contributors who used GitLab Duo Code Suggestions features.
     */
    public codeSuggestionMetricsCgBuilder contributorsCount() {
        return $_field("contributorsCount");
    }

    /**
     * Number of code contributors who used GitLab Duo Code Suggestions features.
     */
    public codeSuggestionMetricsCgBuilder contributorsCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("contributorsCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of IDE names with at least one suggestion shown or accepted.
     */
    public codeSuggestionMetricsCgBuilder ideNames() {
        return $_field("ideNames");
    }

    /**
     * List of IDE names with at least one suggestion shown or accepted.
     */
    public codeSuggestionMetricsCgBuilder ideNames(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("ideNames", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of languages with at least one suggestion shown or accepted.
     */
    public codeSuggestionMetricsCgBuilder languages() {
        return $_field("languages");
    }

    /**
     * List of languages with at least one suggestion shown or accepted.
     */
    public codeSuggestionMetricsCgBuilder languages(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("languages", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total count of code suggestions shown.
     */
    public codeSuggestionMetricsCgBuilder shownCount() {
        return $_field("shownCount");
    }

    /**
     * Total count of code suggestions shown.
     */
    public codeSuggestionMetricsCgBuilder shownCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shownCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Sum of lines of code from code suggestions shown.
     */
    public codeSuggestionMetricsCgBuilder shownLinesOfCode() {
        return $_field("shownLinesOfCode");
    }

    /**
     * Sum of lines of code from code suggestions shown.
     */
    public codeSuggestionMetricsCgBuilder shownLinesOfCode(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("shownLinesOfCode", new CgFieldBuilder.WithoutArgs(), options);
    }
}
