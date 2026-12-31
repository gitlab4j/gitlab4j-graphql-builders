package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CustomerRelationsContactCgBuilder extends CgTypeBuilder<CustomerRelationsContactCgBuilder> {

    public CustomerRelationsContactCgBuilder() {
        super("CustomerRelationsContact");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CustomerRelationsContactCgBuilder $_addAllFields() {
        $_field("active");
        $_field("createdAt");
        $_field("description");
        $_field("email");
        $_field("firstName");
        $_field("id");
        $_field("lastName");
        $_field("phone");
        $_field("updatedAt");
        return this;
    }

    /**
     * State of the contact.
     */
    public CustomerRelationsContactCgBuilder active() {
        return $_field("active");
    }

    /**
     * State of the contact.
     */
    public CustomerRelationsContactCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the contact was created.
     */
    public CustomerRelationsContactCgBuilder createdAt() {
        return $_field("createdAt");
    }

    /**
     * Timestamp the contact was created.
     */
    public CustomerRelationsContactCgBuilder createdAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("createdAt", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Description of or notes for the contact.
     */
    public CustomerRelationsContactCgBuilder description() {
        return $_field("description");
    }

    /**
     * Description of or notes for the contact.
     */
    public CustomerRelationsContactCgBuilder description(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("description", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Email address of the contact.
     */
    public CustomerRelationsContactCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email address of the contact.
     */
    public CustomerRelationsContactCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * First name of the contact.
     */
    public CustomerRelationsContactCgBuilder firstName() {
        return $_field("firstName");
    }

    /**
     * First name of the contact.
     */
    public CustomerRelationsContactCgBuilder firstName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("firstName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Internal ID of the contact.
     */
    public CustomerRelationsContactCgBuilder id() {
        return $_field("id");
    }

    /**
     * Internal ID of the contact.
     */
    public CustomerRelationsContactCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Last name of the contact.
     */
    public CustomerRelationsContactCgBuilder lastName() {
        return $_field("lastName");
    }

    /**
     * Last name of the contact.
     */
    public CustomerRelationsContactCgBuilder lastName(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("lastName", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization of the contact.
     */
    public CustomerRelationsContactCgBuilder organization(Consumer<CustomerRelationsOrganizationCgBuilder> selection) {
        return $_field("organization", new CustomerRelationsOrganizationCgBuilder(), selection);
    }

    /**
     * Organization of the contact.
     */
    public CustomerRelationsContactCgBuilder organization(CustomerRelationsOrganizationCgBuilder selection) {
        return $_field("organization", selection);
    }

    /**
     * Organization of the contact.
     */
    public CustomerRelationsContactCgBuilder organization(Consumer<CustomerRelationsOrganizationCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", new CustomerRelationsOrganizationCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Organization of the contact.
     */
    public CustomerRelationsContactCgBuilder organization(CustomerRelationsOrganizationCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("organization", selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Phone number of the contact.
     */
    public CustomerRelationsContactCgBuilder phone() {
        return $_field("phone");
    }

    /**
     * Phone number of the contact.
     */
    public CustomerRelationsContactCgBuilder phone(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("phone", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Timestamp the contact was last updated.
     */
    public CustomerRelationsContactCgBuilder updatedAt() {
        return $_field("updatedAt");
    }

    /**
     * Timestamp the contact was last updated.
     */
    public CustomerRelationsContactCgBuilder updatedAt(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("updatedAt", new CgFieldBuilder.WithoutArgs(), options);
    }
}
