package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Resource quotas of a workspace.
 */
public class ResourceQuotasCgBuilder extends CgTypeBuilder<ResourceQuotasCgBuilder> {

    public ResourceQuotasCgBuilder() {
        super("ResourceQuotas");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ResourceQuotasCgBuilder $_addAllFields() {
        $_field("cpu");
        $_field("memory");
        return this;
    }

    /**
     * Number of cpu cores.
     */
    public ResourceQuotasCgBuilder cpu() {
        return $_field("cpu");
    }

    /**
     * Number of cpu cores.
     */
    public ResourceQuotasCgBuilder cpu(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cpu", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Bytes of memory.
     */
    public ResourceQuotasCgBuilder memory() {
        return $_field("memory");
    }

    /**
     * Bytes of memory.
     */
    public ResourceQuotasCgBuilder memory(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("memory", new CgFieldBuilder.WithoutArgs(), options);
    }
}
