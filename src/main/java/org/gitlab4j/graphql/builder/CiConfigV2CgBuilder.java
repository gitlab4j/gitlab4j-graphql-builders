package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiConfigV2CgBuilder extends CgTypeBuilder<CiConfigV2CgBuilder> {

    public CiConfigV2CgBuilder() {
        super("CiConfigV2");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiConfigV2CgBuilder $_addAllFields() {
        $_field("errors");
        $_field("mergedYaml");
        $_field("status");
        $_field("warnings");
        return this;
    }

    /**
     * Linting errors.
     */
    public CiConfigV2CgBuilder errors() {
        return $_field("errors");
    }

    /**
     * Linting errors.
     */
    public CiConfigV2CgBuilder errors(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("errors", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of included files.
     */
    public CiConfigV2CgBuilder includes(Consumer<CiConfigIncludeCgBuilder> selection) {
        return $_field("includes", new CiConfigIncludeCgBuilder(), selection);
    }

    /**
     * List of included files.
     */
    public CiConfigV2CgBuilder includes(CiConfigIncludeCgBuilder selection) {
        return $_field("includes", selection);
    }

    /**
     * List of included files.
     */
    public CiConfigV2CgBuilder includes(Consumer<CiConfigIncludeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includes", new CiConfigIncludeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * List of included files.
     */
    public CiConfigV2CgBuilder includes(CiConfigIncludeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("includes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Merged CI configuration YAML.
     */
    public CiConfigV2CgBuilder mergedYaml() {
        return $_field("mergedYaml");
    }

    /**
     * Merged CI configuration YAML.
     */
    public CiConfigV2CgBuilder mergedYaml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("mergedYaml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigV2CgBuilder stages(Consumer<CiConfigStageV2CgBuilder> selection) {
        return $_field("stages", new CiConfigStageV2CgBuilder(), selection);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigV2CgBuilder stages(CiConfigStageV2CgBuilder selection) {
        return $_field("stages", selection);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigV2CgBuilder stages(Consumer<CiConfigStageV2CgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stages", new CiConfigStageV2CgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Stages of the pipeline.
     */
    public CiConfigV2CgBuilder stages(CiConfigStageV2CgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stages", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Status of linting, can be either valid or invalid.
     */
    public CiConfigV2CgBuilder status() {
        return $_field("status");
    }

    /**
     * Status of linting, can be either valid or invalid.
     */
    public CiConfigV2CgBuilder status(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("status", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Linting warnings.
     */
    public CiConfigV2CgBuilder warnings() {
        return $_field("warnings");
    }

    /**
     * Linting warnings.
     */
    public CiConfigV2CgBuilder warnings(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("warnings", new CgFieldBuilder.WithoutArgs(), options);
    }
}
