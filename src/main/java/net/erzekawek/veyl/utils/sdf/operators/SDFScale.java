package net.erzekawek.veyl.utils.sdf.operators;

import net.erzekawek.veyl.utils.sdf.SDF;

public class SDFScale extends SDF.UnaryOperator {

  private float scale;

  public SDFScale setScale(float scale) {
    this.scale = scale;
    return this;
  }

  @Override
  public float getDistance(float x, float y, float z) {
    return source.getDistance(x / scale, y / scale, z / scale) * scale;
  }
}
