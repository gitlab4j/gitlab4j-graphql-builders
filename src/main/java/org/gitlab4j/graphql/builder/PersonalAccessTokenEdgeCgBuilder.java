package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An edge in a connection.
 */
public class PersonalAccessTokenEdgeCgBuilder extends CgTypeBuilder<PersonalAccessTokenEdgeCgBuilder> {

    public PersonalAccessTokenEdgeCgBuilder() {
        super("PersonalAccessTokenEdge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public PersonalAccessTokenEdgeCgBuilder $_addAllFields() {
        $_field("cursor");
        return this;
    }

    /**
     * A cursor for use in pagination.
     */
    public PersonalAccessTokenEdgeCgBuilder cursor() {
        return $_field("cursor");
    }

    /**
     * A cursor for use in pagination.
     */
    public PersonalAccessTokenEdgeCgBuilder cursor(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("cursor", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalAccessTokenEdgeCgBuilder node(Consumer<PersonalAccessTokenCgBuilder> selection) {
        return $_field("node", new PersonalAccessTokenCgBuilder(), selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalAccessTokenEdgeCgBuilder node(PersonalAccessTokenCgBuilder selection) {
        return $_field("node", selection);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalAccessTokenEdgeCgBuilder node(Consumer<PersonalAccessTokenCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", new PersonalAccessTokenCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * The item at the end of the edge.
     */
    public PersonalAccessTokenEdgeCgBuilder node(PersonalAccessTokenCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("node", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
