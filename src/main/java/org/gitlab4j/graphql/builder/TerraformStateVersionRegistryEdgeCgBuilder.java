package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TerraformStateVersionRegistryEdgeCgBuilder extends CgTypeBuilder<TerraformStateVersionRegistryEdgeCgBuilder> {

    public TerraformStateVersionRegistryEdgeCgBuilder() {
        super("TerraformStateVersionRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder node(Consumer<TerraformStateVersionRegistryCgBuilder> selection) {
        return $_field("node", new TerraformStateVersionRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder node(TerraformStateVersionRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder node(Consumer<TerraformStateVersionRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TerraformStateVersionRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionRegistryEdgeCgBuilder node(TerraformStateVersionRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
