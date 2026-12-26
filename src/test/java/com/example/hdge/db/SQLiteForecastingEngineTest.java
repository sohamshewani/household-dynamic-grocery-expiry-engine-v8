package com.example.hdge.db;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SQLiteForecastingEngineTest {
    @Test
    public void testStoreData() throws Exception {
        // Placeholder for actual implementation.
        OcrReceiptProcessor processor = new OcrReceiptProcessor();
        BarcodeHashingModule module = new BarcodeHashingModule();
        Map<String, String> barcodes = module.generateBarcodes(processor.processReceipt(new File("test_receipt.jpg")));
        SQLiteForecastingEngine engine = new SQLiteForecastingEngine();
        engine.storeData(barcodes);
        List<Map<String, Object>> result = engine.predictFutureStockouts();
        assertEquals(1, result.size());
    }
}