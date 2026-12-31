package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata example
 */
public class TerraformModuleMetadataExampleCgBuilder extends CgTypeBuilder<TerraformModuleMetadataExampleCgBuilder> {

    public TerraformModuleMetadataExampleCgBuilder() {
        super("TerraformModuleMetadataExample");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataExampleCgBuilder $_addAllFields() {
        $_field("name");
        $_field("readme");
        $_field("readmeHtml");
        return this;
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the example.
     */
    public TerraformModuleMetadataExampleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the example.
     */
    public TerraformModuleMetadataExampleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection) {
        return $_field("outputs", selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataExampleCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataExampleCgBuilder readme() {
        return $_field("readme");
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataExampleCgBuilder readme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readme", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataExampleCgBuilder readmeHtml() {
        return $_field("readmeHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataExampleCgBuilder readmeHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readmeHtml", new CgFieldBuilder.WithoutArgs(), options);
    }
}
