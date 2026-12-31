package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata fields type
 */
public class TerraformModuleMetadataFieldsCgBuilder extends CgTypeBuilder<TerraformModuleMetadataFieldsCgBuilder> {

    public TerraformModuleMetadataFieldsCgBuilder() {
        super("TerraformModuleMetadataFields");
    }

    /**
     * Examples of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder examples(Consumer<TerraformModuleMetadataExampleCgBuilder> selection) {
        return $_field("examples", new TerraformModuleMetadataExampleCgBuilder(), selection);
    }

    /**
     * Examples of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder examples(TerraformModuleMetadataExampleCgBuilder selection) {
        return $_field("examples", selection);
    }

    /**
     * Examples of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder examples(Consumer<TerraformModuleMetadataExampleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("examples", new TerraformModuleMetadataExampleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Examples of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder examples(TerraformModuleMetadataExampleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("examples", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Root module.
     */
    public TerraformModuleMetadataFieldsCgBuilder root(Consumer<TerraformModuleMetadataRootCgBuilder> selection) {
        return $_field("root", new TerraformModuleMetadataRootCgBuilder(), selection);
    }

    /**
     * Root module.
     */
    public TerraformModuleMetadataFieldsCgBuilder root(TerraformModuleMetadataRootCgBuilder selection) {
        return $_field("root", selection);
    }

    /**
     * Root module.
     */
    public TerraformModuleMetadataFieldsCgBuilder root(Consumer<TerraformModuleMetadataRootCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("root", new TerraformModuleMetadataRootCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Root module.
     */
    public TerraformModuleMetadataFieldsCgBuilder root(TerraformModuleMetadataRootCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("root", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Submodules of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder submodules(Consumer<TerraformModuleMetadataSubmoduleCgBuilder> selection) {
        return $_field("submodules", new TerraformModuleMetadataSubmoduleCgBuilder(), selection);
    }

    /**
     * Submodules of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder submodules(TerraformModuleMetadataSubmoduleCgBuilder selection) {
        return $_field("submodules", selection);
    }

    /**
     * Submodules of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder submodules(Consumer<TerraformModuleMetadataSubmoduleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("submodules", new TerraformModuleMetadataSubmoduleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Submodules of the module.
     */
    public TerraformModuleMetadataFieldsCgBuilder submodules(TerraformModuleMetadataSubmoduleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("submodules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
