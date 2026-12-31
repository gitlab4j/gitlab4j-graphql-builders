package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a CI configuration of SAST
 */
public class SastCiConfigurationCgBuilder extends CgTypeBuilder<SastCiConfigurationCgBuilder> {

    public SastCiConfigurationCgBuilder() {
        super("SastCiConfiguration");
    }

    /**
     * List of analyzers entities attached to SAST configuration.
     */
    public SastCiConfigurationCgBuilder analyzers(Consumer<SastCiConfigurationAnalyzersEntityConnectionCgBuilder> selection) {
        return $_field("analyzers", new SastCiConfigurationAnalyzersEntityConnectionCgBuilder(), selection);
    }

    /**
     * List of analyzers entities attached to SAST configuration.
     */
    public SastCiConfigurationCgBuilder analyzers(SastCiConfigurationAnalyzersEntityConnectionCgBuilder selection) {
        return $_field("analyzers", selection);
    }

    /**
     * List of analyzers entities attached to SAST configuration.
     */
    public SastCiConfigurationCgBuilder analyzers(Consumer<SastCiConfigurationAnalyzersEntityConnectionCgBuilder> selection, Consumer<AnalyzersArgs> options) {
        return $_field("analyzers", new SastCiConfigurationAnalyzersEntityConnectionCgBuilder(), selection, new AnalyzersArgs(), options);
    }

    /**
     * List of analyzers entities attached to SAST configuration.
     */
    public SastCiConfigurationCgBuilder analyzers(SastCiConfigurationAnalyzersEntityConnectionCgBuilder selection, Consumer<AnalyzersArgs> options) {
        return $_field("analyzers", selection, new AnalyzersArgs(), options);
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder global(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection) {
        return $_field("global", new SastCiConfigurationEntityConnectionCgBuilder(), selection);
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder global(SastCiConfigurationEntityConnectionCgBuilder selection) {
        return $_field("global", selection);
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder global(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection, Consumer<GlobalArgs> options) {
        return $_field("global", new SastCiConfigurationEntityConnectionCgBuilder(), selection, new GlobalArgs(), options);
    }

    /**
     * List of global entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder global(SastCiConfigurationEntityConnectionCgBuilder selection, Consumer<GlobalArgs> options) {
        return $_field("global", selection, new GlobalArgs(), options);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder pipeline(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection) {
        return $_field("pipeline", new SastCiConfigurationEntityConnectionCgBuilder(), selection);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder pipeline(SastCiConfigurationEntityConnectionCgBuilder selection) {
        return $_field("pipeline", selection);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder pipeline(Consumer<SastCiConfigurationEntityConnectionCgBuilder> selection, Consumer<PipelineArgs> options) {
        return $_field("pipeline", new SastCiConfigurationEntityConnectionCgBuilder(), selection, new PipelineArgs(), options);
    }

    /**
     * List of pipeline entities related to SAST configuration.
     */
    public SastCiConfigurationCgBuilder pipeline(SastCiConfigurationEntityConnectionCgBuilder selection, Consumer<PipelineArgs> options) {
        return $_field("pipeline", selection, new PipelineArgs(), options);
    }

    /**
     * Arguments of <code>analyzers</code>. The required ones are always parameters of the method.
     */
    public static class AnalyzersArgs extends CgFieldBuilder<AnalyzersArgs> {

        public AnalyzersArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AnalyzersArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public AnalyzersArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AnalyzersArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public AnalyzersArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AnalyzersArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public AnalyzersArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AnalyzersArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public AnalyzersArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>global</code>. The required ones are always parameters of the method.
     */
    public static class GlobalArgs extends CgFieldBuilder<GlobalArgs> {

        public GlobalArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GlobalArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public GlobalArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GlobalArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public GlobalArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GlobalArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public GlobalArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GlobalArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public GlobalArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }

    /**
     * Arguments of <code>pipeline</code>. The required ones are always parameters of the method.
     */
    public static class PipelineArgs extends CgFieldBuilder<PipelineArgs> {

        public PipelineArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public PipelineArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public PipelineArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public PipelineArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public PipelineArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
