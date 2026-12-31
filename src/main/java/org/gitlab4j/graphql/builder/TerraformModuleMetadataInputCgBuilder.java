package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata input type
 */
public class TerraformModuleMetadataInputCgBuilder extends CgTypeBuilder<TerraformModuleMetadataInputCgBuilder> {

    public TerraformModuleMetadataInputCgBuilder() {
        super("TerraformModuleMetadataInput");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataInputCgBuilder $_addAllFields() {
        $_field("default");
        $_field("description");
        $_field("name");
        $_field("type");
        return this;
    }

    /**
     * Default value of the input.
     */
    public TerraformModuleMetadataInputCgBuilder default_() {
        return $_field("default");
    }

    /**
     * Default value of the input.
     */
    public TerraformModuleMetadataInputCgBuilder default_(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("default", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the input.
     */
    public TerraformModuleMetadataInputCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the input.
     */
    public TerraformModuleMetadataInputCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the input.
     */
    public TerraformModuleMetadataInputCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the input.
     */
    public TerraformModuleMetadataInputCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of the input.
     */
    public TerraformModuleMetadataInputCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of the input.
     */
    public TerraformModuleMetadataInputCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }
}
