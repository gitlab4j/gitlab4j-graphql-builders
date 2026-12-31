package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents either a namespace or a reference to a deleted namespace
 */
public class NamespaceUnionCgBuilder extends CgTypeBuilder<NamespaceUnionCgBuilder> {

    public NamespaceUnionCgBuilder() {
        super("NamespaceUnion");
    }

    public NamespaceUnionCgBuilder $_onCiDeletedNamespace(Consumer<CiDeletedNamespaceCgBuilder> selection) {
        return $_on(new CiDeletedNamespaceCgBuilder(), selection);
    }

    public NamespaceUnionCgBuilder $_onCiDeletedNamespace(CiDeletedNamespaceCgBuilder selection) {
        return $_on(selection);
    }

    public NamespaceUnionCgBuilder $_onNamespace(Consumer<NamespaceCgBuilder> selection) {
        return $_on(new NamespaceCgBuilder(), selection);
    }

    public NamespaceUnionCgBuilder $_onNamespace(NamespaceCgBuilder selection) {
        return $_on(selection);
    }
}
