package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigCgBuilder extends CgTypeBuilder<CiConfigCgBuilder> {

    public CiConfigCgBuilder() {
        super("CiConfig");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigCgBuilder $_addAllFields() {
        $_field("errors");
        $_field("mergedYaml");
        $_field("status");
        $_field("warnings");
        return this;
    }

    /**
     * Linting errors.
     */
    public CiConfigCgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Linting errors.
     */
    public CiConfigCgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of included files.
     */
    public CiConfigCgBuilder includes(Consumer<CiConfigIncludeCgBuilder> selection) {
        return $_field("includes", new CiConfigIncludeCgBuilder(), selection);
    }

    /**
     * List of included files.
     */
    public CiConfigCgBuilder includes(CiConfigIncludeCgBuilder selection) {
        return $_field("includes", selection);
    }

    /**
     * List of included files.
     */
    public CiConfigCgBuilder includes(Consumer<CiConfigIncludeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includes", new CiConfigIncludeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of included files.
     */
    public CiConfigCgBuilder includes(CiConfigIncludeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merged CI configuration YAML.
     */
    public CiConfigCgBuilder mergedYaml() {
        return $_field("mergedYaml");
    }

    /**
     * Merged CI configuration YAML.
     */
    public CiConfigCgBuilder mergedYaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedYaml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigCgBuilder stages(Consumer<CiConfigStageConnectionCgBuilder> selection) {
        return $_field("stages", new CiConfigStageConnectionCgBuilder(), selection);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigCgBuilder stages(CiConfigStageConnectionCgBuilder selection) {
        return $_field("stages", selection);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigCgBuilder stages(Consumer<CiConfigStageConnectionCgBuilder> selection, Consumer<StagesArgs> options) {
        return $_field("stages", new CiConfigStageConnectionCgBuilder(), selection, new StagesArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigCgBuilder stages(CiConfigStageConnectionCgBuilder selection, Consumer<StagesArgs> options) {
        return $_field("stages", selection, new StagesArgs(), options);
    }

    /**
     * Status of linting, can be either valid or invalid.
     */
    public CiConfigCgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of linting, can be either valid or invalid.
     */
    public CiConfigCgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linting warnings.
     */
    public CiConfigCgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Linting warnings.
     */
    public CiConfigCgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>stages</code>. The required ones are always parameters of the method.
     */
    public static class StagesArgs extends CgFieldBuilder<StagesArgs> {

        public StagesArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StagesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public StagesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StagesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public StagesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StagesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public StagesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StagesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public StagesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
