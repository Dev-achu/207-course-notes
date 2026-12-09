/**
 * Represents a rectangle with a width and a height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given width and height.
   *
   * @param width  the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions of this rectangle by the given factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Returns whether this rectangle has a strictly larger area than another rectangle.
   *
   * @param other the rectangle to compare against
   * @return {@code true} if this rectangle's area is greater than {@code other}'s area,
   *     {@code false} otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
