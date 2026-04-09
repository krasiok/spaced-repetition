package com.example.spaced_repetition.model.enums;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class ForgettingCurveTest {

    @Test
    @DisplayName("Boundary Value Analysis")
    void next_ShouldStayOnEighthRep_WhenCalledOnEighthRep(){
        ForgettingCurve[] allStages = ForgettingCurve.values();
        ForgettingCurve lastStage = allStages[allStages.length-1];

        ForgettingCurve result = lastStage.next();
        assertEquals(lastStage,result);
    }

    @ParameterizedTest
    @EnumSource(ForgettingCurve.class)
    void next_ShouldReturnNextStage(ForgettingCurve currentStage) {

        ForgettingCurve[] allStages = ForgettingCurve.values();
        int currentIndex = currentStage.ordinal();

        if (currentIndex < allStages.length - 1) {
            ForgettingCurve expectedNextStage = allStages[currentIndex + 1];

            assertEquals(expectedNextStage, currentStage.next());
        }
    }
}
