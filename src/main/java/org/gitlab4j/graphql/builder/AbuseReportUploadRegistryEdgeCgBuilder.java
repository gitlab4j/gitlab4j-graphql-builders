package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class AbuseReportUploadRegistryEdgeCgBuilder extends CgTypeBuilder<AbuseReportUploadRegistryEdgeCgBuilder> {

    public AbuseReportUploadRegistryEdgeCgBuilder() {
        super("AbuseReportUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder node(Consumer<AbuseReportUploadRegistryCgBuilder> selection) {
        return $_field("node", new AbuseReportUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder node(AbuseReportUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder node(Consumer<AbuseReportUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new AbuseReportUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public AbuseReportUploadRegistryEdgeCgBuilder node(AbuseReportUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
