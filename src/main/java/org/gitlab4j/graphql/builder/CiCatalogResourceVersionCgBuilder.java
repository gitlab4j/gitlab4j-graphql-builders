package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiCatalogResourceVersionCgBuilder extends CgTypeBuilder<CiCatalogResourceVersionCgBuilder> {

    public CiCatalogResourceVersionCgBuilder() {
        super("CiCatalogResourceVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CiCatalogResourceVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("path");
        $_field("readme");
        $_field("readmeHtml");
        return this;
    }

    /**
     * User that created the version.
     */
    public CiCatalogResourceVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection) {
        return $_field("author", new UserCoreCgBuilder(), selection);
    }

    /**
     * User that created the version.
     */
    public CiCatalogResourceVersionCgBuilder author(UserCoreCgBuilder selection) {
        return $_field("author", selection);
    }

    /**
     * User that created the version.
     */
    public CiCatalogResourceVersionCgBuilder author(Consumer<UserCoreCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", new UserCoreCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * User that created the version.
     */
    public CiCatalogResourceVersionCgBuilder author(UserCoreCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("author", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit associated with the version.
     */
    public CiCatalogResourceVersionCgBuilder commit(Consumer<CommitCgBuilder> selection) {
        return $_field("commit", new CommitCgBuilder(), selection);
    }

    /**
     * Commit associated with the version.
     */
    public CiCatalogResourceVersionCgBuilder commit(CommitCgBuilder selection) {
        return $_field("commit", selection);
    }

    /**
     * Commit associated with the version.
     */
    public CiCatalogResourceVersionCgBuilder commit(Consumer<CommitCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", new CommitCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Commit associated with the version.
     */
    public CiCatalogResourceVersionCgBuilder commit(CommitCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("commit", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Components belonging to the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder components(Consumer<CiCatalogResourceComponentConnectionCgBuilder> selection) {
        return $_field("components", new CiCatalogResourceComponentConnectionCgBuilder(), selection);
    }

    /**
     * Components belonging to the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder components(CiCatalogResourceComponentConnectionCgBuilder selection) {
        return $_field("components", selection);
    }

    /**
     * Components belonging to the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder components(Consumer<CiCatalogResourceComponentConnectionCgBuilder> selection, Consumer<ComponentsArgs> options) {
        return $_field("components", new CiCatalogResourceComponentConnectionCgBuilder(), selection, new ComponentsArgs(), options);
    }

    /**
     * Components belonging to the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder components(CiCatalogResourceComponentConnectionCgBuilder selection, Consumer<ComponentsArgs> options) {
        return $_field("components", selection, new ComponentsArgs(), options);
    }

    /**
     * Timestamp of when the version was created.
     */
    public CiCatalogResourceVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the version was created.
     */
    public CiCatalogResourceVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the version.
     */
    public CiCatalogResourceVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the version.
     */
    public CiCatalogResourceVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name that uniquely identifies the version within the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name that uniquely identifies the version within the catalog resource.
     */
    public CiCatalogResourceVersionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Relative web path to the version.
     */
    public CiCatalogResourceVersionCgBuilder path() {
        return $_field("path");
    }

    /**
     * Relative web path to the version.
     */
    public CiCatalogResourceVersionCgBuilder path(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("path", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Readme data.
     */
    public CiCatalogResourceVersionCgBuilder readme() {
        return $_field("readme");
    }

    /**
     * Readme data.
     */
    public CiCatalogResourceVersionCgBuilder readme(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readme", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public CiCatalogResourceVersionCgBuilder readmeHtml() {
        return $_field("readmeHtml");
    }

    /**
     * GitLab Flavored Markdown rendering of `readme`
     */
    public CiCatalogResourceVersionCgBuilder readmeHtml(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("readmeHtml", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version was released. Introduced in GitLab 16.7: Status: Experiment.
     */
    public CiCatalogResourceVersionCgBuilder releasedAt() {
        return $_field("releasedAt");
    }

    /**
     * Timestamp of when the version was released. Introduced in GitLab 16.7: Status: Experiment.
     */
    public CiCatalogResourceVersionCgBuilder releasedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("releasedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Semantic version information.
     */
    public CiCatalogResourceVersionCgBuilder semver(Consumer<CiCatalogResourceSemverCgBuilder> selection) {
        return $_field("semver", new CiCatalogResourceSemverCgBuilder(), selection);
    }

    /**
     * Semantic version information.
     */
    public CiCatalogResourceVersionCgBuilder semver(CiCatalogResourceSemverCgBuilder selection) {
        return $_field("semver", selection);
    }

    /**
     * Semantic version information.
     */
    public CiCatalogResourceVersionCgBuilder semver(Consumer<CiCatalogResourceSemverCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("semver", new CiCatalogResourceSemverCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Semantic version information.
     */
    public CiCatalogResourceVersionCgBuilder semver(CiCatalogResourceSemverCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("semver", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>components</code>. The required ones are always parameters of the method.
     */
    public static class ComponentsArgs extends CgFieldBuilder<ComponentsArgs> {

        public ComponentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public ComponentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public ComponentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public ComponentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public ComponentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
