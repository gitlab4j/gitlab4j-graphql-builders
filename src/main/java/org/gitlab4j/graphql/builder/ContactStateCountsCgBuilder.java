package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Represents the total number of contacts for the represented states.
 */
public class ContactStateCountsCgBuilder extends CgTypeBuilder<ContactStateCountsCgBuilder> {

    public ContactStateCountsCgBuilder() {
        super("ContactStateCounts");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public ContactStateCountsCgBuilder $_addAllFields() {
        $_field("active");
        $_field("all");
        $_field("inactive");
        return this;
    }

    /**
     * Number of contacts with state `ACTIVE`
     */
    public ContactStateCountsCgBuilder active() {
        return $_field("active");
    }

    /**
     * Number of contacts with state `ACTIVE`
     */
    public ContactStateCountsCgBuilder active(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("active", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of contacts with state `ALL`
     */
    public ContactStateCountsCgBuilder all() {
        return $_field("all");
    }

    /**
     * Number of contacts with state `ALL`
     */
    public ContactStateCountsCgBuilder all(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("all", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Number of contacts with state `INACTIVE`
     */
    public ContactStateCountsCgBuilder inactive() {
        return $_field("inactive");
    }

    /**
     * Number of contacts with state `INACTIVE`
     */
    public ContactStateCountsCgBuilder inactive(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("inactive", new CgFieldBuilder.WithoutArgs(), options);
    }
}
