package net.erzekawek.veyl.utils.sdf.primitives;

import net.erzekawek.veyl.utils.sdf.SDF;

public class SDFFlatland extends SDF.Primitive {

  @Override
  public float getDistance(float x, float y, float z) {
    return y;
  }

}
