package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Metadata for Terraform root module
 */
public class TerraformModuleMetadataRootCgBuilder extends CgTypeBuilder<TerraformModuleMetadataRootCgBuilder> {

    public TerraformModuleMetadataRootCgBuilder() {
        super("TerraformModuleMetadataRoot");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataRootCgBuilder $_addAllFields() {
        $_field("readme");
        $_field("readmeHtml");
        $_field("resources");
        return this;
    }

    /**
     * Dependencies of the module.
     */
    public TerraformModuleMetadataRootCgBuilder dependencies(Consumer<TerraformModuleMetadataDependenciesCgBuilder> selection) {
        return $_field("dependencies", new TerraformModuleMetadataDependenciesCgBuilder(), selection);
    }

    /**
     * Dependencies of the module.
     */
    public TerraformModuleMetadataRootCgBuilder dependencies(TerraformModuleMetadataDependenciesCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Dependencies of the module.
     */
    public TerraformModuleMetadataRootCgBuilder dependencies(Consumer<TerraformModuleMetadataDependenciesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", new TerraformModuleMetadataDependenciesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependencies of the module.
     */
    public TerraformModuleMetadataRootCgBuilder dependencies(TerraformModuleMetadataDependenciesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection) {
        return $_field("outputs", selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataRootCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataRootCgBuilder readme() {
        return $_field("readme");
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataRootCgBuilder readme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readme", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataRootCgBuilder readmeHtml() {
        return $_field("readmeHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataRootCgBuilder readmeHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readmeHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resources of the module.
     */
    public TerraformModuleMetadataRootCgBuilder resources() {
        return $_field("resources");
    }

    /**
     * Resources of the module.
     */
    public TerraformModuleMetadataRootCgBuilder resources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resources", new CgFieldBuilder.WithoutArgs(), options);
    }
}
