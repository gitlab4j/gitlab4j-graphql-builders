package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment artifact version.
 */
public class CdVersionCgBuilder extends CgTypeBuilder<CdVersionCgBuilder> {

    public CdVersionCgBuilder() {
        super("CdVersion");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdVersionCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("digest");
        $_field("id");
        $_field("name");
        $_field("reference");
        $_field("updatedAt");
        $_field("verified");
        return this;
    }

    /**
     * Artifact source the version belongs to.
     */
    public CdVersionCgBuilder artifactSource(Consumer<CdArtifactSourceCgBuilder> selection) {
        return $_field("artifactSource", new CdArtifactSourceCgBuilder(), selection);
    }

    /**
     * Artifact source the version belongs to.
     */
    public CdVersionCgBuilder artifactSource(CdArtifactSourceCgBuilder selection) {
        return $_field("artifactSource", selection);
    }

    /**
     * Artifact source the version belongs to.
     */
    public CdVersionCgBuilder artifactSource(Consumer<CdArtifactSourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactSource", new CdArtifactSourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact source the version belongs to.
     */
    public CdVersionCgBuilder artifactSource(CdArtifactSourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactSource", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version was created.
     */
    public CdVersionCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the version was created.
     */
    public CdVersionCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Digest of the version.
     */
    public CdVersionCgBuilder digest() {
        return $_field("digest");
    }

    /**
     * Digest of the version.
     */
    public CdVersionCgBuilder digest(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("digest", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Distinct environments the version has been deployed to. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionCgBuilder environments(Consumer<CdEnvironmentConnectionCgBuilder> selection) {
        return $_field("environments", new CdEnvironmentConnectionCgBuilder(), selection);
    }

    /**
     * Distinct environments the version has been deployed to. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionCgBuilder environments(CdEnvironmentConnectionCgBuilder selection) {
        return $_field("environments", selection);
    }

    /**
     * Distinct environments the version has been deployed to. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionCgBuilder environments(Consumer<CdEnvironmentConnectionCgBuilder> selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", new CdEnvironmentConnectionCgBuilder(), selection, new EnvironmentsArgs(), options);
    }

    /**
     * Distinct environments the version has been deployed to. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdVersionCgBuilder environments(CdEnvironmentConnectionCgBuilder selection, Consumer<EnvironmentsArgs> options) {
        return $_field("environments", selection, new EnvironmentsArgs(), options);
    }

    /**
     * Global ID of the version.
     */
    public CdVersionCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the version.
     */
    public CdVersionCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the version.
     */
    public CdVersionCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the version.
     */
    public CdVersionCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference of the version.
     */
    public CdVersionCgBuilder reference() {
        return $_field("reference");
    }

    /**
     * Reference of the version.
     */
    public CdVersionCgBuilder reference(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("reference", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version was last updated.
     */
    public CdVersionCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the version was last updated.
     */
    public CdVersionCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Indicates the version was observed being pushed to the artifact source, rather than entered as a free-text name.
     */
    public CdVersionCgBuilder verified() {
        return $_field("verified");
    }

    /**
     * Indicates the version was observed being pushed to the artifact source, rather than entered as a free-text name.
     */
    public CdVersionCgBuilder verified(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("verified", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Arguments of <code>environments</code>. The required ones are always parameters of the method.
     */
    public static class EnvironmentsArgs extends CgFieldBuilder<EnvironmentsArgs> {

        public EnvironmentsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public EnvironmentsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public EnvironmentsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public EnvironmentsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public EnvironmentsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
