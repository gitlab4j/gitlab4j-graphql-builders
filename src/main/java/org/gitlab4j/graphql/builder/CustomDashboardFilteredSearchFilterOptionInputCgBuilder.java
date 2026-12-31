package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Configuration for a single filtered search token.
 */
public class CustomDashboardFilteredSearchFilterOptionInputCgBuilder extends CgInputBuilder<CustomDashboardFilteredSearchFilterOptionInputCgBuilder> {

    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder() {
        super("CustomDashboardFilteredSearchFilterOptionInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder $_addAllFields() {
        $_field("maxSuggestions");
        $_field("operator");
        $_field("token");
        $_field("unique");
        return this;
    }

    /**
     * Maximum number of suggestions to display.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder maxSuggestions() {
        return $_field("maxSuggestions");
    }

    /**
     * Maximum number of suggestions to display.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder maxSuggestions(Consumer<CgInputFieldBuilder> options) {
        return $_field("maxSuggestions", options);
    }

    /**
     * Comparison operator for the token.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder operator() {
        return $_field("operator");
    }

    /**
     * Comparison operator for the token.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder operator(Consumer<CgInputFieldBuilder> options) {
        return $_field("operator", options);
    }

    /**
     * Token type for the filter option.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder token() {
        return $_field("token");
    }

    /**
     * Token type for the filter option.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder token(Consumer<CgInputFieldBuilder> options) {
        return $_field("token", options);
    }

    /**
     * Whether only one value can be selected for the token.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder unique() {
        return $_field("unique");
    }

    /**
     * Whether only one value can be selected for the token.
     */
    public CustomDashboardFilteredSearchFilterOptionInputCgBuilder unique(Consumer<CgInputFieldBuilder> options) {
        return $_field("unique", options);
    }
}
