package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgInputBuilder;
import fr.jmini.gqlcg.query.CgInputFieldBuilder;

/**
 * The rotation user and color palette
 */
public class OncallUserInputTypeCgBuilder extends CgInputBuilder<OncallUserInputTypeCgBuilder> {

    public OncallUserInputTypeCgBuilder() {
        super("OncallUserInputType");
    }

    /**
     * Selects all the fields. A field which is selected again keeps its last selection.
     */
    public OncallUserInputTypeCgBuilder $_addAllFields() {
        $_field("username");
        $_field("colorPalette");
        $_field("colorWeight");
        return this;
    }

    /**
     * Username of the user to participate in the on-call rotation. For example, `"user_one"`.
     */
    public OncallUserInputTypeCgBuilder username() {
        return $_field("username");
    }

    /**
     * Username of the user to participate in the on-call rotation. For example, `"user_one"`.
     */
    public OncallUserInputTypeCgBuilder username(Consumer<CgInputFieldBuilder> options) {
        return $_field("username", options);
    }

    /**
     * Value of DataVisualizationColorEnum. The color from the palette to assign to the on-call user.
     */
    public OncallUserInputTypeCgBuilder colorPalette() {
        return $_field("colorPalette");
    }

    /**
     * Value of DataVisualizationColorEnum. The color from the palette to assign to the on-call user.
     */
    public OncallUserInputTypeCgBuilder colorPalette(Consumer<CgInputFieldBuilder> options) {
        return $_field("colorPalette", options);
    }

    /**
     * Color weight to assign to for the on-call user. To view on-call schedules in GitLab, do not provide a value below 500. A value between 500 and 950 ensures sufficient contrast.
     */
    public OncallUserInputTypeCgBuilder colorWeight() {
        return $_field("colorWeight");
    }

    /**
     * Color weight to assign to for the on-call user. To view on-call schedules in GitLab, do not provide a value below 500. A value between 500 and 950 ensures sufficient contrast.
     */
    public OncallUserInputTypeCgBuilder colorWeight(Consumer<CgInputFieldBuilder> options) {
        return $_field("colorWeight", options);
    }
}
