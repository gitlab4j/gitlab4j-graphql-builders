package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents vulnerability metrics by identifier with filtering
 */
public class VulnerabilitiesByIdentifierCgBuilder extends CgTypeBuilder<VulnerabilitiesByIdentifierCgBuilder> {

    public VulnerabilitiesByIdentifierCgBuilder() {
        super("VulnerabilitiesByIdentifier");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public VulnerabilitiesByIdentifierCgBuilder $_addAllFields() {
        $_field("count");
        $_field("name");
        $_field("url");
        return this;
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByIdentifierCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByIdentifierCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection) {
        return $_field("bySeverity", selection);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByIdentifierCgBuilder bySeverity(Consumer<VulnerabilitySeverityCountCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", new VulnerabilitySeverityCountCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Vulnerability counts grouped by severity level.
     */
    public VulnerabilitiesByIdentifierCgBuilder bySeverity(VulnerabilitySeverityCountCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("bySeverity", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of vulnerabilities for the identifier.
     */
    public VulnerabilitiesByIdentifierCgBuilder count() {
        return $_field("count");
    }

    /**
     * Number of vulnerabilities for the identifier.
     */
    public VulnerabilitiesByIdentifierCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Identifier name.
     */
    public VulnerabilitiesByIdentifierCgBuilder name() {
        return $_field("name");
    }

    /**
     * Identifier name.
     */
    public VulnerabilitiesByIdentifierCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the identifier on the MITRE website.
     */
    public VulnerabilitiesByIdentifierCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL to the identifier on the MITRE website.
     */
    public VulnerabilitiesByIdentifierCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
