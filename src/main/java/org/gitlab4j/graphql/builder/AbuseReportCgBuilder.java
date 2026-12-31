package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An abuse report
 */
public class AbuseReportCgBuilder extends CgTypeBuilder<AbuseReportCgBuilder> {

    public AbuseReportCgBuilder() {
        super("AbuseReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AbuseReportCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * Global ID of the abuse report.
     */
    public AbuseReportCgBuilder id() {
        return $_field("id");
    }

    /**
     * Global ID of the abuse report.
     */
    public AbuseReportCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }
}
