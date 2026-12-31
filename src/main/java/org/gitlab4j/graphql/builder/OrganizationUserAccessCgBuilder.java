package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the access level of a relationship between a User and Organization that it is related to
 */
public class OrganizationUserAccessCgBuilder extends CgTypeBuilder<OrganizationUserAccessCgBuilder> {

    public OrganizationUserAccessCgBuilder() {
        super("OrganizationUserAccess");
    }

    /**
     * Integer representation of access level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserAccessCgBuilder integerValue() {
        return $_field("integerValue");
    }

    /**
     * Integer representation of access level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserAccessCgBuilder integerValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("integerValue", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * String representation of access level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserAccessCgBuilder stringValue() {
        return $_field("stringValue");
    }

    /**
     * String representation of access level. Introduced in GitLab 16.11: Status: Experiment.
     */
    public OrganizationUserAccessCgBuilder stringValue(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("stringValue", new CgFieldBuilder.WithoutArgs(), options);
    }
}
