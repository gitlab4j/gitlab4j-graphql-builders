package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder extends CgTypeBuilder<InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder> {

    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder() {
        super("InstanceGoogleCloudLoggingConfigurationTypeEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(Consumer<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> selection) {
        return $_field("node", new InstanceGoogleCloudLoggingConfigurationTypeCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(InstanceGoogleCloudLoggingConfigurationTypeCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(Consumer<InstanceGoogleCloudLoggingConfigurationTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new InstanceGoogleCloudLoggingConfigurationTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public InstanceGoogleCloudLoggingConfigurationTypeEdgeCgBuilder node(InstanceGoogleCloudLoggingConfigurationTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
