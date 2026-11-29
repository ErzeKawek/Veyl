package net.erzekawek.veyl.utils.sdf.operators;

import net.erzekawek.veyl.utils.sdf.SDF;

public class SDFInvert extends SDF.UnaryOperator {

  @Override
  public float getDistance(float x, float y, float z) {
    return -this.source.getDistance(x, y, z);
  }
}
