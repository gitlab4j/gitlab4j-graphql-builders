package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgArgBuilder;
import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

public class CiJobTraceCgBuilder extends CgTypeBuilder<CiJobTraceCgBuilder> {

    public CiJobTraceCgBuilder() {
        super("CiJobTrace");
    }

    /**
     * HTML summary that contains the tail lines of the trace. Returns at most 16KB of raw bytes from the trace. The returned string might start with an unexpected invalid UTF-8 code point due to truncation. Introduced in GitLab 15.11: Status: Experiment.
     */
    public CiJobTraceCgBuilder htmlSummary() {
        return $_field("htmlSummary");
    }

    /**
     * HTML summary that contains the tail lines of the trace. Returns at most 16KB of raw bytes from the trace. The returned string might start with an unexpected invalid UTF-8 code point due to truncation. Introduced in GitLab 15.11: Status: Experiment.
     */
    public CiJobTraceCgBuilder htmlSummary(Consumer<HtmlSummaryArgs> options) {
        return $_field("htmlSummary", new HtmlSummaryArgs(), options);
    }

    /**
     * Arguments of <code>htmlSummary</code>. The required ones are always parameters of the method.
     */
    public static class HtmlSummaryArgs extends CgFieldBuilder<HtmlSummaryArgs> {

        public HtmlSummaryArgs $_addAllArgs() {
            $_arg("lastLines");
            return this;
        }

        /**
         * Number of tail lines to return, up to a maximum of 100 lines.
         */
        public HtmlSummaryArgs lastLines() {
            return $_arg("lastLines");
        }

        /**
         * Number of tail lines to return, up to a maximum of 100 lines.
         */
        public HtmlSummaryArgs lastLines(Consumer<CgArgBuilder> options) {
            return $_arg("lastLines", options);
        }
    }
}
