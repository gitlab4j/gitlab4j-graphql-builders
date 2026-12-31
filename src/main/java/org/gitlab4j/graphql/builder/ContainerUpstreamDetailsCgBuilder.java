package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents container upstream details.
 */
public class ContainerUpstreamDetailsCgBuilder extends CgTypeBuilder<ContainerUpstreamDetailsCgBuilder> {

    public ContainerUpstreamDetailsCgBuilder() {
        super("ContainerUpstreamDetails");
    }

    /**
     * Represents cache entries for the upstream container registry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheEntries(Consumer<ContainerUpstreamCacheEntryConnectionCgBuilder> selection) {
        return $_field("cacheEntries", new ContainerUpstreamCacheEntryConnectionCgBuilder(), selection);
    }

    /**
     * Represents cache entries for the upstream container registry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheEntries(ContainerUpstreamCacheEntryConnectionCgBuilder selection) {
        return $_field("cacheEntries", selection);
    }

    /**
     * Represents cache entries for the upstream container registry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheEntries(Consumer<ContainerUpstreamCacheEntryConnectionCgBuilder> selection, Consumer<CacheEntriesArgs> options) {
        return $_field("cacheEntries", new ContainerUpstreamCacheEntryConnectionCgBuilder(), selection, new CacheEntriesArgs(), options);
    }

    /**
     * Represents cache entries for the upstream container registry. Introduced in GitLab 18.9: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheEntries(ContainerUpstreamCacheEntryConnectionCgBuilder selection, Consumer<CacheEntriesArgs> options) {
        return $_field("cacheEntries", selection, new CacheEntriesArgs(), options);
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registriesCount() {
        return $_field("registriesCount");
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the connected upstream registry for an upstream and the upstream position data. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registryUpstreams(Consumer<ContainerRegistryUpstreamWithRegistryCgBuilder> selection) {
        return $_field("registryUpstreams", new ContainerRegistryUpstreamWithRegistryCgBuilder(), selection);
    }

    /**
     * Represents the connected upstream registry for an upstream and the upstream position data. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registryUpstreams(ContainerRegistryUpstreamWithRegistryCgBuilder selection) {
        return $_field("registryUpstreams", selection);
    }

    /**
     * Represents the connected upstream registry for an upstream and the upstream position data. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registryUpstreams(Consumer<ContainerRegistryUpstreamWithRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", new ContainerRegistryUpstreamWithRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the connected upstream registry for an upstream and the upstream position data. Introduced in GitLab 18.8: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder registryUpstreams(ContainerRegistryUpstreamWithRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.7: Status: Experiment.
     */
    public ContainerUpstreamDetailsCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("username", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>cacheEntries</code>. The required ones are always parameters of the method.
     */
    public static class CacheEntriesArgs extends CgFieldBuilder<CacheEntriesArgs> {

        public CacheEntriesArgs $_addAllArgs() {
            $_arg("search");
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Search cache entries by relative path.
         */
        public CacheEntriesArgs search() {
            return $_arg("search");
        }

        /**
         * Search cache entries by relative path.
         */
        public CacheEntriesArgs search(Consumer<CgArgBuilder> options) {
            return $_arg("search", options);
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CacheEntriesArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public CacheEntriesArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CacheEntriesArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public CacheEntriesArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CacheEntriesArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public CacheEntriesArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CacheEntriesArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public CacheEntriesArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
