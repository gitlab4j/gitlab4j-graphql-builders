package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GroupWikiRepositoryRegistryEdgeCgBuilder extends CgTypeBuilder<GroupWikiRepositoryRegistryEdgeCgBuilder> {

    public GroupWikiRepositoryRegistryEdgeCgBuilder() {
        super("GroupWikiRepositoryRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder node(Consumer<GroupWikiRepositoryRegistryCgBuilder> selection) {
        return $_field("node", new GroupWikiRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder node(GroupWikiRepositoryRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder node(Consumer<GroupWikiRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GroupWikiRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GroupWikiRepositoryRegistryEdgeCgBuilder node(GroupWikiRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
