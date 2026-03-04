package org.faktorips.tutorial.productdata;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.faktorips.runtime.ClassloaderRuntimeRepository;
import org.faktorips.runtime.IProductComponent;
import org.faktorips.runtime.IRuntimeRepository;
import org.faktorips.tutorial.model.home.HomeProduct;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.slf4j.Slf4j;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Slf4j
class TutorialTest {

    HomeProduct compactProduct;

    @BeforeEach
    void setUp() throws Exception {
    	IRuntimeRepository runtimeRepo = ClassloaderRuntimeRepository.create(
            "org/faktorips/tutorial/productdata/internal/faktorips-repository-toc.xml"
        );
        IProductComponent prodComponent =
        	runtimeRepo.getProductComponent("home.HC-Compact 2026-03");
        compactProduct = (HomeProduct) prodComponent;
    }

    @Test
    void testCommon() {
    	assertTrue(compactProduct != null);
    	
    	StringBuilder sbl = new StringBuilder();
        sbl.append(
        	"\n\tProduct name:\t" + compactProduct.getProductName()
        );
        sbl.append(
        	"\n\tProposed sum insured per sqm:\t" + compactProduct.getProposedSumInsuredPerSqm()
        );
        sbl.append(
        	"\n\tDefault payment mode:\t" + compactProduct.getDefaultValuePaymentMode()
        );
        sbl.append(
        	"\n\tAllowed payment modes:\t" + compactProduct.getAllowedValuesForPaymentMode()
        );
        sbl.append(
        	"\n\tValidity from:\t" + compactProduct.getValidFrom()
        );
        sbl.append(
        	"\n\tRange living space:\t" + compactProduct.getAllowedRangeLivingSpace()
        );
        sbl.append(
            "\n\tRange sum insured:\t" + compactProduct.getAllowedRangeSumInsured()
        );
        sbl.append(
        	"\n\tVersion Id:\t" + compactProduct.getVersionId()
        );
        
        log.info("testCommon\n{}", sbl);
    }

    @Test
    void testProductName() {
    	assertTrue(
    		("" + compactProduct.getProductName())
    		.trim()
    		.equals("HC-Compact")
    	);
    	log.info("testProductName");
    }

    @Test
    void testProposedSumInsuredPerSqm() {
    	assertTrue(
    		("" + compactProduct.getProposedSumInsuredPerSqm())
    		.trim()
    		.equals("600.00 EUR")
    	);
    	log.info("testProposedSumInsuredPerSqm");
    }

    @Test
    void testDefaultValuePaymentMode() {
    	assertTrue(
    		compactProduct.getDefaultValuePaymentMode() == 1
    	);
    	log.info("testDefaultValuePaymentMode");
    }

    @Test
    void testAllowedValuesForPaymentMode() {
    	assertTrue(
    		("" + compactProduct.getAllowedValuesForPaymentMode())
    		.trim()
    		.equals("[1, 2, 4, 12]")
    	);
    	log.info("testAllowedValuesForPaymentMode");
    }

    @Test
    void testValidFrom() {
    	assertTrue(
    		("" + compactProduct.getValidFrom())
    		.trim()
    		.equals("2026-03-03 00:00:00")
    	);
    	log.info("testValidFrom");
    }

    @Test
    void testAllowedRangeLivingSpace() {
    	assertTrue(
    		compactProduct.getAllowedRangeLivingSpace() == 1000
    	);
    	log.info("testAllowedRangeLivingSpace");
    }

    @Test
    void testAllowedRangeSumInsured() {
    	assertTrue(
    		("" + compactProduct.getAllowedRangeSumInsured())
    		.trim()
    		.equals("2000000.00 EUR")
    	);
    	log.info("testAllowedRangeSumInsured");
    }

    @Test
    void testVersionId() {
    	assertTrue(
    		("" + compactProduct.getVersionId())
    		.trim()
    		.equals("2026-03")
    	);
    	log.info("testVersionId");
    }

}