package ch.bbcag.day1;

import java.util.List;

public interface FileParser<T> {
    List<T> parseInstructions();
}
