package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class TerraformModuleMetadataSharedFieldsCgBuilder extends CgTypeBuilder<TerraformModuleMetadataSharedFieldsCgBuilder> {

    public TerraformModuleMetadataSharedFieldsCgBuilder() {
        super("TerraformModuleMetadataSharedFields");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder $_addAllFields() {
        $_field("readme");
        $_field("readmeHtml");
        return this;
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection) {
        return $_field("inputs", selection);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder inputs(Consumer<TerraformModuleMetadataInputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", new TerraformModuleMetadataInputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Inputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder inputs(TerraformModuleMetadataInputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection) {
        return $_field("outputs", selection);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder outputs(Consumer<TerraformModuleMetadataOutputCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", new TerraformModuleMetadataOutputCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Outputs of the module.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder outputs(TerraformModuleMetadataOutputCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("outputs", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder readme() {
        return $_field("readme");
    }

    /**
     * Readme data.
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder readme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readme", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder readmeHtml() {
        return $_field("readmeHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public TerraformModuleMetadataSharedFieldsCgBuilder readmeHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readmeHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataExample(Consumer<TerraformModuleMetadataExampleCgBuilder> selection) {
        return $_on(new TerraformModuleMetadataExampleCgBuilder(), selection);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataExample(TerraformModuleMetadataExampleCgBuilder selection) {
        return $_on(selection);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataRoot(Consumer<TerraformModuleMetadataRootCgBuilder> selection) {
        return $_on(new TerraformModuleMetadataRootCgBuilder(), selection);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataRoot(TerraformModuleMetadataRootCgBuilder selection) {
        return $_on(selection);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataSubmodule(Consumer<TerraformModuleMetadataSubmoduleCgBuilder> selection) {
        return $_on(new TerraformModuleMetadataSubmoduleCgBuilder(), selection);
    }

    public TerraformModuleMetadataSharedFieldsCgBuilder $_onTerraformModuleMetadataSubmodule(TerraformModuleMetadataSubmoduleCgBuilder selection) {
        return $_on(selection);
    }
}
