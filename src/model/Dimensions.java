package model;

public record Dimensions(double length, double width, double height) {

    public FitResult checkFit(Dimensions other) {
        if (this.length > other.length) return FitResult.TOO_LONG;
        if (this.width  > other.width)  return FitResult.TOO_WIDE;
        if (this.height > other.height) return FitResult.TOO_HIGH;
        return FitResult.FITS;
    }

}
