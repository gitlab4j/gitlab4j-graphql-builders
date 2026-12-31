package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents a CVE's Enrichment (EPSS score).
 */
public class CveEnrichmentTypeCgBuilder extends CgTypeBuilder<CveEnrichmentTypeCgBuilder> {

    public CveEnrichmentTypeCgBuilder() {
        super("CveEnrichmentType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CveEnrichmentTypeCgBuilder $_addAllFields() {
        $_field("cve");
        $_field("epssScore");
        $_field("isKnownExploit");
        return this;
    }

    /**
     * CVE identifier of relevant vulnerability.
     */
    public CveEnrichmentTypeCgBuilder cve() {
        return $_field("cve");
    }

    /**
     * CVE identifier of relevant vulnerability.
     */
    public CveEnrichmentTypeCgBuilder cve(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cve", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * EPSS score for the CVE.
     */
    public CveEnrichmentTypeCgBuilder epssScore() {
        return $_field("epssScore");
    }

    /**
     * EPSS score for the CVE.
     */
    public CveEnrichmentTypeCgBuilder epssScore(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("epssScore", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Whether the CVE appears in the CISA KEV catalog.
     */
    public CveEnrichmentTypeCgBuilder isKnownExploit() {
        return $_field("isKnownExploit");
    }

    /**
     * Whether the CVE appears in the CISA KEV catalog.
     */
    public CveEnrichmentTypeCgBuilder isKnownExploit(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("isKnownExploit", new CgFieldBuilder.WithoutArgs(), options);
    }
}
