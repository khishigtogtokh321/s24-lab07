package drawing.writing;

import drawing.shapes.Line;
import java.io.IOException;

/**
 * Refactor Task 3: (Mis-)Shaped
 *
 * @author Zishen Wen (F22), Deyuan Chen (S22)
 */
public class PNGWriter extends ShapeWriter {
    // This is a stub class. Pretend this writer work.
    public PNGWriter(String s) {
    }

    @Override
    public void write(Line line) throws IOException {
        this.write(line.toPNG());
    }

    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
    }

    @Override
    public void flush() throws IOException {
    }

    @Override
    public void close() throws IOException {
    }
}
