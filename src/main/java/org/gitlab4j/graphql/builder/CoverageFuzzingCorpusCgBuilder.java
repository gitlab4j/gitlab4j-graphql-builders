package org.gitlab4j.graphql.builder;

import java.util.function.Consumer;

import fr.jmini.gqlcg.query.CgFieldBuilder;
import fr.jmini.gqlcg.query.CgTypeBuilder;

/**
 * Corpus for a coverage fuzzing job.
 */
public class CoverageFuzzingCorpusCgBuilder extends CgTypeBuilder<CoverageFuzzingCorpusCgBuilder> {

    public CoverageFuzzingCorpusCgBuilder() {
        super("CoverageFuzzingCorpus");
    }

    /**
     * Selects all the scalars and enums, except the deprecated ones. The other fields need their own selection.
     */
    public CoverageFuzzingCorpusCgBuilder $_addAllFields() {
        $_field("id");
        return this;
    }

    /**
     * ID of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder id() {
        return $_field("id");
    }

    /**
     * ID of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder id(Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("id", new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder package_(Consumer<PackageDetailsTypeCgBuilder> selection) {
        return $_field("package", new PackageDetailsTypeCgBuilder(), selection);
    }

    /**
     * Package of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder package_(PackageDetailsTypeCgBuilder selection) {
        return $_field("package", selection);
    }

    /**
     * Package of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder package_(Consumer<PackageDetailsTypeCgBuilder> selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("package", new PackageDetailsTypeCgBuilder(), selection, new CgFieldBuilder.WithoutArgs(), options);
    }

    /**
     * Package of the corpus.
     */
    public CoverageFuzzingCorpusCgBuilder package_(PackageDetailsTypeCgBuilder selection, Consumer<CgFieldBuilder.WithoutArgs> options) {
        return $_field("package", selection, new CgFieldBuilder.WithoutArgs(), options);
    }
}
