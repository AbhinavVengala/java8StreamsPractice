package lectures;

import static org.assertj.core.api.Assertions.assertThat;

import com.google.common.collect.ImmutableList;
import java.util.Comparator;
import java.util.List;
import org.junit.Test;

public class Lecture3 {

  @Test
  public void min() throws Exception {
    final List<Integer> numbers = ImmutableList.of(1, 2, 3, 100, 23, 93, 99);
    int min = numbers.stream()
            .min(Comparator.naturalOrder())
            .get();
//    (OR)
    int min1 = numbers.stream()
            .min((number1, number2) -> number1 > number2 ? 1 : -1)
            .get();
    assertThat(min).isEqualTo(1);
    System.out.println(min);
    assertThat(min1).isEqualTo(1);
    System.out.println(min1);
  }

  @Test
  public void max() throws Exception {
    final List<Integer> numbers = ImmutableList.of(1, 2, 3, 100, 23, 93, 99);
    int max = numbers.stream()
            .max(Comparator.naturalOrder())
            .get();
//    (OR)
    int max1 = numbers.stream()
            .max((number1, number2) -> number1 > number2 ? 1 : -1)
            .get();
    assertThat(max).isEqualTo(100);
    System.out.println(max);
    assertThat(max1).isEqualTo(100);
    System.out.println(max1);
  }
}
