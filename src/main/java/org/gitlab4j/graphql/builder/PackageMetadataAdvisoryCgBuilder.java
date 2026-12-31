package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a security advisory from package metadata sources.
 */
public class PackageMetadataAdvisoryCgBuilder extends CgTypeBuilder<PackageMetadataAdvisoryCgBuilder> {

    public PackageMetadataAdvisoryCgBuilder() {
        super("PackageMetadataAdvisory");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PackageMetadataAdvisoryCgBuilder $_addAllFields() {
        $_field("advisoryXid");
        $_field("createdAt");
        $_field("cve");
        $_field("cvssV2");
        $_field("cvssV3");
        $_field("description");
        $_field("id");
        $_field("publishedDate");
        $_field("sourceXid");
        $_field("title");
        $_field("updatedAt");
        $_field("urls");
        return this;
    }

    /**
     * External ID of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder advisoryXid() {
        return $_field("advisoryXid");
    }

    /**
     * External ID of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder advisoryXid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("advisoryXid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the advisory was created.
     */
    public PackageMetadataAdvisoryCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp when the advisory was created.
     */
    public PackageMetadataAdvisoryCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CVE identifier if applicable.
     */
    public PackageMetadataAdvisoryCgBuilder cve() {
        return $_field("cve");
    }

    /**
     * CVE identifier if applicable.
     */
    public PackageMetadataAdvisoryCgBuilder cve(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cve", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CVSS v2 vector string.
     */
    public PackageMetadataAdvisoryCgBuilder cvssV2() {
        return $_field("cvssV2");
    }

    /**
     * CVSS v2 vector string.
     */
    public PackageMetadataAdvisoryCgBuilder cvssV2(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cvssV2", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * CVSS v3 vector string.
     */
    public PackageMetadataAdvisoryCgBuilder cvssV3() {
        return $_field("cvssV3");
    }

    /**
     * CVSS v3 vector string.
     */
    public PackageMetadataAdvisoryCgBuilder cvssV3(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cvssV3", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * ID of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional identifiers for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder identifiers(Consumer<PackageMetadataAdvisoryIdentifierCgBuilder> selection) {
        return $_field("identifiers", new PackageMetadataAdvisoryIdentifierCgBuilder(), selection);
    }

    /**
     * Additional identifiers for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder identifiers(PackageMetadataAdvisoryIdentifierCgBuilder selection) {
        return $_field("identifiers", selection);
    }

    /**
     * Additional identifiers for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder identifiers(Consumer<PackageMetadataAdvisoryIdentifierCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", new PackageMetadataAdvisoryIdentifierCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Additional identifiers for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder identifiers(PackageMetadataAdvisoryIdentifierCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("identifiers", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Date when the advisory was published.
     */
    public PackageMetadataAdvisoryCgBuilder publishedDate() {
        return $_field("publishedDate");
    }

    /**
     * Date when the advisory was published.
     */
    public PackageMetadataAdvisoryCgBuilder publishedDate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("publishedDate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Source of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder sourceXid() {
        return $_field("sourceXid");
    }

    /**
     * Source of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder sourceXid(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("sourceXid", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Title of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder title() {
        return $_field("title");
    }

    /**
     * Title of the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder title(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("title", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp when the advisory was last updated.
     */
    public PackageMetadataAdvisoryCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp when the advisory was last updated.
     */
    public PackageMetadataAdvisoryCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Related URLs for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder urls() {
        return $_field("urls");
    }

    /**
     * Related URLs for the advisory.
     */
    public PackageMetadataAdvisoryCgBuilder urls(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("urls", new CgFieldBuilder.WithoutArgs(), options);
    }
}
