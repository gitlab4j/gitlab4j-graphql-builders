package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata output
 */
public class TerraformModuleMetadataOutputCgBuilder extends CgTypeBuilder<TerraformModuleMetadataOutputCgBuilder> {

    public TerraformModuleMetadataOutputCgBuilder() {
        super("TerraformModuleMetadataOutput");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataOutputCgBuilder $_addAllFields() {
        $_field("description");
        $_field("name");
        return this;
    }

    /**
     * Description of the output field.
     */
    public TerraformModuleMetadataOutputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the output field.
     */
    public TerraformModuleMetadataOutputCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the output field.
     */
    public TerraformModuleMetadataOutputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the output field.
     */
    public TerraformModuleMetadataOutputCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }
}
