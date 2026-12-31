package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomerRelationsOrganizationCgBuilder extends CgTypeBuilder<CustomerRelationsOrganizationCgBuilder> {

    public CustomerRelationsOrganizationCgBuilder() {
        super("CustomerRelationsOrganization");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomerRelationsOrganizationCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("defaultRate");
        $_field("description");
        $_field("id");
        $_field("name");
        $_field("updatedAt");
        return this;
    }

    /**
     * State of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder active() {
        return $_field("active");
    }

    /**
     * State of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the organization was created.
     */
    public CustomerRelationsOrganizationCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the organization was created.
     */
    public CustomerRelationsOrganizationCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Standard billing rate for the organization.
     */
    public CustomerRelationsOrganizationCgBuilder defaultRate() {
        return $_field("defaultRate");
    }

    /**
     * Standard billing rate for the organization.
     */
    public CustomerRelationsOrganizationCgBuilder defaultRate(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("defaultRate", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of or notes for the organization.
     */
    public CustomerRelationsOrganizationCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of or notes for the organization.
     */
    public CustomerRelationsOrganizationCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Name of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder name() {
        return $_field("name");
    }

    /**
     * Name of the organization.
     */
    public CustomerRelationsOrganizationCgBuilder name(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("name", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the organization was last updated.
     */
    public CustomerRelationsOrganizationCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the organization was last updated.
     */
    public CustomerRelationsOrganizationCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
