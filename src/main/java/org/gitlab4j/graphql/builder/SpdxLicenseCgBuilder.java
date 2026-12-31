package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * SPDX license entry from the SPDX licence catalogue.
 */
public class SpdxLicenseCgBuilder extends CgTypeBuilder<SpdxLicenseCgBuilder> {

    public SpdxLicenseCgBuilder() {
        super("SpdxLicense");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SpdxLicenseCgBuilder $_addAllFields() {
        $_field("name");
        $_field("spdxIdentifier");
        $_field("url");
        return this;
    }

    /**
     * Full name of the license.
     */
    public SpdxLicenseCgBuilder name() {
        return $_field("name");
    }

    /**
     * Full name of the license.
     */
    public SpdxLicenseCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * SPDX identifier of the license.
     */
    public SpdxLicenseCgBuilder spdxIdentifier() {
        return $_field("spdxIdentifier");
    }

    /**
     * SPDX identifier of the license.
     */
    public SpdxLicenseCgBuilder spdxIdentifier(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("spdxIdentifier", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * URL to the SPDX license page.
     */
    public SpdxLicenseCgBuilder url() {
        return $_field("url");
    }

    /**
     * URL to the SPDX license page.
     */
    public SpdxLicenseCgBuilder url(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("url", new CgFieldBuilder.WithoutArgs(), options);
    }
}
