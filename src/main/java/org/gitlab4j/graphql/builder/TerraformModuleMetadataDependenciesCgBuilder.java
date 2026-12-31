package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata dependencies
 */
public class TerraformModuleMetadataDependenciesCgBuilder extends CgTypeBuilder<TerraformModuleMetadataDependenciesCgBuilder> {

    public TerraformModuleMetadataDependenciesCgBuilder() {
        super("TerraformModuleMetadataDependencies");
    }

    /**
     * Modules of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder modules(Consumer<TerraformModuleMetadataDependencyCgBuilder> selection) {
        return $_field("modules", new TerraformModuleMetadataDependencyCgBuilder(), selection);
    }

    /**
     * Modules of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder modules(TerraformModuleMetadataDependencyCgBuilder selection) {
        return $_field("modules", selection);
    }

    /**
     * Modules of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder modules(Consumer<TerraformModuleMetadataDependencyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modules", new TerraformModuleMetadataDependencyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Modules of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder modules(TerraformModuleMetadataDependencyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("modules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Providers of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder providers(Consumer<TerraformModuleMetadataDependencyCgBuilder> selection) {
        return $_field("providers", new TerraformModuleMetadataDependencyCgBuilder(), selection);
    }

    /**
     * Providers of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder providers(TerraformModuleMetadataDependencyCgBuilder selection) {
        return $_field("providers", selection);
    }

    /**
     * Providers of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder providers(Consumer<TerraformModuleMetadataDependencyCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("providers", new TerraformModuleMetadataDependencyCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Providers of the module.
     */
    public TerraformModuleMetadataDependenciesCgBuilder providers(TerraformModuleMetadataDependencyCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("providers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
