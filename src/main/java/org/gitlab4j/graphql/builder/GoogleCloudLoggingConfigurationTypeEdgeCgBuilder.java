package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class GoogleCloudLoggingConfigurationTypeEdgeCgBuilder extends CgTypeBuilder<GoogleCloudLoggingConfigurationTypeEdgeCgBuilder> {

    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder() {
        super("GoogleCloudLoggingConfigurationTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(Consumer<GoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_field("node", new GoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(GoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(Consumer<GoogleCloudLoggingConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new GoogleCloudLoggingConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public GoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(GoogleCloudLoggingConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
