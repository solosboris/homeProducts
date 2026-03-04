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

    private IRuntimeRepository repository;
    private HomeProduct compactProduct;

    @BeforeEach
    void setUp() throws Exception {
        repository = ClassloaderRuntimeRepository.create(
            "org/faktorips/tutorial/productdata/internal/faktorips-repository-toc.xml"
        );

        IProductComponent pc =
            repository.getProductComponent("home.HC-Compact 2026-03");

        compactProduct = (HomeProduct) pc;
    }

    @Test
    void test() {
    	assertTrue(compactProduct != null);
    	
    	StringBuilder sbl = new StringBuilder();
        sbl.append(
        	"\n\tProduct name:\t" + compactProduct.getProductName()
        );
        sbl.append(
        	"\n\tProposed sum insured per sqm:\t" + compactProduct.getProposedSumInsuredPerSqm()
        );
        sbl.append(
        	"\n\tDefault modes of payment:\t" + compactProduct.getDefaultValuePaymentMode()
        );
        sbl.append(
        	"\n\tAllowed modes of payment:\t" + compactProduct.getAllowedValuesForPaymentMode()
        );
        sbl.append(
        	"\n\tValidity from:\t" + compactProduct.getValidFrom()
        );
        sbl.append(
        	"\n\tRange  living space:\t" + compactProduct.getAllowedRangeLivingSpace()
        );
        sbl.append(
            "\n\tRange sum insured:\t" + compactProduct.getAllowedRangeSumInsured()
        );
        sbl.append(
        	"\n\tVersion Id:\t" + compactProduct.getVersionId()
        );
        
        log.info("{}", sbl);
    }

}