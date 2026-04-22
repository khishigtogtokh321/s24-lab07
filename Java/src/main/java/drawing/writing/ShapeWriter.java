package drawing.writing;

import drawing.shapes.Line;
import java.io.IOException;
import java.io.Writer;

public abstract class ShapeWriter extends Writer {
    public abstract void write(Line line) throws IOException;
}
