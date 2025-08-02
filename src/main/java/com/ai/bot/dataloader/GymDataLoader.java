package com.ai.bot.dataloader;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GymDataLoader {

    private static final Logger log = LoggerFactory.getLogger(GymDataLoader.class);

    private final VectorStore vectorStore;

    @Value("classpath:docs/Albertsons_Overview.pdf")
    private Resource pdfResource;
    public GymDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void init() {
        log.info("loading partner Data into vector db....");
        PdfDocumentReaderConfig config = PdfDocumentReaderConfig.builder().withPagesPerDocument(1).build();
        PagePdfDocumentReader reader = new PagePdfDocumentReader(pdfResource, config);
        var textSplitter = new TokenTextSplitter();
        //var textSplitter = new TokenTextSplitter(512, 50); // chunk size, overlap
        //vectorStore.accept(textSplitter.apply(reader.get()));
        List<Document> docs = textSplitter.apply(reader.get());

        docs.forEach(doc -> {
            System.out.println("Chunk: " + doc.getContent());
        });

        vectorStore.accept(docs);
        log.info("partner data loaded successfully");
    }
}
