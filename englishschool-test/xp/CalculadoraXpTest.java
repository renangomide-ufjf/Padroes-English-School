package englishschool.xp;

import englishschool.config.ParametrosEscola;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraXpTest {

    @BeforeEach
    @AfterEach
    void restaurarPadroes() {
        ParametrosEscola.getInstance().restaurarPadroes();
    }

    @Test
    void deveCalcularXpV2ComBaseEDeltaDiario() {
        RegraXp regraV2 = new RegraXpV2();

        // Primeira conclusão de Flashcard/Drilling/Fallback degradado (nota null): recebe apenas XP base (2)
        assertEquals(2, new CalculadoraXp(null, null, true).calcular(regraV2));
        // Repetição sem nota: 0 XP adicional
        assertEquals(0, new CalculadoraXp(null, null, false).calcular(regraV2));

        // Primeira tentativa com nota 65 (faixa 5) + base (2) = 7
        assertEquals(7, new CalculadoraXp(65.0, null, true).calcular(regraV2));

        // Segunda tentativa no mesmo dia melhorando de 65 (faixa 5) para 90 (faixa 10): apenas delta = 5
        assertEquals(5, new CalculadoraXp(90.0, 65.0, false).calcular(regraV2));

        // Tentativa pior no mesmo dia (90 -> 40): delta nunca é negativo = 0
        assertEquals(0, new CalculadoraXp(40.0, 90.0, false).calcular(regraV2));
    }

    @Test
    void deveAlternarParaRegraXpV1NoMesmoContexto() {
        RegraXp regraV1 = new RegraXpV1();

        assertEquals(0, new CalculadoraXp(null, null, true).calcular(regraV1));
        assertEquals(2, new CalculadoraXp(40.0, null, true).calcular(regraV1));
        assertEquals(8, new CalculadoraXp(80.0, null, false).calcular(regraV1));
        assertEquals(4, new CalculadoraXp(98.0, 80.0, false).calcular(regraV1));
    }

    @Test
    void deveValidarNotaERegraNula() {
        assertThrows(IllegalArgumentException.class, () -> new CalculadoraXp(80.0, null, true).calcular(null));
        assertThrows(IllegalArgumentException.class, () -> RegraXpV1.pontuacaoPorFaixa(-1.0));
        assertThrows(IllegalArgumentException.class, () -> RegraXpV1.pontuacaoPorFaixa(101.0));
    }
}
