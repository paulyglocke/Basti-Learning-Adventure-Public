package com.bellfamily.bastischool

import org.junit.Assert.*
import org.junit.Test

class SpatialCopyNavigationTest {
    @Test fun schoolStartOptionsAndSavedRoutesKeepTheNewActivitySeparate() {
        val route = ShellNavigation().openSchoolStart().openSchoolSpatialCopy()
        assertEquals(ShellScreen.SCHOOL_SPATIAL_COPY, route.screen)
        assertEquals(BackAction.SCHOOL_START_HUB, route.backAction)
        assertFalse(route.ownsWebSession)
        for (r in listOf(route, route.openOptions())) assertEquals(r,
            ShellNavigation.restore(r.screen.name, r.optionsOrigin.name, r.mode, null))
        assertEquals(route, route.openOptions().closeOptions())
        assertEquals(ShellScreen.SCHOOL_START_HUB, route.openSchoolStart().screen)
    }
}
