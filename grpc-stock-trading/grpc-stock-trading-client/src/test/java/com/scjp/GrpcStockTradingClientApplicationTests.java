package com.scjp;

import com.scjp.service.StockService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class GrpcStockTradingClientApplicationTests {

    @MockitoBean
    private StockService stockService;

    @Test
    void contextLoads() {
    }

}
