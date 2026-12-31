package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents an identifier for a package metadata advisory.
 */
public class PackageMetadataAdvisoryIdentifierCgBuilder extends CgTypeBuilder<PackageMetadataAdvisoryIdentifierCgBuilder> {

    public PackageMetadataAdvisoryIdentifierCgBuilder() {
        super("PackageMetadataAdvisoryIdentifier");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder $_addAllFields() {
        $_field("name");
        $_field("type");
        $_field("url");
        $_field("value");
        return this;
    }

    /**
     * Human-readable name of the identifier.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder name() {
        return $_field("name");
    }

    /**
     * Human-readable name of the identifier.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Type of identifier (for example, CVE, CWE, OSVDB, USN).
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder type() {
        return $_field("type");
    }

    /**
     * Type of identifier (for example, CVE, CWE, OSVDB, USN).
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder type(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("type", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL of the identifier's documentation.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL of the identifier's documentation.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Value of the identifier, for matching purposes.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder value() {
        return $_field("value");
    }

    /**
     * Value of the identifier, for matching purposes.
     */
    public PackageMetadataAdvisoryIdentifierCgBuilder value(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("value", new CgFieldBuilder.WithoutArgs(), options);
    }
}
