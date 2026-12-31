package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiGroupEnvironmentScopeEdgeCgBuilder extends CgTypeBuilder<CiGroupEnvironmentScopeEdgeCgBuilder> {

    public CiGroupEnvironmentScopeEdgeCgBuilder() {
        super("CiGroupEnvironmentScopeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder node(Consumer<CiGroupEnvironmentScopeCgBuilder> selection) {
        return $_field("node", new CiGroupEnvironmentScopeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder node(CiGroupEnvironmentScopeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder node(Consumer<CiGroupEnvironmentScopeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiGroupEnvironmentScopeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiGroupEnvironmentScopeEdgeCgBuilder node(CiGroupEnvironmentScopeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
