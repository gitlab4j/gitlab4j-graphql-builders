package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PersonalSnippetUploadRegistryEdgeCgBuilder extends CgTypeBuilder<PersonalSnippetUploadRegistryEdgeCgBuilder> {

    public PersonalSnippetUploadRegistryEdgeCgBuilder() {
        super("PersonalSnippetUploadRegistryEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder node(Consumer<PersonalSnippetUploadRegistryCgBuilder> selection) {
        return $_field("node", new PersonalSnippetUploadRegistryCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder node(PersonalSnippetUploadRegistryCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder node(Consumer<PersonalSnippetUploadRegistryCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PersonalSnippetUploadRegistryCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalSnippetUploadRegistryEdgeCgBuilder node(PersonalSnippetUploadRegistryCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
