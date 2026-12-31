package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class SentryErrorFrequencyCgBuilder extends CgTypeBuilder<SentryErrorFrequencyCgBuilder> {

    public SentryErrorFrequencyCgBuilder() {
        super("SentryErrorFrequency");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public SentryErrorFrequencyCgBuilder $_addAllFields() {
        $_field("count");
        $_field("time");
        return this;
    }

    /**
     * Count of errors received since the previously recorded time.
     */
    public SentryErrorFrequencyCgBuilder count() {
        return $_field("count");
    }

    /**
     * Count of errors received since the previously recorded time.
     */
    public SentryErrorFrequencyCgBuilder count(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("count", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Time the error frequency stats were recorded.
     */
    public SentryErrorFrequencyCgBuilder time() {
        return $_field("time");
    }

    /**
     * Time the error frequency stats were recorded.
     */
    public SentryErrorFrequencyCgBuilder time(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("time", new CgFieldBuilder.WithoutArgs(), options);
    }
}
