package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment artifact source.
 */
public class CdArtifactSourceCgBuilder extends CgTypeBuilder<CdArtifactSourceCgBuilder> {

    public CdArtifactSourceCgBuilder() {
        super("CdArtifactSource");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdArtifactSourceCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("name");
        $_field("sourceConfig");
        $_field("sourceRef");
        $_field("updatedAt");
        return this;
    }

    /**
     * Timestamp of when the artifact source was created.
     */
    public CdArtifactSourceCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the artifact source was created.
     */
    public CdArtifactSourceCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the artifact source.
     */
    public CdArtifactSourceCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the artifact source.
     */
    public CdArtifactSourceCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the artifact source.
     */
    public CdArtifactSourceCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the artifact source.
     */
    public CdArtifactSourceCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the artifact source belongs to.
     */
    public CdArtifactSourceCgBuilder service(Consumer<CdServiceCgBuilder> selection) {
        return $_field("service", new CdServiceCgBuilder(), selection);
    }

    /**
     * Service the artifact source belongs to.
     */
    public CdArtifactSourceCgBuilder service(CdServiceCgBuilder selection) {
        return $_field("service", selection);
    }

    /**
     * Service the artifact source belongs to.
     */
    public CdArtifactSourceCgBuilder service(Consumer<CdServiceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", new CdServiceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the artifact source belongs to.
     */
    public CdArtifactSourceCgBuilder service(CdServiceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Configuration of the artifact source, defined by the consuming driver.
     */
    public CdArtifactSourceCgBuilder sourceConfig() {
        return $_field("sourceConfig");
    }

    /**
     * Configuration of the artifact source, defined by the consuming driver.
     */
    public CdArtifactSourceCgBuilder sourceConfig(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceConfig", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Reference of the artifact source.
     */
    public CdArtifactSourceCgBuilder sourceRef() {
        return $_field("sourceRef");
    }

    /**
     * Reference of the artifact source.
     */
    public CdArtifactSourceCgBuilder sourceRef(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceRef", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the artifact source was last updated.
     */
    public CdArtifactSourceCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the artifact source was last updated.
     */
    public CdArtifactSourceCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Versions of the artifact source. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdArtifactSourceCgBuilder versions(Consumer<CdVersionConnectionCgBuilder> selection) {
        return $_field("versions", new CdVersionConnectionCgBuilder(), selection);
    }

    /**
     * Versions of the artifact source. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdArtifactSourceCgBuilder versions(CdVersionConnectionCgBuilder selection) {
        return $_field("versions", selection);
    }

    /**
     * Versions of the artifact source. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdArtifactSourceCgBuilder versions(Consumer<CdVersionConnectionCgBuilder> selection, Consumer<VersionsArgs> options) {
        return $_field("versions", new CdVersionConnectionCgBuilder(), selection, new VersionsArgs(), options);
    }

    /**
     * Versions of the artifact source. Introduced in GitLab 19.2: Status: Experiment.
     */
    public CdArtifactSourceCgBuilder versions(CdVersionConnectionCgBuilder selection, Consumer<VersionsArgs> options) {
        return $_field("versions", selection, new VersionsArgs(), options);
    }

    /**
     * Arguments of <code>versions</code>. The required ones are always parameters of the method.
     */
    public static class VersionsArgs extends CgFieldBuilder<VersionsArgs> {

        public VersionsArgs $_addAllArgs() {
            $_arg("after");
            $_arg("before");
            $_arg("first");
            $_arg("last");
            return this;
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after() {
            return $_arg("after");
        }

        /**
         * Returns the elements in the list that come after the specified cursor.
         */
        public VersionsArgs after(Consumer<CgArgBuilder> options) {
            return $_arg("after", options);
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before() {
            return $_arg("before");
        }

        /**
         * Returns the elements in the list that come before the specified cursor.
         */
        public VersionsArgs before(Consumer<CgArgBuilder> options) {
            return $_arg("before", options);
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first() {
            return $_arg("first");
        }

        /**
         * Returns the first _n_ elements from the list.
         */
        public VersionsArgs first(Consumer<CgArgBuilder> options) {
            return $_arg("first", options);
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last() {
            return $_arg("last");
        }

        /**
         * Returns the last _n_ elements from the list.
         */
        public VersionsArgs last(Consumer<CgArgBuilder> options) {
            return $_arg("last", options);
        }
    }
}
