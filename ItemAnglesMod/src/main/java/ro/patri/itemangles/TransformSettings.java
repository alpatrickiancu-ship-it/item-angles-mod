package ro.patri.itemangles;

public final class TransformSettings {
    public float rotateX;
    public float rotateY;
    public float rotateZ;
    public float translateX;
    public float translateY;
    public float translateZ;
    public float scale = 1.0f;

    public void reset() {
        rotateX = 0.0f;
        rotateY = 0.0f;
        rotateZ = 0.0f;
        translateX = 0.0f;
        translateY = 0.0f;
        translateZ = 0.0f;
        scale = 1.0f;
    }

    public TransformSettings copy() {
        TransformSettings copy = new TransformSettings();
        copy.rotateX = rotateX;
        copy.rotateY = rotateY;
        copy.rotateZ = rotateZ;
        copy.translateX = translateX;
        copy.translateY = translateY;
        copy.translateZ = translateZ;
        copy.scale = scale;
        return copy;
    }
}
