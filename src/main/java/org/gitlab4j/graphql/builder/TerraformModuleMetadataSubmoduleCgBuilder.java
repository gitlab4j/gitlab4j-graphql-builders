package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata submodule
 */
public class TerraformModuleMetadataSubmoduleCgBuilder extends CgTypeBuilder<TerraformModuleMetadataSubmoduleCgBuilder> {

    public TerraformModuleMetadataSubmoduleCgBuilder() {
        super("TerraformModuleMetadataSubmodule");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder $_addAllFields() {
        $_field("name");
        $_field("readme");
        $_field("readmeHtml");
        $_field("resources");
        return this;
    }

    /**
     * Dependencies of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder dependencies(Consumer<TerraformModuleMetadataDependenciesCgBuilder> selection) {
        return $_field("dependencies", new TerraformModuleMetadataDependenciesCgBuilder(), selection);
    }

    /**
     * Dependencies of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder dependencies(TerraformModuleMetadataDependenciesCgBuilder selection) {
        return $_field("dependencies", selection);
    }

    /**
     * Dependencies of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder dependencies(Consumer<TerraformModuleMetadataDependenciesCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", new TerraformModuleMetadataDependenciesCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Dependencies of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder dependencies(TerraformModuleMetadataDependenciesCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("dependencies", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection) {
        return $_field("outputs", selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder readme() {
        return $_field("readme");
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder readme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readme", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataSubmoduleCgBuilder readmeHtml() {
        return $_field("readmeHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataSubmoduleCgBuilder readmeHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readmeHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Resources of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder resources() {
        return $_field("resources");
    }

    /**
     * Resources of the submodule.
     */
    public TerraformModuleMetadataSubmoduleCgBuilder resources(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("resources", new CgFieldBuilder.WithoutArgs(), options);
    }
}
