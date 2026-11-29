package net.erzekawek.veyl.utils.sdf.operators;

import net.erzekawek.veyl.utils.sdf.SDF;

public class SDFSubtract extends SDF.BinaryOperator {

  @Override
  public float getDistance(float x, float y, float z) {
    float a = this.sourceA.getDistance(x, y, z);
    float b = this.sourceB.getDistance(x, y, z);
    this.selectValue(a, b);
    return Math.max(a, -b);
  }
}
