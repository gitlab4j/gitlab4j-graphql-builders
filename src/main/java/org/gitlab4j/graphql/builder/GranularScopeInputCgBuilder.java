package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * Attributes for a granular scope of an access token.
 */
public class GranularScopeInputCgBuilder extends CgInputBuilder<GranularScopeInputCgBuilder> {

    public GranularScopeInputCgBuilder() {
        super("GranularScopeInput");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public GranularScopeInputCgBuilder $_addAllFields() {
        $_field("permissions");
        $_field("access");
        $_field("resourceIds");
        return this;
    }

    /**
     * List of permissions for the granular scope.
     */
    public GranularScopeInputCgBuilder permissions() {
        return $_field("permissions");
    }

    /**
     * List of permissions for the granular scope.
     */
    public GranularScopeInputCgBuilder permissions(Consumer<CgInputFieldBuilder> options) {
        return $_field("permissions", options);
    }

    /**
     * Access to configure for the granular scope.
     */
    public GranularScopeInputCgBuilder access() {
        return $_field("access");
    }

    /**
     * Access to configure for the granular scope.
     */
    public GranularScopeInputCgBuilder access(Consumer<CgInputFieldBuilder> options) {
        return $_field("access", options);
    }

    /**
     * IDs of groups or projects to associate with each granular scope.
     */
    public GranularScopeInputCgBuilder resourceIds() {
        return $_field("resourceIds");
    }

    /**
     * IDs of groups or projects to associate with each granular scope.
     */
    public GranularScopeInputCgBuilder resourceIds(Consumer<CgInputFieldBuilder> options) {
        return $_field("resourceIds", options);
    }
}
