import arrow.integrations.jackson.module.addArrowModule
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule

data class BazList(val baz: String)
data class BarList(val bar: List<BazList>)
data class FooList(val foo: List<BarList>)

class TestRegularList {
    val objectMapper = jsonMapper {
        addModule(kotlinModule())
        addArrowModule()
    }

    @Test
    fun `test serialization works on objects`() {
        val foo = FooList(listOf(BarList(listOf(BazList("baz")))))
        val json = objectMapper.writeValueAsString(foo)
        val back = objectMapper.readValue(json, FooList::class.java)

        assertThat(back).isInstanceOf(FooList::class.java)
        assertThat(back.foo).isInstanceOf(List::class.java)
        assertThat(back.foo.first()).isInstanceOf(BarList::class.java)
        assertThat(back.foo.first().bar).isInstanceOf(List::class.java)
        assertThat(back.foo.first().bar.first()).isInstanceOf(BazList::class.java)
        assertThat(back.foo.first().bar.first().baz).isEqualTo("baz")
    }

}