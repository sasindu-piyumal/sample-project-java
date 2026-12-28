package algorithms;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class PrimesTest {
  @Test
  public void includesPrimeUpperEndpoints() {
    assertEquals(2, Primes.SumPrimes(2));
    assertEquals(5, Primes.SumPrimes(3));
  }

  @Test
  public void sumsThroughCompositeUpperEndpoint() {
    assertEquals(17, Primes.SumPrimes(10));
  }

  @Test
  public void returnsZeroForNonPositiveAndSmallBounds() {
    assertEquals(0, Primes.SumPrimes(-1));
    assertEquals(0, Primes.SumPrimes(0));
    assertEquals(0, Primes.SumPrimes(1));
  }
}
