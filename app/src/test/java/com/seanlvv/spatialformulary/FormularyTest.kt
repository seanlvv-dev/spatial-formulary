package com.seanlvv.spatialformulary

import com.seanlvv.spatialformulary.data.Formulary
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FormularyTest {
    @Test
    fun seededFormularyHasSixCompleteEntries() {
        assertEquals(6, Formulary.drugs.size)
        Formulary.drugs.forEach { drug ->
            assertTrue(drug.name.isNotBlank())
            assertTrue(drug.generic.isNotBlank())
            assertTrue(drug.commonDose.isNotBlank())
            assertTrue(drug.interactions.isNotEmpty())
            assertTrue(drug.cautions.isNotEmpty())
            assertEquals(drug.interactions.size, drug.interactionCount)
            assertEquals(drug.cautions.size, drug.cautionCount)
        }
    }

    @Test
    fun genericNamesAreUniqueAndLookupIsCaseInsensitive() {
        val generics = Formulary.drugs.map { it.generic.lowercase() }
        assertEquals(generics.size, generics.toSet().size)
        assertNotNull(Formulary.findByGeneric("warfarin"))
        assertNotNull(Formulary.findByGeneric("  Warfarin "))
        assertNull(Formulary.findByGeneric("not-a-drug"))
    }

    @Test
    fun searchMatchesChineseNameEnglishGenericAndClassLabel() {
        assertEquals(listOf("华法林"), Formulary.search("华法林").map { it.name })
        assertEquals(listOf("华法林"), Formulary.search("warfarin").map { it.name })
        assertTrue(Formulary.search("氟喹诺酮").any { it.generic == "Levofloxacin" })
        assertEquals(Formulary.drugs.size, Formulary.search("   ").size)
        assertTrue(Formulary.search("no-such-drug").isEmpty())
    }
}
