package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an analyzer entity in SAST CI configuration
 */
public class SastCiConfigurationAnalyzersEntityCgBuilder extends CgTypeBuilder<SastCiConfigurationAnalyzersEntityCgBuilder> {

    public SastCiConfigurationAnalyzersEntityCgBuilder() {
        super("SastCiConfigurationAnalyzersEntity");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder $_addAllFields() {
        $_field("description");
        $_field("enabled");
        $_field("label");
        $_field("name");
        return this;
    }

    /**
     * Analyzer description that is displayed on the form.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder description() {
        return $_field("description");
    }

    /**
     * Analyzer description that is displayed on the form.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates whether an analyzer is enabled.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder enabled() {
        return $_field("enabled");
    }

    /**
     * Indicates whether an analyzer is enabled.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder enabled(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("enabled", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Analyzer label used in the config UI.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder label() {
        return $_field("label");
    }

    /**
     * Analyzer label used in the config UI.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder label(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("label", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the analyzer.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of supported variables.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder variables(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection) {
        return $_field("variables", new SastCiConfigurationEntityConnectionCgBuilder(), selection);
    }

    /**
     * List of supported variables.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder variables(SastCiConfigurationEntityConnectionCgBuilder selection) {
        return $_field("variables", selection);
    }

    /**
     * List of supported variables.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder variables(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection, Consumer<VariablesArgs> options) {
        return $_field("variables", new SastCiConfigurationEntityConnectionCgBuilder(), selection, new VariablesArgs(), options);
    }

    /**
     * List of supported variables.
     */
    public SastCiConfigurationAnalyzersEntityCgBuilder variables(SastCiConfigurationEntityConnectionCgBuilder selection, Consumer<VariablesArgs> options) {
        return $_field("variables", selection, new VariablesArgs(), options);
    }

    /**
     * Arguments of <code>variables</code>. The required ones are always parameters of the method.
     */
    public static class VariablesArgs extends CgFieldBuilder<VariablesArgs> {

        public VariablesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VariablesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VariablesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VariablesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VariablesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VariablesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VariablesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VariablesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VariablesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
