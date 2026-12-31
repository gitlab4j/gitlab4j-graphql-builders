package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class AiXrayReportCgBuilder extends CgTypeBuilder<AiXrayReportCgBuilder> {

    public AiXrayReportCgBuilder() {
        super("AiXrayReport");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public AiXrayReportCgBuilder $_addAllFields() {
        $_field("language");
        return this;
    }

    /**
     * Language of the x-ray report.
     */
    public AiXrayReportCgBuilder language() {
        return $_field("language");
    }

    /**
     * Language of the x-ray report.
     */
    public AiXrayReportCgBuilder language(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("language", new CgFieldBuilder.WithoutArgs(), options);
    }
}
