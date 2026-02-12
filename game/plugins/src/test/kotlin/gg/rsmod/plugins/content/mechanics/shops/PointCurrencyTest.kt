package gg.rsmod.plugins.content.mechanics.shops

import gg.rsmod.game.fs.DefinitionSet
import gg.rsmod.game.fs.def.ItemDef
import gg.rsmod.game.model.World
import io.mockk.every
import io.mockk.mockk
import kotlin.test.Test
import kotlin.test.assertEquals

class PointCurrencyTest {
    private val world: World = mockk()
    private val definitions: DefinitionSet = mockk()
    private val currency = PointCurrency(singularCurrency = "point", pluralCurrency = "points")

    init {
        every { world.definitions } returns definitions
    }

    @Test
    fun `getSellPrice returns item cost when cost is positive`() {
        val itemDef = ItemDef(id = 100).apply { cost = 250 }
        every { definitions.get(ItemDef::class.java, 100) } returns itemDef

        val price = currency.getSellPrice(world, 100)

        assertEquals(250, price)
    }

    @Test
    fun `getSellPrice returns one when item cost is zero or negative`() {
        val zeroCostDef = ItemDef(id = 101).apply { cost = 0 }
        val negativeCostDef = ItemDef(id = 102).apply { cost = -20 }

        every { definitions.get(ItemDef::class.java, 101) } returns zeroCostDef
        every { definitions.get(ItemDef::class.java, 102) } returns negativeCostDef

        assertEquals(1, currency.getSellPrice(world, 101))
        assertEquals(1, currency.getSellPrice(world, 102))
    }
}
