/**
 * Represents a rectangle with a width and a height.
 * Provides methods for calculating its area, scaling its
 * dimensions, and comparing its area with other rectangles.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the specified width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate the area.
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor is the factor in which we scale the Rectangle
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compare the area of the rectangles.
   *
   * @param other is the other Rectangle we try to compare with
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
