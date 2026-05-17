import arrow.core.NonEmptyList
import arrow.core.nonEmptyListOf
import arrow.integrations.jackson.module.addArrowModule
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import tools.jackson.databind.annotation.JsonDeserialize
import tools.jackson.module.kotlin.jsonMapper
import tools.jackson.module.kotlin.kotlinModule

data class Baz(val baz: String)
data class Bar(@field:JsonDeserialize(contentAs = Baz::class)val bar: NonEmptyList<Baz>)
data class Foo(@field:JsonDeserialize(contentAs = Bar::class)val foo: NonEmptyList<Bar>)

class TestArrowNonEmptyList {

    val objectMapper = jsonMapper {
        addModule(kotlinModule())
        addArrowModule()
    }

    @Test
    fun `test serialization works on objects`() {
        val foo = Foo(nonEmptyListOf(Bar(nonEmptyListOf(Baz("baz")))))
        val json = objectMapper.writeValueAsString(foo)
        val back = objectMapper.readValue(json, Foo::class.java)

        assertThat(back).isInstanceOf(Foo::class.java)
        assertThat(back.foo).isInstanceOf(NonEmptyList::class.java)
        assertThat(back.foo.first()).isInstanceOf(Bar::class.java)
        assertThat(back.foo.first().bar).isInstanceOf(NonEmptyList::class.java)
        assertThat(back.foo.first().bar.first()).isInstanceOf(Baz::class.java)
        assertThat(back.foo.first().bar.first().baz).isEqualTo("baz")
    }

}