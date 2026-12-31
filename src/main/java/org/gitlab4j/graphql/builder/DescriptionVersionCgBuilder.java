package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class DescriptionVersionCgBuilder extends CgTypeBuilder<DescriptionVersionCgBuilder> {

    public DescriptionVersionCgBuilder() {
        super("DescriptionVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public DescriptionVersionCgBuilder $_addAllFields() {
        $_field("description");
        $_field("diff");
        $_field("id");
        return this;
    }

    /**
     * Whether current user can delete description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder canDelete() {
        return $_field("canDelete");
    }

    /**
     * Whether current user can delete description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder canDelete(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("canDelete", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Web path to delete description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder deletePath() {
        return $_field("deletePath");
    }

    /**
     * Web path to delete description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder deletePath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deletePath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether description version associated to the note metadata is deleted. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder deleted() {
        return $_field("deleted");
    }

    /**
     * Whether description version associated to the note metadata is deleted. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder deleted(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("deleted", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Content of the given description version.
     */
    public DescriptionVersionCgBuilder description() {
        return $_field("description");
    }

    /**
     * Content of the given description version.
     */
    public DescriptionVersionCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description diff between versions.
     */
    public DescriptionVersionCgBuilder diff() {
        return $_field("diff");
    }

    /**
     * Description diff between versions.
     */
    public DescriptionVersionCgBuilder diff(Consumer<DiffArgs> options) {
        return $_field("diff", new DiffArgs(), options);
    }

    /**
     * Web path to description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder diffPath() {
        return $_field("diffPath");
    }

    /**
     * Web path to description version associated to the note metadata. Deprecated in GitLab 15.7: For backwards compatibility with REST API version and to be removed in a next iteration.
     *
     * @deprecated For backwards compatibility with REST API version and to be removed in a next iteration. Deprecated in GitLab 15.7.
     */
    @Deprecated
    public DescriptionVersionCgBuilder diffPath(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("diffPath", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the description version.
     */
    public DescriptionVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the description version.
     */
    public DescriptionVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>diff</code>. The required ones are always parameters of the method.
     */
    public static class DiffArgs extends CgFieldBuilder<DiffArgs> {

        public DiffArgs $_addAllArgs() {
            $_arg("versionId");
            return this;
        }

        /**
         * ID of a previous version to compare. If not specified first previous version is used.
         */
        public DiffArgs versionId() {
            return $_arg("versionId");
        }

        /**
         * ID of a previous version to compare. If not specified first previous version is used.
         */
        public DiffArgs versionId(Consumer<CgArgBuilder> options) {
            return $_arg("versionId", options);
        }
    }
}
