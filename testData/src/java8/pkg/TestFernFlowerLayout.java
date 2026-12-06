package pkg;

public class TestFernFlowerLayout {
  public void copy(float a, float b) {
    float c = a * b;
    float d = c;
    System.out.println(d + c);
  }

  public int ifElseReturn(int i) {
    if (i < 0) {
      return 0;
    } else {
      int j = i * 2;
      System.out.println(j);
      return j;
    }
  }

  public int forEachArray(int[] values) {
    int total = 0;
    for (int value : values) {
      total += value;
    }
    return total;
  }

  public int finallyReturn() {
    int i = 0;
    try {
      i = 1;
      return i;
    } finally {
      System.out.println(i);
    }
  }
}
