package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the total number of organizations for the represented states.
 */
public class OrganizationStateCountsCgBuilder extends CgTypeBuilder<OrganizationStateCountsCgBuilder> {

    public OrganizationStateCountsCgBuilder() {
        super("OrganizationStateCounts");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationStateCountsCgBuilder $_addAllFields() {
        $_field("active");
        $_field("all");
        $_field("inactive");
        return this;
    }

    /**
     * Number of organizations with state `ACTIVE`
     */
    public OrganizationStateCountsCgBuilder active() {
        return $_field("active");
    }

    /**
     * Number of organizations with state `ACTIVE`
     */
    public OrganizationStateCountsCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of organizations with state `ALL`
     */
    public OrganizationStateCountsCgBuilder all() {
        return $_field("all");
    }

    /**
     * Number of organizations with state `ALL`
     */
    public OrganizationStateCountsCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of organizations with state `INACTIVE`
     */
    public OrganizationStateCountsCgBuilder inactive() {
        return $_field("inactive");
    }

    /**
     * Number of organizations with state `INACTIVE`
     */
    public OrganizationStateCountsCgBuilder inactive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inactive", new CgFieldBuilder.WithoutArgs(), options);
    }
}
