package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class CiJobTokenScopeAllowlistEntryEdgeCgBuilder extends CgTypeBuilder<CiJobTokenScopeAllowlistEntryEdgeCgBuilder> {

    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder() {
        super("CiJobTokenScopeAllowlistEntryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder node(Consumer<CiJobTokenScopeAllowlistEntryCgBuilder> selection) {
        return $_field("node", new CiJobTokenScopeAllowlistEntryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder node(CiJobTokenScopeAllowlistEntryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder node(Consumer<CiJobTokenScopeAllowlistEntryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new CiJobTokenScopeAllowlistEntryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public CiJobTokenScopeAllowlistEntryEdgeCgBuilder node(CiJobTokenScopeAllowlistEntryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
