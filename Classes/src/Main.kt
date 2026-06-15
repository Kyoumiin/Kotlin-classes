import model.Pessoa
import java.time.LocalDate

fun main(args: Array<String>) {

    val pessoa = Pessoa()

    pessoa.nome = "Ana"
    pessoa.altura = 1.70
    pessoa.peso = 66
    pessoa.dataNascimento = LocalDate.of(2001, 9, 21)

    val pessoa2 = Pessoa()
    pessoa2.nome = "joão"
    pessoa2.altura = 1.82
    pessoa2.peso = 72
    pessoa2.dataNascimento = LocalDate.of(1964, 4, 11)

   pessoa.exibirDados()
    pessoa2.exibirDados()

    println(pessoa2.idade)

    }

