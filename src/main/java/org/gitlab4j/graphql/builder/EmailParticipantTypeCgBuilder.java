package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class EmailParticipantTypeCgBuilder extends CgTypeBuilder<EmailParticipantTypeCgBuilder> {

    public EmailParticipantTypeCgBuilder() {
        super("EmailParticipantType");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public EmailParticipantTypeCgBuilder $_addAllFields() {
        $_field("email");
        return this;
    }

    /**
     * Email address of the email participant. For guests, the email address is obfuscated.
     */
    public EmailParticipantTypeCgBuilder email() {
        return $_field("email");
    }

    /**
     * Email address of the email participant. For guests, the email address is obfuscated.
     */
    public EmailParticipantTypeCgBuilder email(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("email", new CgFieldBuilder.WithoutArgs(), options);
    }
}
