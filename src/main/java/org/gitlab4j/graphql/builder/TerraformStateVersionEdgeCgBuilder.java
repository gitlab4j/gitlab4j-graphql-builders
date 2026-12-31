package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class TerraformStateVersionEdgeCgBuilder extends CgTypeBuilder<TerraformStateVersionEdgeCgBuilder> {

    public TerraformStateVersionEdgeCgBuilder() {
        super("TerraformStateVersionEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public TerraformStateVersionEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateVersionEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public TerraformStateVersionEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionEdgeCgBuilder node(Consumer<TerraformStateVersionCgBuilder> selection) {
        return $_field("node", new TerraformStateVersionCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionEdgeCgBuilder node(TerraformStateVersionCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionEdgeCgBuilder node(Consumer<TerraformStateVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new TerraformStateVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public TerraformStateVersionEdgeCgBuilder node(TerraformStateVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
