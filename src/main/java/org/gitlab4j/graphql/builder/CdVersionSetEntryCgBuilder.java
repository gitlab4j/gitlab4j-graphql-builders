package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Continuous deployment version set entry.
 */
public class CdVersionSetEntryCgBuilder extends CgTypeBuilder<CdVersionSetEntryCgBuilder> {

    public CdVersionSetEntryCgBuilder() {
        super("CdVersionSetEntry");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CdVersionSetEntryCgBuilder $_addAllFields() {
        $_field("createdAt");
        $_field("id");
        $_field("updatedAt");
        return this;
    }

    /**
     * Artifact source the entry references.
     */
    public CdVersionSetEntryCgBuilder artifactSource(Consumer<CdArtifactSourceCgBuilder> selection) {
        return $_field("artifactSource", new CdArtifactSourceCgBuilder(), selection);
    }

    /**
     * Artifact source the entry references.
     */
    public CdVersionSetEntryCgBuilder artifactSource(CdArtifactSourceCgBuilder selection) {
        return $_field("artifactSource", selection);
    }

    /**
     * Artifact source the entry references.
     */
    public CdVersionSetEntryCgBuilder artifactSource(Consumer<CdArtifactSourceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactSource", new CdArtifactSourceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Artifact source the entry references.
     */
    public CdVersionSetEntryCgBuilder artifactSource(CdArtifactSourceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("artifactSource", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version set entry was created.
     */
    public CdVersionSetEntryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp of when the version set entry was created.
     */
    public CdVersionSetEntryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Global ID of the version set entry.
     */
    public CdVersionSetEntryCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the version set entry.
     */
    public CdVersionSetEntryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the entry references.
     */
    public CdVersionSetEntryCgBuilder service(Consumer<CdServiceCgBuilder> selection) {
        return $_field("service", new CdServiceCgBuilder(), selection);
    }

    /**
     * Service the entry references.
     */
    public CdVersionSetEntryCgBuilder service(CdServiceCgBuilder selection) {
        return $_field("service", selection);
    }

    /**
     * Service the entry references.
     */
    public CdVersionSetEntryCgBuilder service(Consumer<CdServiceCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", new CdServiceCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Service the entry references.
     */
    public CdVersionSetEntryCgBuilder service(CdServiceCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("service", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp of when the version set entry was last updated.
     */
    public CdVersionSetEntryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp of when the version set entry was last updated.
     */
    public CdVersionSetEntryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version the entry references.
     */
    public CdVersionSetEntryCgBuilder version(Consumer<CdVersionCgBuilder> selection) {
        return $_field("version", new CdVersionCgBuilder(), selection);
    }

    /**
     * Version the entry references.
     */
    public CdVersionSetEntryCgBuilder version(CdVersionCgBuilder selection) {
        return $_field("version", selection);
    }

    /**
     * Version the entry references.
     */
    public CdVersionSetEntryCgBuilder version(Consumer<CdVersionCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", new CdVersionCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version the entry references.
     */
    public CdVersionSetEntryCgBuilder version(CdVersionCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("version", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version set the entry belongs to.
     */
    public CdVersionSetEntryCgBuilder versionSet(Consumer<CdVersionSetCgBuilder> selection) {
        return $_field("versionSet", new CdVersionSetCgBuilder(), selection);
    }

    /**
     * Version set the entry belongs to.
     */
    public CdVersionSetEntryCgBuilder versionSet(CdVersionSetCgBuilder selection) {
        return $_field("versionSet", selection);
    }

    /**
     * Version set the entry belongs to.
     */
    public CdVersionSetEntryCgBuilder versionSet(Consumer<CdVersionSetCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionSet", new CdVersionSetCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Version set the entry belongs to.
     */
    public CdVersionSetEntryCgBuilder versionSet(CdVersionSetCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("versionSet", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
