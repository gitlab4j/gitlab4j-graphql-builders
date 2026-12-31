package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents Maven upstream registry details.
 */
public class MavenUpstreamDetailsCgBuilder extends CgTypeBuilder<MavenUpstreamDetailsCgBuilder> {

    public MavenUpstreamDetailsCgBuilder() {
        super("MavenUpstreamDetails");
    }

    /**
     * Allow rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder allowRules(Consumer<MavenUpstreamRuleCgBuilder> selection) {
        return $_field("allowRules", new MavenUpstreamRuleCgBuilder(), selection);
    }

    /**
     * Allow rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder allowRules(MavenUpstreamRuleCgBuilder selection) {
        return $_field("allowRules", selection);
    }

    /**
     * Allow rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder allowRules(Consumer<MavenUpstreamRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowRules", new MavenUpstreamRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Allow rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder allowRules(MavenUpstreamRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("allowRules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents cache entries for the upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheEntries(Consumer<MavenUpstreamCacheEntryConnectionCgBuilder> selection) {
        return $_field("cacheEntries", new MavenUpstreamCacheEntryConnectionCgBuilder(), selection);
    }

    /**
     * Represents cache entries for the upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheEntries(MavenUpstreamCacheEntryConnectionCgBuilder selection) {
        return $_field("cacheEntries", selection);
    }

    /**
     * Represents cache entries for the upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheEntries(Consumer<MavenUpstreamCacheEntryConnectionCgBuilder> selection, Consumer<CacheEntriesArgs> options) {
        return $_field("cacheEntries", new MavenUpstreamCacheEntryConnectionCgBuilder(), selection, new CacheEntriesArgs(), options);
    }

    /**
     * Represents cache entries for the upstream. Introduced in GitLab 18.7: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheEntries(MavenUpstreamCacheEntryConnectionCgBuilder selection, Consumer<CacheEntriesArgs> options) {
        return $_field("cacheEntries", selection, new CacheEntriesArgs(), options);
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheValidityHours() {
        return $_field("cacheValidityHours");
    }

    /**
     * Time before the cache expires for the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder cacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deny rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder denyRules(Consumer<MavenUpstreamRuleCgBuilder> selection) {
        return $_field("denyRules", new MavenUpstreamRuleCgBuilder(), selection);
    }

    /**
     * Deny rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder denyRules(MavenUpstreamRuleCgBuilder selection) {
        return $_field("denyRules", selection);
    }

    /**
     * Deny rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder denyRules(Consumer<MavenUpstreamRuleCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("denyRules", new MavenUpstreamRuleCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Deny rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder denyRules(MavenUpstreamRuleCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("denyRules", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 18.4: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder metadataCacheValidityHours() {
        return $_field("metadataCacheValidityHours");
    }

    /**
     * Time before the cache expires for Maven metadata. Introduced in GitLab 18.4: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder metadataCacheValidityHours(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("metadataCacheValidityHours", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registriesCount() {
        return $_field("registriesCount");
    }

    /**
     * Number of registries using the upstream. Introduced in GitLab 18.6: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registriesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registriesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the upstream registry for the upstream which contains the position data. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registryUpstreams(Consumer<MavenRegistryUpstreamWithRegistryCgBuilder> selection) {
        return $_field("registryUpstreams", new MavenRegistryUpstreamWithRegistryCgBuilder(), selection);
    }

    /**
     * Represents the upstream registry for the upstream which contains the position data. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registryUpstreams(MavenRegistryUpstreamWithRegistryCgBuilder selection) {
        return $_field("registryUpstreams", selection);
    }

    /**
     * Represents the upstream registry for the upstream which contains the position data. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registryUpstreams(Consumer<MavenRegistryUpstreamWithRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", new MavenRegistryUpstreamWithRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Represents the upstream registry for the upstream which contains the position data. Introduced in GitLab 18.2: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder registryUpstreams(MavenRegistryUpstreamWithRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("registryUpstreams", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Total number of rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder rulesCount() {
        return $_field("rulesCount");
    }

    /**
     * Total number of rules for the upstream. Introduced in GitLab 18.10: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder rulesCount(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("rulesCount", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username to sign in to the upstream registry. Introduced in GitLab 18.1: Status: Experiment.
     */
    public MavenUpstreamDetailsCgBuilder username(Consumer<CgFieldBuilder.WithoutArgs> options) {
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
