package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Terraform module metadata dependency
 */
public class TerraformModuleMetadataDependencyCgBuilder extends CgTypeBuilder<TerraformModuleMetadataDependencyCgBuilder> {

    public TerraformModuleMetadataDependencyCgBuilder() {
        super("TerraformModuleMetadataDependency");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformModuleMetadataDependencyCgBuilder $_addAllFields() {
        $_field("name");
        $_field("source");
        $_field("version");
        return this;
    }

    /**
     * Name of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder source() {
        return $_field("source");
    }

    /**
     * Source of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder source(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("source", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder version() {
        return $_field("version");
    }

    /**
     * Version of the dependency.
     */
    public TerraformModuleMetadataDependencyCgBuilder version(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CgFieldBuilder.WithoutArgs(), options);
    }
}
