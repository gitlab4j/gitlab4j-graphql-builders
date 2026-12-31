package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * An organization user badge.
 */
public class OrganizationUserBadgeCgBuilder extends CgTypeBuilder<OrganizationUserBadgeCgBuilder> {

    public OrganizationUserBadgeCgBuilder() {
        super("OrganizationUserBadge");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public OrganizationUserBadgeCgBuilder $_addAllFields() {
        $_field("text");
        $_field("variant");
        return this;
    }

    /**
     * Badge text.
     */
    public OrganizationUserBadgeCgBuilder text() {
        return $_field("text");
    }

    /**
     * Badge text.
     */
    public OrganizationUserBadgeCgBuilder text(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("text", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Badge variant.
     */
    public OrganizationUserBadgeCgBuilder variant() {
        return $_field("variant");
    }

    /**
     * Badge variant.
     */
    public OrganizationUserBadgeCgBuilder variant(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("variant", new CgFieldBuilder.WithoutArgs(), options);
    }
}
