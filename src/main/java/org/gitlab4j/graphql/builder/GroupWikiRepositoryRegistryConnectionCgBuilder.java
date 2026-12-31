package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * The connection type for GroupWikiRepositoryRegistry.
 */
public class GroupWikiRepositoryRegistryConnectionCgBuilder extends CgTypeBuilder<GroupWikiRepositoryRegistryConnectionCgBuilder> {

    public GroupWikiRepositoryRegistryConnectionCgBuilder() {
        super("GroupWikiRepositoryRegistryConnection");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder $_addAllFields() {
        $_field("count");
        return this;
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder count() {
        return $_field("count");
    }

    /**
     * Returns the number of items in the connection up to a limit. If the number is greater than the limit, returns `limit + 1`.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder count(Consumer<CountArgs> options) {
        return $_field("count", new CountArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder edges(Consumer<GroupWikiRepositoryRegistryEdgeCgBuilder> selection) {
        return $_field("edges", new GroupWikiRepositoryRegistryEdgeCgBuilder(), selection);
    }

    /**
     * A list of edges.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder edges(GroupWikiRepositoryRegistryEdgeCgBuilder selection) {
        return $_field("edges", selection);
    }

    /**
     * A list of edges.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder edges(Consumer<GroupWikiRepositoryRegistryEdgeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", new GroupWikiRepositoryRegistryEdgeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of edges.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder edges(GroupWikiRepositoryRegistryEdgeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("edges", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder nodes(Consumer<GroupWikiRepositoryRegistryCgBuilder> selection) {
        return $_field("nodes", new GroupWikiRepositoryRegistryCgBuilder(), selection);
    }

    /**
     * A list of nodes.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder nodes(GroupWikiRepositoryRegistryCgBuilder selection) {
        return $_field("nodes", selection);
    }

    /**
     * A list of nodes.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder nodes(Consumer<GroupWikiRepositoryRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", new GroupWikiRepositoryRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * A list of nodes.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder nodes(GroupWikiRepositoryRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("nodes", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection) {
        return $_field("pageInfo", selection);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder pageInfo(Consumer<PageInfoCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", new PageInfoCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Information to aid in pagination.
     */
    public GroupWikiRepositoryRegistryConnectionCgBuilder pageInfo(PageInfoCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("pageInfo", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>count</code>. The required ones are always parameters of the method.
     */
    public static class CountArgs extends CgFieldBuilder<CountArgs> {

        public CountArgs $_addAllArgs() {
            $_arg("limit");
            return this;
        }

        /**
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit() {
            return $_arg("limit");
        }

        /**
         * Limit value to be applied to the count query. Default is 1000.
         */
        public CountArgs limit(Consumer<CgArgBuilder> options) {
            return $_arg("limit", options);
        }
    }
}
